package com.digitalsociety.user.dto.request;

import com.digitalsociety.user.enums.Gate;
import com.digitalsociety.user.enums.GuardShift;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CreateSecurityGuardRequest {

    @NotNull(message = "User ID is required")
    private Long userId;

    @NotNull(message = "Society ID is required")
    private Long societyId;

    @NotNull(message = "Shift is required. Valid values: MORNING, EVENING, NIGHT")
    private GuardShift shift;

    @NotNull(message = "Assigned gate is required. Valid values: GATE_A, GATE_B, GATE_C, GATE_D")
    private Gate assignedGate;

    @NotBlank(message = "Guard ID number is required")
    @Size(min = 3, max = 20, message = "Guard ID number must be between 3 and 20 characters")
    @Pattern(
            regexp = "^[A-Z0-9\\-]+$",
            message = "Guard ID number must contain only uppercase letters, numbers, and hyphens (e.g. GRD-2024-001)"
    )
    private String guardIdNumber;
}