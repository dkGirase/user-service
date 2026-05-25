package com.digitalsociety.user.service.impl;

import com.digitalsociety.user.dto.request.CreateTenantRequest;
import com.digitalsociety.user.dto.request.UpdateTenantRequest;
import com.digitalsociety.user.dto.response.TenantResponse;
import com.digitalsociety.user.entity.Tenant;
import com.digitalsociety.user.exception.DuplicateResourceException;
import com.digitalsociety.user.exception.ResourceNotFoundException;
import com.digitalsociety.user.repository.TenantRepository;
import com.digitalsociety.user.service.TenantService;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TenantServiceImpl
        implements TenantService {

    private final TenantRepository tenantRepository;

    @Override
    public TenantResponse createTenant(
            CreateTenantRequest request) {

        if (tenantRepository.existsByUserId(
                request.getUserId())) {

            throw new DuplicateResourceException(
                    "Tenant already exists for this user");
        }

        Tenant tenant = Tenant.builder()
                .userId(request.getUserId())
                .ownerUserId(request.getOwnerUserId())
                .societyId(request.getSocietyId())
                .flatId(request.getFlatId())
                .rentStartDate(request.getRentStartDate())
                .rentEndDate(request.getRentEndDate())
                .idProofType(request.getIdProofType())
                .idProofNumber(request.getIdProofNumber())
                .idProofFileUrl(request.getIdProofFileUrl())
                .emergencyContactPhone(
                        request.getEmergencyContactPhone())
                .build();

        Tenant savedTenant =
                tenantRepository.save(tenant);

        return mapToResponse(savedTenant);
    }

    @Override
    @Cacheable(value = "tenants", key = "#id")
    public TenantResponse getTenantById(Long id) {

        Tenant tenant = tenantRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Tenant not found"));

        return mapToResponse(tenant);
    }

    @Override
    @CacheEvict(value = "tenants", key = "#id")
    public TenantResponse updateTenant(
            Long id,
            UpdateTenantRequest request) {

        Tenant tenant = tenantRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Tenant not found"));

        if (request.getRentStartDate() != null) {
            tenant.setRentStartDate(
                    request.getRentStartDate());
        }

        if (request.getRentEndDate() != null) {
            tenant.setRentEndDate(
                    request.getRentEndDate());
        }

        if (request.getEmergencyContactPhone()
                != null) {

            tenant.setEmergencyContactPhone(
                    request.getEmergencyContactPhone());
        }

        if (request.getIdProofType() != null) {
            tenant.setIdProofType(
                    request.getIdProofType());
        }

        if (request.getIdProofNumber() != null) {
            tenant.setIdProofNumber(
                    request.getIdProofNumber());
        }

        if (request.getIdProofFileUrl() != null) {
            tenant.setIdProofFileUrl(
                    request.getIdProofFileUrl());
        }

        Tenant updatedTenant =
                tenantRepository.save(tenant);

        return mapToResponse(updatedTenant);
    }

    @Override
    @CacheEvict(value = "tenants", key = "#id")
    public void deleteTenant(Long id) {

        Tenant tenant = tenantRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Tenant not found"));

        tenantRepository.delete(tenant);
    }

    private TenantResponse mapToResponse(
            Tenant tenant) {

        return TenantResponse.builder()
                .id(tenant.getId())
                .userId(tenant.getUserId())
                .ownerUserId(tenant.getOwnerUserId())
                .societyId(tenant.getSocietyId())
                .flatId(tenant.getFlatId())
                .build();
    }
}