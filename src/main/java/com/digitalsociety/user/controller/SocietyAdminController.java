package com.digitalsociety.user.controller;

import com.digitalsociety.user.dto.request.CreateSocietyAdminRequest;
import com.digitalsociety.user.dto.request.UpdateSocietyAdminRequest;
import com.digitalsociety.user.dto.response.SocietyAdminResponse;
import com.digitalsociety.user.service.SocietyAdminService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/society-admins")
@RequiredArgsConstructor
public class SocietyAdminController {

    private final SocietyAdminService
            societyAdminService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public SocietyAdminResponse create(
            @Valid
            @RequestBody
            CreateSocietyAdminRequest request
    ) {

        return societyAdminService
                .createSocietyAdmin(request);
    }

    @GetMapping("/{id}")
    public SocietyAdminResponse getById(
            @PathVariable Long id
    ) {

        return societyAdminService
                .getSocietyAdminById(id);
    }

    @PutMapping("/{id}")
    public SocietyAdminResponse update(
            @PathVariable Long id,
            @Valid
            @RequestBody
            UpdateSocietyAdminRequest request
    ) {

        return societyAdminService
                .updateSocietyAdmin(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(
            @PathVariable Long id
    ) {

        societyAdminService
                .deleteSocietyAdmin(id);
    }

    @GetMapping
    public List<SocietyAdminResponse> getAll() {

        return societyAdminService
                .getAllSocietyAdmins();
    }

    @GetMapping("/society/{societyId}")
    public List<SocietyAdminResponse>
    getBySocietyId(
            @PathVariable Long societyId
    ) {

        return societyAdminService
                .getBySocietyId(societyId);
    }
}