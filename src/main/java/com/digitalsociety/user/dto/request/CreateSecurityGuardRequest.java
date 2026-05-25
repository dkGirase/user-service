package com.digitalsociety.user.dto.request;

import com.digitalsociety.user.enums.Gate;
import com.digitalsociety.user.enums.GuardShift;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreateSecurityGuardRequest {

    @NotNull
    private Long userId;

    @NotNull
    private Long societyId;

    @NotNull
    private GuardShift shift;

    @NotNull
    private Gate assignedGate;

    @NotBlank
    private String guardIdNumber;
}