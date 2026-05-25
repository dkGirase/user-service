package com.digitalsociety.user.dto.request;

import com.digitalsociety.user.util.ValidationConstants;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.time.LocalDate;

@Data
public class CreateTenantRequest {

    @NotNull
    private Long userId;

    private Long ownerUserId;

    @NotNull
    private Long societyId;

    @NotNull
    private Long flatId;

    private LocalDate rentStartDate;

    private LocalDate rentEndDate;

    @Size(max = 50)
    private String idProofType;

    @Size(max = 50)
    private String idProofNumber;

    private String idProofFileUrl;

    @Pattern(
            regexp = ValidationConstants.PHONE_REGEX,
            message = "Invalid emergency contact phone"
    )
    private String emergencyContactPhone;
}