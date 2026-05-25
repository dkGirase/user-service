package com.digitalsociety.user.service.impl;

import com.digitalsociety.user.dto.request.CreateOwnerRequest;
import com.digitalsociety.user.dto.response.OwnerResponse;
import com.digitalsociety.user.entity.Owner;
import com.digitalsociety.user.enums.OwnershipType;
import com.digitalsociety.user.exception.ResourceNotFoundException;
import com.digitalsociety.user.repository.OwnerRepository;
import com.digitalsociety.user.service.OwnerService;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.Caching;
import org.springframework.stereotype.Service;
import com.digitalsociety.user.dto.request.UpdateOwnerRequest;
import com.digitalsociety.user.exception.DuplicateResourceException;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OwnerServiceImpl implements OwnerService {

    private final OwnerRepository ownerRepository;

    @Override
    @CacheEvict(
            value = "ownersBySociety",
            key = "#request.societyId"
    )
    public OwnerResponse createOwner(
            CreateOwnerRequest request) {

        if (ownerRepository.existsByUserId(
                request.getUserId())) {

            throw new DuplicateResourceException(
                    "Owner already exists for this user");
        }

        /*
         * Only one PRIMARY owner per flat
         */
        if (request.getOwnershipType()
                == OwnershipType.PRIMARY
                &&
                ownerRepository
                        .existsByFlatIdAndOwnershipType(
                                request.getFlatId(),
                                OwnershipType.PRIMARY
                        )) {

            throw new DuplicateResourceException(
                    "Primary owner already exists for this flat"
            );
        }

        Owner owner = Owner.builder()
                .userId(request.getUserId())
                .societyId(request.getSocietyId())
                .flatId(request.getFlatId())
                .ownershipType(request.getOwnershipType())
                .emergencyContactPhone(
                        request.getEmergencyContactPhone()
                )
                .familyMembersCount(
                        request.getFamilyMembersCount()
                )
                .build();

        Owner savedOwner = ownerRepository.save(owner);

        return mapToResponse(savedOwner);
    }

    @Override
    public OwnerResponse getOwnerById(Long id) {

        Owner owner = ownerRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Owner not found"));

        return mapToResponse(owner);
    }

    @Override
    @Caching(evict = {
            @CacheEvict(value = "owners", key = "#id"),
            @CacheEvict(value = "ownersBySociety", allEntries = true)
    })
    public void deleteOwner(Long id) {

        Owner owner = ownerRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Owner not found"));

        ownerRepository.delete(owner);
    }

    @Override
    @Caching(evict = {
            @CacheEvict(value = "owners", key = "#id"),
            @CacheEvict(value = "ownersBySociety", allEntries = true)
    })
    public OwnerResponse updateOwner(
            Long id,
            UpdateOwnerRequest request) {

        Owner owner = ownerRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Owner not found"));

        if (request.getOwnershipType() != null) {
            owner.setOwnershipType(
                    request.getOwnershipType());
        }

        if (request.getEmergencyContactPhone() != null) {
            owner.setEmergencyContactPhone(
                    request.getEmergencyContactPhone());
        }

        if (request.getFamilyMembersCount() != null) {
            owner.setFamilyMembersCount(
                    request.getFamilyMembersCount());
        }

        Owner updatedOwner =
                ownerRepository.save(owner);

        return mapToResponse(updatedOwner);
    }

    @Override
    @Cacheable(value = "owners")
    public List<OwnerResponse> getAllOwners() {

        return ownerRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    @Cacheable(
            value = "ownersBySociety",
            key = "#societyId"
    )
    public List<OwnerResponse> getOwnersBySocietyId(
            Long societyId) {

        return ownerRepository
                .findBySocietyId(societyId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    private OwnerResponse mapToResponse(Owner owner) {

        return OwnerResponse.builder()
                .id(owner.getId())
                .userId(owner.getUserId())
                .societyId(owner.getSocietyId())
                .flatId(owner.getFlatId())
                .ownershipType(owner.getOwnershipType())
                .emergencyContactPhone(owner.getEmergencyContactPhone())
                .familyMembersCount(owner.getFamilyMembersCount())
                .build();
    }
}