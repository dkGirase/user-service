package com.digitalsociety.user.controller;

import com.digitalsociety.user.dto.request.CreateSecurityGuardRequest;
import com.digitalsociety.user.dto.request.UpdateSecurityGuardRequest;
import com.digitalsociety.user.dto.response.SecurityGuardResponse;
import com.digitalsociety.user.service.SecurityGuardService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/security-guards")
@RequiredArgsConstructor
public class SecurityGuardController {

    private final SecurityGuardService securityGuardService;

    @GetMapping
    @PreAuthorize("hasRole('SUPER_ADMIN')")
    public List<SecurityGuardResponse> getAllGuards() {
        return securityGuardService.getAllGuards();
    }


    @GetMapping("/society/{societyId}")
    @PreAuthorize("""
        @authorizationService.canAccessSociety(
            #societyId,
            authentication
        )
    """)
    public List<SecurityGuardResponse> getGuardsBySociety(
            @PathVariable Long societyId) {

        return securityGuardService.getGuardsBySocietyId(societyId);
    }


    @GetMapping("/{id}")
    @PreAuthorize("""
        @authorizationService.canAccessSecurityGuard(
            #id,
            authentication
        )
    """)
    public SecurityGuardResponse getSecurityGuardById(
            @PathVariable Long id) {

        return securityGuardService.getSecurityGuardById(id);
    }

    @PostMapping
    @PreAuthorize("""
        @authorizationService.canCreateGuard(
            #request.societyId,
            authentication
        )
    """)
    @ResponseStatus(HttpStatus.CREATED)
    public SecurityGuardResponse createSecurityGuard(
            @Valid @RequestBody CreateSecurityGuardRequest request) {

        return securityGuardService.createSecurityGuard(request);
    }

    @PatchMapping("/{id}")
    @PreAuthorize("""
        @authorizationService.canAccessSecurityGuard(
            #id,
            authentication
        )
    """)
    public SecurityGuardResponse updateSecurityGuard(
            @PathVariable Long id,
            @RequestBody UpdateSecurityGuardRequest request) {

        return securityGuardService.updateSecurityGuard(id, request);
    }


    @DeleteMapping("/{id}")
    @PreAuthorize("""
        @authorizationService.canManageGuard(
            #id,
            authentication
        )
    """)
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteSecurityGuard(@PathVariable Long id) {
        securityGuardService.deleteSecurityGuard(id);
    }
}