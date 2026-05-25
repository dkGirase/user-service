package com.digitalsociety.user.dto.request;

import lombok.Data;

import java.time.LocalDate;

@Data
public class UpdateTenantRequest {

    private LocalDate rentStartDate;

    private LocalDate rentEndDate;

    private String emergencyContactPhone;

    private String idProofType;

    private String idProofNumber;

    private String idProofFileUrl;
}