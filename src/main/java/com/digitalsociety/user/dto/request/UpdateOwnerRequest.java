package com.digitalsociety.user.dto.request;

import com.digitalsociety.user.enums.OwnershipType;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UpdateOwnerRequest {
    @NotNull(message = "Ownership type is required")
    private OwnershipType ownershipType;

    @NotNull(message = "Emergency contact is required")
    private String emergencyContactPhone;

    @NotNull(message = "Family member count is required")
    private Integer familyMembersCount;
}