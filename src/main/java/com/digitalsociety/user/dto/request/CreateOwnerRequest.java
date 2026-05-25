package com.digitalsociety.user.dto.request;

import com.digitalsociety.user.enums.OwnershipType;
import com.digitalsociety.user.util.ValidationConstants;
import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class CreateOwnerRequest {

    @NotNull(message = "User ID is required")
    private Long userId;

    @NotNull(message = "Society ID is required")
    private Long societyId;

    @NotNull(message = "Flat ID is required")
    private Long flatId;

    @NotNull(message = "Ownership type is required")
    private OwnershipType ownershipType;

    @Pattern(
            regexp = ValidationConstants.PHONE_REGEX,
            message = "Invalid emergency contact phone"
    )
    private String emergencyContactPhone;

    @Min(value = 0)
    @Max(value = 20)
    private Integer familyMembersCount;
}