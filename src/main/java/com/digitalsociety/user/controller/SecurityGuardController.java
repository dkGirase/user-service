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

@RestController
@RequestMapping("/api/v1/security-guards")
@RequiredArgsConstructor
public class SecurityGuardController {

    private final SecurityGuardService
            securityGuardService;

    @PostMapping

    @PreAuthorize("""
    hasAnyRole(
    'SUPER_ADMIN',
    'SOCIETY_ADMIN'
    )
    """)

    @ResponseStatus(HttpStatus.CREATED)
    public SecurityGuardResponse
    createSecurityGuard(
            @Valid @RequestBody
            CreateSecurityGuardRequest request) {

        return securityGuardService
                .createSecurityGuard(request);
    }

    @GetMapping("/{id}")

    @PreAuthorize("""
hasAnyRole(
'SUPER_ADMIN',
'SOCIETY_ADMIN'
)
or
@authorizationService.canAccessSecurityGuard(
#id,
authentication
)
""")

    public SecurityGuardResponse
    getSecurityGuardById(
            @PathVariable Long id) {

        return securityGuardService
                .getSecurityGuardById(id);
    }

    @PutMapping("/{id}")

    @PreAuthorize("""
hasAnyRole(
'SUPER_ADMIN',
'SOCIETY_ADMIN'
)
or
@authorizationService.canAccessSecurityGuard(
#id,
authentication
)
""")

    public SecurityGuardResponse
    updateSecurityGuard(
            @PathVariable Long id,
            @RequestBody
            UpdateSecurityGuardRequest request) {

        return securityGuardService
                .updateSecurityGuard(
                        id,
                        request);
    }

    @DeleteMapping("/{id}")

    @PreAuthorize("""
    hasAnyRole(
    'SUPER_ADMIN',
    'SOCIETY_ADMIN'
    )
    """)

    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteSecurityGuard(
            @PathVariable Long id) {

        securityGuardService
                .deleteSecurityGuard(id);
    }
}