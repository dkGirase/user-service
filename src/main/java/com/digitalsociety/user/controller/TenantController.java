package com.digitalsociety.user.controller;

import com.digitalsociety.user.dto.request.CreateTenantRequest;
import com.digitalsociety.user.dto.request.UpdateTenantRequest;
import com.digitalsociety.user.dto.response.TenantResponse;
import com.digitalsociety.user.service.TenantService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/v1/tenants")
@RequiredArgsConstructor
public class TenantController {

    private final TenantService tenantService;

    // SUPER_ADMIN only — all tenants across all societies
    @GetMapping
    @PreAuthorize("hasRole('SUPER_ADMIN')")
    public List<TenantResponse> getAllTenants() {
        return tenantService.getAllTenants();
    }

    // SUPER_ADMIN + SOCIETY_ADMIN (own society) — all tenants of a society
    @GetMapping("/society/{societyId}")
    @PreAuthorize("""
        @authorizationService.canAccessSociety(
            #societyId,
            authentication
        )
    """)
    public List<TenantResponse> getTenantsBySociety(
            @PathVariable Long societyId) {

        return tenantService.getTenantsBySocietyId(societyId);
    }

    // SUPER_ADMIN, SOCIETY_ADMIN (own society), OWNER (own tenant), TENANT (self)
    @GetMapping("/{id}")
    @PreAuthorize("""
        @authorizationService.canAccessTenant(
            #id,
            authentication
        )
    """)
    public TenantResponse getTenantById(
            @PathVariable Long id) {

        return tenantService.getTenantById(id);
    }

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @PreAuthorize("""
        @authorizationService.canCreateTenant(
            #request.ownerUserId,
            #request.societyId,
            authentication
        )
    """)
    @ResponseStatus(HttpStatus.CREATED)
    public TenantResponse createTenant(
            @Valid @RequestPart("data") CreateTenantRequest request,
            @RequestPart(value = "idProofFile", required = false)
            MultipartFile idProofFile) {

        return tenantService.createTenant(request, idProofFile);
    }

    // SUPER_ADMIN, SOCIETY_ADMIN (own society), OWNER (own tenant), TENANT (self)
    @PatchMapping(value = "/{id}",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @PreAuthorize("""
        @authorizationService.canAccessTenant(
            #id,
            authentication
        )
    """)
    public TenantResponse updateTenant(
            @PathVariable Long id,
            @RequestPart("data") UpdateTenantRequest request,
            @RequestPart(value = "idProofFile", required = false)
            MultipartFile idProofFile) {

        return tenantService.updateTenant(id, request, idProofFile);
    }

    // SUPER_ADMIN, SOCIETY_ADMIN (own society), OWNER (own tenant only)
    // TENANT cannot delete themselves
    @DeleteMapping("/{id}")
    @PreAuthorize("""
        @authorizationService.canDeleteTenant(
            #id,
            authentication
        )
    """)
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteTenant(@PathVariable Long id) {
        tenantService.deleteTenant(id);
    }
}