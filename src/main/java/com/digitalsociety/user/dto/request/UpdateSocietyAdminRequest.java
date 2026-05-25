package com.digitalsociety.user.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UpdateSocietyAdminRequest {

    @NotNull(message = "Society ID is required")
    private Long societyId;
}