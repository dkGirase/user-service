package com.digitalsociety.user.grpc.server;

import com.digitalsociety.grpc.user.UserContextRequest;
import com.digitalsociety.grpc.user.UserContextResponse;
import com.digitalsociety.grpc.user.UserContextServiceGrpc;
import com.digitalsociety.user.entity.Owner;
import com.digitalsociety.user.entity.SecurityGuard;
import com.digitalsociety.user.entity.SocietyAdmin;
import com.digitalsociety.user.entity.Tenant;
import com.digitalsociety.user.repository.OwnerRepository;
import com.digitalsociety.user.repository.SecurityGuardRepository;
import com.digitalsociety.user.repository.SocietyAdminRepository;
import com.digitalsociety.user.repository.TenantRepository;
import io.grpc.stub.StreamObserver;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.devh.boot.grpc.server.service.GrpcService;

import java.util.Optional;

@Slf4j
@GrpcService                          // registers this as gRPC server bean
@RequiredArgsConstructor
public class UserContextGrpcService
        extends UserContextServiceGrpc.UserContextServiceImplBase {

    private final OwnerRepository        ownerRepository;
    private final TenantRepository       tenantRepository;
    private final SecurityGuardRepository guardRepository;
    private final SocietyAdminRepository  adminRepository;

    @Override
    public void getUserContext(
            UserContextRequest request,
            StreamObserver<UserContextResponse> responseObserver
    ) {
        long userId = request.getUserId();
        log.debug("gRPC GetUserContext called for userId={}", userId);

        UserContextResponse response = resolveUserContext(userId);

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }

    // -------------------------------------------------------
    // Check each role table in priority order.
    // Extend this method as you add more roles/tables.
    // -------------------------------------------------------
    private UserContextResponse resolveUserContext(long userId) {

        // 1. Society Admin
        Optional<SocietyAdmin> admin =
                adminRepository.findByUserId(userId);
        if (admin.isPresent()) {
            return UserContextResponse.newBuilder()
                    .setSocietyId(admin.get().getSocietyId())
                    .setRole("SOCIETY_ADMIN")
                    .setFound(true)
                    .build();
        }

        // 2. Owner
        Optional<Owner> owner =
                ownerRepository.findByUserId(userId);
        if (owner.isPresent()) {
            return UserContextResponse.newBuilder()
                    .setSocietyId(owner.get().getSocietyId())
                    .setRole("OWNER")
                    .setFound(true)
                    .build();
        }

        // 3. Tenant
        Optional<Tenant> tenant =
                tenantRepository.findByUserId(userId);
        if (tenant.isPresent()) {
            return UserContextResponse.newBuilder()
                    .setSocietyId(tenant.get().getSocietyId())
                    .setRole("TENANT")
                    .setFound(true)
                    .build();
        }

        // 4. Security Guard
        Optional<SecurityGuard> guard =
                guardRepository.findByUserId(userId);
        if (guard.isPresent()) {
            return UserContextResponse.newBuilder()
                    .setSocietyId(guard.get().getSocietyId())
                    .setRole("SECURITY_GUARD")
                    .setFound(true)
                    .build();
        }

        // SUPER_ADMIN or user with no society mapping yet
        log.warn("No society context found for userId={}", userId);
        return UserContextResponse.newBuilder()
                .setSocietyId(0L)
                .setFound(false)
                .build();
    }
}