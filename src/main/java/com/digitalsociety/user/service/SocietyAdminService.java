package com.digitalsociety.user.service;

import com.digitalsociety.user.dto.request.CreateSocietyAdminRequest;
import com.digitalsociety.user.dto.request.UpdateSocietyAdminRequest;
import com.digitalsociety.user.dto.response.SocietyAdminResponse;

import java.util.List;

public interface SocietyAdminService {

    SocietyAdminResponse createSocietyAdmin(
            CreateSocietyAdminRequest request
    );

    SocietyAdminResponse getSocietyAdminById(
            Long id
    );

    SocietyAdminResponse updateSocietyAdmin(
            Long id,
            UpdateSocietyAdminRequest request
    );

    void deleteSocietyAdmin(Long id);

    List<SocietyAdminResponse> getAllSocietyAdmins();

    List<SocietyAdminResponse> getBySocietyId(
            Long societyId
    );

    Long getSocietyIdByUserId(Long userId);
}