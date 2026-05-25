package com.digitalsociety.user.service.impl;

import com.digitalsociety.user.dto.request.CreateSocietyAdminRequest;
import com.digitalsociety.user.dto.request.UpdateSocietyAdminRequest;
import com.digitalsociety.user.dto.response.SocietyAdminResponse;
import com.digitalsociety.user.entity.SocietyAdmin;
import com.digitalsociety.user.exception.DuplicateResourceException;
import com.digitalsociety.user.exception.ResourceNotFoundException;
import com.digitalsociety.user.repository.SocietyAdminRepository;
import com.digitalsociety.user.service.SocietyAdminService;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SocietyAdminServiceImpl
        implements SocietyAdminService {

    private final SocietyAdminRepository
            societyAdminRepository;

    @Override
    public SocietyAdminResponse createSocietyAdmin(
            CreateSocietyAdminRequest request
    ) {

        if (societyAdminRepository.existsByUserId(
                request.getUserId()
        )) {

            throw new DuplicateResourceException(
                    "Society admin already exists"
            );
        }

        SocietyAdmin societyAdmin =
                SocietyAdmin.builder()
                        .userId(request.getUserId())
                        .societyId(request.getSocietyId())
                        .build();

        SocietyAdmin saved =
                societyAdminRepository.save(
                        societyAdmin
                );

        return mapToResponse(saved);
    }

    @Override
    @Cacheable(
            value = "societyAdmins",
            key = "#id"
    )
    public SocietyAdminResponse getSocietyAdminById(
            Long id
    ) {

        SocietyAdmin societyAdmin =
                societyAdminRepository.findById(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Society admin not found"
                                ));

        return mapToResponse(societyAdmin);
    }

    @Override
    @CacheEvict(
            value = "societyAdmins",
            key = "#id"
    )
    public SocietyAdminResponse updateSocietyAdmin(
            Long id,
            UpdateSocietyAdminRequest request
    ) {

        SocietyAdmin societyAdmin =
                societyAdminRepository.findById(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Society admin not found"
                                ));

        societyAdmin.setSocietyId(
                request.getSocietyId()
        );

        SocietyAdmin updated =
                societyAdminRepository.save(
                        societyAdmin
                );

        return mapToResponse(updated);
    }

    @Override
    @CacheEvict(
            value = "societyAdmins",
            key = "#id"
    )
    public void deleteSocietyAdmin(Long id) {

        SocietyAdmin societyAdmin =
                societyAdminRepository.findById(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Society admin not found"
                                ));

        societyAdminRepository.delete(
                societyAdmin
        );
    }

    @Override
    @Cacheable(value = "allSocietyAdmins")
    public List<SocietyAdminResponse>
    getAllSocietyAdmins() {

        return societyAdminRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    @Cacheable(
            value = "societyAdminsBySociety",
            key = "#societyId"
    )
    public List<SocietyAdminResponse>
    getBySocietyId(Long societyId) {

        return societyAdminRepository
                .findBySocietyId(societyId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    @Cacheable(
            value = "societyIdByUser",
            key = "#userId"
    )
    public Long getSocietyIdByUserId(
            Long userId
    ) {

        SocietyAdmin societyAdmin =
                societyAdminRepository
                        .findByUserId(userId)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Society admin not found"
                                ));

        return societyAdmin.getSocietyId();
    }

    private SocietyAdminResponse mapToResponse(
            SocietyAdmin societyAdmin
    ) {

        return SocietyAdminResponse.builder()
                .id(societyAdmin.getId())
                .userId(societyAdmin.getUserId())
                .societyId(societyAdmin.getSocietyId())
                .build();
    }
}