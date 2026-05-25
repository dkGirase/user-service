package com.digitalsociety.user.service;

import com.digitalsociety.user.dto.request.CreateSecurityGuardRequest;
import com.digitalsociety.user.dto.request.UpdateSecurityGuardRequest;
import com.digitalsociety.user.dto.response.SecurityGuardResponse;

public interface SecurityGuardService {

    SecurityGuardResponse createSecurityGuard(
            CreateSecurityGuardRequest request);

    SecurityGuardResponse getSecurityGuardById(
            Long id);

    SecurityGuardResponse updateSecurityGuard(
            Long id,
            UpdateSecurityGuardRequest request);

    void deleteSecurityGuard(Long id);
}