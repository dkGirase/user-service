package com.digitalsociety.user.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class TenantResponse {

    private Long id;
    private Long userId;
    private Long ownerUserId;
    private Long societyId;
    private Long flatId;
}