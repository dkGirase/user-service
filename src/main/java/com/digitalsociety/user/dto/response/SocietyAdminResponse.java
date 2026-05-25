package com.digitalsociety.user.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class SocietyAdminResponse {

    private Long id;

    private Long userId;

    private Long societyId;
}