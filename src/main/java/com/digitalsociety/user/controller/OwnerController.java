package com.digitalsociety.user.controller;

import com.digitalsociety.user.dto.request.CreateOwnerRequest;
import com.digitalsociety.user.dto.request.UpdateOwnerRequest;
import com.digitalsociety.user.dto.response.OwnerResponse;
import com.digitalsociety.user.service.OwnerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/owners")
@RequiredArgsConstructor
public class OwnerController {

    private final OwnerService ownerService;

    @PostMapping

    @PreAuthorize("""
            @authorizationService.canCreateOwner(
                 #request.societyId,
                 authentication
             )
""")
    @ResponseStatus(HttpStatus.CREATED)
    public OwnerResponse createOwner(
            @Valid @RequestBody
            CreateOwnerRequest request) {

        return ownerService.createOwner(request);
    }

    @GetMapping("/{id}")

    @PreAuthorize("""
@authorizationService.canViewOwner(
    #id,
    authentication
)
""")
    public OwnerResponse getOwnerById(
            @PathVariable Long id) {

        return ownerService.getOwnerById(id);
    }

    @GetMapping
    @PreAuthorize("hasRole('SUPER_ADMIN')")
    public List<OwnerResponse> getAllOwners() {

        return ownerService.getAllOwners();
    }

    @GetMapping("/society/{societyId}")
    @PreAuthorize("""
@authorizationService.canAccessSociety(
    #societyId,
    authentication
)
""")
    public List<OwnerResponse> getOwnersBySocietyId(
            @PathVariable Long societyId) {

        return ownerService
                .getOwnersBySocietyId(societyId);
    }

    @PatchMapping("/{id}")

    @PreAuthorize("""
@authorizationService.canUpdateOwner(
    #id,
    authentication
)
""")
    public OwnerResponse updateOwner(
            @PathVariable Long id,
            @RequestBody UpdateOwnerRequest request) {

        return ownerService.updateOwner(id, request);
    }

    @DeleteMapping("/{id}")

    @PreAuthorize("""
           @authorizationService.canDeleteOwner(
                              #id,
                              authentication
                          )
""")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteOwner(
            @PathVariable Long id) {

        ownerService.deleteOwner(id);
    }
}