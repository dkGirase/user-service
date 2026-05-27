package com.digitalsociety.user.service.impl;

import com.digitalsociety.user.dto.response.FlatAssignmentResponse;
import com.digitalsociety.user.repository.OwnerRepository;
import com.digitalsociety.user.repository.TenantRepository;
import com.digitalsociety.user.service.FlatResidentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FlatResidentServiceImpl
        implements FlatResidentService {

    private final OwnerRepository ownerRepository;
    private final TenantRepository tenantRepository;

    @Override
    public FlatAssignmentResponse checkUserFlatAssignment(
            Long userId,
            Long flatId) {

        boolean ownerAssigned =
                ownerRepository.existsByUserIdAndFlatId(
                        userId,
                        flatId
                );

        if (ownerAssigned) {

            return FlatAssignmentResponse.builder()
                    .assigned(true)
                    .residentType("OWNER")
                    .build();
        }

        boolean tenantAssigned =
                tenantRepository.existsByUserIdAndFlatId(
                        userId,
                        flatId
                );

        if (tenantAssigned) {

            return FlatAssignmentResponse.builder()
                    .assigned(true)
                    .residentType("TENANT")
                    .build();
        }

        return FlatAssignmentResponse.builder()
                .assigned(false)
                .residentType(null)
                .build();
    }
}