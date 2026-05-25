package com.digitalsociety.user.service;

import com.digitalsociety.user.dto.request.CreateTenantRequest;
import com.digitalsociety.user.dto.request.UpdateTenantRequest;
import com.digitalsociety.user.dto.response.TenantResponse;

public interface TenantService {

    TenantResponse createTenant(
            CreateTenantRequest request);

    TenantResponse getTenantById(Long id);

    TenantResponse updateTenant(
            Long id,
            UpdateTenantRequest request);

    void deleteTenant(Long id);
}