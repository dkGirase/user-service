package com.digitalsociety.user.grpc.server;

import com.digitalsociety.grpc.user.*;
import com.digitalsociety.user.entity.Owner;
import com.digitalsociety.user.entity.SecurityGuard;
import com.digitalsociety.user.entity.Tenant;
import com.digitalsociety.user.repository.OwnerRepository;
import com.digitalsociety.user.repository.SecurityGuardRepository;
import com.digitalsociety.user.repository.TenantRepository;
import io.grpc.stub.StreamObserver;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.devh.boot.grpc.server.service.GrpcService;

import java.util.Optional;

@GrpcService
@RequiredArgsConstructor
@Slf4j
public class UserVisitorGrpcService
        extends UserVisitorServiceGrpc.UserVisitorServiceImplBase {

    private final OwnerRepository         ownerRepository;
    private final TenantRepository        tenantRepository;
    private final SecurityGuardRepository guardRepository;

    // ─── GetOwnerByFlat ──────────────────────────────────────────────────────
    // visitor-service calls this to verify the approving user is the flat owner

    @Override
    public void getOwnerByFlat(
            UserFlatRequest request,
            StreamObserver<ResidentResponse> responseObserver) {

        long flatId = request.getFlatId();
        log.debug("gRPC GetOwnerByFlat: flatId={}", flatId);

        Optional<Owner> owner = ownerRepository.findByFlatId(flatId);

        ResidentResponse response = owner
                .map(o -> ResidentResponse.newBuilder()
                        .setUserId(o.getUserId())
                        .setFlatId(o.getFlatId())
                        .setSocietyId(o.getSocietyId())
                        .setRole("OWNER")
                        .setExists(true)
                        .build())
                .orElseGet(() -> {
                    log.warn("No owner found for flatId={}", flatId);
                    return ResidentResponse.newBuilder()
                            .setExists(false)
                            .build();
                });

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }

    // ─── GetTenantByFlat ─────────────────────────────────────────────────────
    // visitor-service calls this to verify the approving user is the flat tenant

    @Override
    public void getTenantByFlat(
            UserFlatRequest request,
            StreamObserver<ResidentResponse> responseObserver) {

        long flatId = request.getFlatId();
        log.debug("gRPC GetTenantByFlat: flatId={}", flatId);

        // A flat can have multiple tenants over time; we want the active one.
        // Active = rent_end_date IS NULL or rent_end_date >= TODAY
        Optional<Tenant> tenant = tenantRepository.findActiveTenantByFlatId(flatId);

        ResidentResponse response = tenant
                .map(t -> ResidentResponse.newBuilder()
                        .setUserId(t.getUserId())
                        .setFlatId(t.getFlatId())
                        .setSocietyId(t.getSocietyId())
                        .setRole("TENANT")
                        .setExists(true)
                        .build())
                .orElseGet(() -> {
                    log.warn("No active tenant found for flatId={}", flatId);
                    return ResidentResponse.newBuilder()
                            .setExists(false)
                            .build();
                });

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }

    // ─── GetGuardById ────────────────────────────────────────────────────────
    // visitor-service calls this to verify guard belongs to the right society

    @Override
    public void getGuardById(
            UserGuardRequest request,
            StreamObserver<GuardResponse> responseObserver) {

        long guardId = request.getGuardId();
        log.debug("gRPC GetGuardById: guardId={}", guardId);

        // guardId here is the user_id from JWT, not security_guards.id
        // visitor-service passes getCurrentUserId() from JWT
        Optional<SecurityGuard> guard = guardRepository.findByUserId(guardId);

        GuardResponse response = guard
                .map(g -> GuardResponse.newBuilder()
                        .setGuardId(g.getUserId())
                        .setUserId(g.getUserId())
                        .setSocietyId(g.getSocietyId())
                        .setExists(true)
                        .build())
                .orElseGet(() -> {
                    log.warn("No guard found for userId={}", guardId);
                    return GuardResponse.newBuilder()
                            .setExists(false)
                            .build();
                });

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }
}