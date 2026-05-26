package com.digitalsociety.user.service;

import com.digitalsociety.user.dto.request.CreateTenantRequest;
import com.digitalsociety.user.dto.request.UpdateTenantRequest;
import com.digitalsociety.user.dto.response.TenantResponse;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface TenantService {

    TenantResponse createTenant(
            CreateTenantRequest request,
            MultipartFile idProofFile);

    TenantResponse getTenantById(Long id);

    List<TenantResponse> getAllTenants();

    List<TenantResponse> getTenantsBySocietyId(Long societyId);

    TenantResponse updateTenant(
            Long id,
            UpdateTenantRequest request,
            MultipartFile idProofFile);

    void deleteTenant(Long id);
}