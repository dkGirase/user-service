package com.digitalsociety.user.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreateSocietyAdminRequest {

    @NotNull(message = "User ID is required")
    private Long userId;

    @NotNull(message = "Society ID is required")
    private Long societyId;
}