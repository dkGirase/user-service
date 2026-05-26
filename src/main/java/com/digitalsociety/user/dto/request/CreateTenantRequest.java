package com.digitalsociety.user.dto.request;

import com.digitalsociety.user.util.ValidationConstants;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.*;
import lombok.Data;

import java.time.LocalDate;

@Data
public class CreateTenantRequest {

    @NotNull(message = "User ID is required")
    private Long userId;

    private Long ownerUserId;

    @NotNull(message = "Society ID is required")
    private Long societyId;

    @NotNull(message = "Flat ID is required")
    private Long flatId;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate rentStartDate;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate rentEndDate;

    @Size(max = 50, message = "ID proof type must not exceed 50 characters")
    private String idProofType;

    @Size(max = 50, message = "ID proof number must not exceed 50 characters")
    private String idProofNumber;


    @Pattern(
            regexp = ValidationConstants.PHONE_REGEX,
            message = "Invalid emergency contact phone"
    )
    private String emergencyContactPhone;
}