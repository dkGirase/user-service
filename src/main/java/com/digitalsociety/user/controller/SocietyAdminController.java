package com.digitalsociety.user.controller;

import com.digitalsociety.user.dto.request.CreateSocietyAdminRequest;
import com.digitalsociety.user.dto.request.UpdateSocietyAdminRequest;
import com.digitalsociety.user.dto.response.SocietyAdminResponse;
import com.digitalsociety.user.service.SocietyAdminService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/society-admins")
@RequiredArgsConstructor
public class SocietyAdminController {

    private final SocietyAdminService societyAdminService;

    // SUPER_ADMIN only — get all society admins
    @GetMapping
    @PreAuthorize("hasRole('SUPER_ADMIN')")
    public List<SocietyAdminResponse> getAllSocietyAdmins() {
        return societyAdminService.getAllSocietyAdmins();
    }

    // SUPER_ADMIN only — get all admins of a specific society
    @GetMapping("/society/{societyId}")
    @PreAuthorize("hasRole('SUPER_ADMIN')")
    public List<SocietyAdminResponse> getBySocietyId(
            @PathVariable Long societyId) {

        return societyAdminService.getBySocietyId(societyId);
    }

    // SUPER_ADMIN — any admin
    // SOCIETY_ADMIN — self only
    @GetMapping("/{id}")
    @PreAuthorize("""
        @authorizationService.canAccessSocietyAdmin(
            #id,
            authentication
        )
    """)
    public SocietyAdminResponse getSocietyAdminById(
            @PathVariable Long id) {

        return societyAdminService.getSocietyAdminById(id);
    }

    // SUPER_ADMIN only
    @PostMapping
    @PreAuthorize("hasRole('SUPER_ADMIN')")
    @ResponseStatus(HttpStatus.CREATED)
    public SocietyAdminResponse createSocietyAdmin(
            @Valid @RequestBody CreateSocietyAdminRequest request) {

        return societyAdminService.createSocietyAdmin(request);
    }

    // SUPER_ADMIN — any admin
    // SOCIETY_ADMIN — self only
    @PatchMapping("/{id}")
    @PreAuthorize("""
        @authorizationService.canAccessSocietyAdmin(
            #id,
            authentication
        )
    """)
    public SocietyAdminResponse updateSocietyAdmin(
            @PathVariable Long id,
            @RequestBody UpdateSocietyAdminRequest request) {

        return societyAdminService.updateSocietyAdmin(id, request);
    }

    // SUPER_ADMIN only
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('SUPER_ADMIN')")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteSocietyAdmin(@PathVariable Long id) {
        societyAdminService.deleteSocietyAdmin(id);
    }
}