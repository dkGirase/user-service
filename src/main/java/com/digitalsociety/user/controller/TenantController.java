package com.digitalsociety.user.controller;

import com.digitalsociety.user.dto.request.CreateTenantRequest;
import com.digitalsociety.user.dto.request.UpdateTenantRequest;
import com.digitalsociety.user.dto.response.TenantResponse;
import com.digitalsociety.user.service.TenantService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/tenants")
@RequiredArgsConstructor
public class TenantController {

    private final TenantService tenantService;

    @PostMapping

    @PreAuthorize("""
    hasAnyRole(
    'SUPER_ADMIN',
    'SOCIETY_ADMIN',
    'OWNER'
    )
    """)

    @ResponseStatus(HttpStatus.CREATED)
    public TenantResponse createTenant(
            @Valid @RequestBody
            CreateTenantRequest request) {

        return tenantService.createTenant(request);
    }

    @GetMapping("/{id}")

    @PreAuthorize("""
hasAnyRole(
'SUPER_ADMIN',
'SOCIETY_ADMIN'
)
or
@authorizationService.canAccessTenant(
#id,
authentication
)
""")

    public TenantResponse getTenantById(
            @PathVariable Long id) {

        return tenantService.getTenantById(id);
    }

    @PutMapping("/{id}")

    @PreAuthorize("""
hasAnyRole(
'SUPER_ADMIN',
'SOCIETY_ADMIN'
)
or
@authorizationService.canAccessTenant(
#id,
authentication
)
""")

    public TenantResponse updateTenant(
            @PathVariable Long id,
            @RequestBody
            UpdateTenantRequest request) {

        return tenantService.updateTenant(
                id,
                request);
    }

    @DeleteMapping("/{id}")

    @PreAuthorize("""
    hasAnyRole(
    'SUPER_ADMIN',
    'SOCIETY_ADMIN',
    'OWNER'
    )
    """)

    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteTenant(
            @PathVariable Long id) {

        tenantService.deleteTenant(id);
    }
}