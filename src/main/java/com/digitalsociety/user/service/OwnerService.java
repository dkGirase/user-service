package com.digitalsociety.user.service;

import com.digitalsociety.user.dto.request.CreateOwnerRequest;
import com.digitalsociety.user.dto.request.UpdateOwnerRequest;
import com.digitalsociety.user.dto.response.OwnerResponse;

import java.util.List;

public interface OwnerService {

    OwnerResponse createOwner(
            CreateOwnerRequest request);

    OwnerResponse getOwnerById(Long id);

    List<OwnerResponse> getAllOwners();

    List<OwnerResponse> getOwnersBySocietyId(
            Long societyId);

    OwnerResponse updateOwner(
            Long id,
            UpdateOwnerRequest request);

    void deleteOwner(Long id);
}