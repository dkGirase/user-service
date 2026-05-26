package com.digitalsociety.user.service.impl;

import com.digitalsociety.user.dto.request.CreateTenantRequest;
import com.digitalsociety.user.dto.request.UpdateTenantRequest;
import com.digitalsociety.user.dto.response.TenantResponse;
import com.digitalsociety.user.entity.Tenant;
import com.digitalsociety.user.exception.DuplicateResourceException;
import com.digitalsociety.user.exception.ResourceNotFoundException;
import com.digitalsociety.user.repository.TenantRepository;
import com.digitalsociety.user.service.CloudinaryService;
import com.digitalsociety.user.service.TenantService;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TenantServiceImpl implements TenantService {

    private final TenantRepository tenantRepository;
    private final CloudinaryService cloudinaryService;

    @Override
    public TenantResponse createTenant(
            CreateTenantRequest request,
            MultipartFile idProofFile) {

        // One user can only be a tenant once
        if (tenantRepository.existsByUserId(request.getUserId())) {
            throw new DuplicateResourceException(
                    "Tenant already exists for this user");
        }

        // One owner can only have one tenant at a time
        if (request.getOwnerUserId() != null
                && tenantRepository.existsByOwnerUserId(request.getOwnerUserId())) {
            throw new DuplicateResourceException(
                    "Owner already has an active tenant");
        }

        // Upload ID proof image to Cloudinary if provided
        String idProofFileUrl = null;
        if (idProofFile != null && !idProofFile.isEmpty()) {
            idProofFileUrl = cloudinaryService
                    .uploadIdProof(idProofFile, request.getUserId());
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
                .idProofFileUrl(idProofFileUrl)
                .emergencyContactPhone(request.getEmergencyContactPhone())
                .build();

        Tenant savedTenant = tenantRepository.save(tenant);
        return mapToResponse(savedTenant);
    }

    @Override
    public TenantResponse getTenantById(Long id) {

        Tenant tenant = tenantRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Tenant not found"));

        return mapToResponse(tenant);
    }

    @Override
    @Cacheable(value = "tenants", key = "'all'")
    public List<TenantResponse> getAllTenants() {

        return tenantRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Cacheable(value = "tenants", key = "'society_' + #societyId")
    public List<TenantResponse> getTenantsBySocietyId(Long societyId) {

        return tenantRepository.findAllBySocietyId(societyId)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    @CacheEvict(value = "tenants", allEntries = true)
    public TenantResponse updateTenant(
            Long id,
            UpdateTenantRequest request,
            MultipartFile idProofFile) {

        Tenant tenant = tenantRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Tenant not found"));

        if (request.getRentStartDate() != null) {
            tenant.setRentStartDate(request.getRentStartDate());
        }

        if (request.getRentEndDate() != null) {
            tenant.setRentEndDate(request.getRentEndDate());
        }

        if (request.getEmergencyContactPhone() != null) {
            tenant.setEmergencyContactPhone(
                    request.getEmergencyContactPhone());
        }

        if (request.getIdProofType() != null) {
            tenant.setIdProofType(request.getIdProofType());
        }

        if (request.getIdProofNumber() != null) {
            tenant.setIdProofNumber(request.getIdProofNumber());
        }

        // Upload new ID proof image if provided
        if (idProofFile != null && !idProofFile.isEmpty()) {
            String newUrl = cloudinaryService
                    .uploadIdProof(idProofFile, tenant.getUserId());
            tenant.setIdProofFileUrl(newUrl);
        }

        Tenant updatedTenant = tenantRepository.save(tenant);
        return mapToResponse(updatedTenant);
    }

    @Override
    @CacheEvict(value = "tenants", allEntries = true)
    public void deleteTenant(Long id) {

        Tenant tenant = tenantRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Tenant not found"));

        // Delete ID proof image from Cloudinary
        if (tenant.getIdProofFileUrl() != null) {
            cloudinaryService.deleteIdProof(tenant.getUserId());
        }

        tenantRepository.delete(tenant);
    }

    private TenantResponse mapToResponse(Tenant tenant) {

        return TenantResponse.builder()
                .id(tenant.getId())
                .userId(tenant.getUserId())
                .ownerUserId(tenant.getOwnerUserId())
                .societyId(tenant.getSocietyId())
                .flatId(tenant.getFlatId())
                .rentStartDate(tenant.getRentStartDate())
                .rentEndDate(tenant.getRentEndDate())
                .idProofType(tenant.getIdProofType())
                .idProofNumber(tenant.getIdProofNumber())
                .idProofFileUrl(tenant.getIdProofFileUrl())
                .emergencyContactPhone(tenant.getEmergencyContactPhone())
                .build();
    }
}