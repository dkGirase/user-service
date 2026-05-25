package com.digitalsociety.user.dto.response;

import com.digitalsociety.user.enums.Gate;
import com.digitalsociety.user.enums.GuardShift;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class SecurityGuardResponse {

    private Long id;
    private Long userId;
    private Long societyId;
    private GuardShift shift;
    private Gate assignedGate;
    private String guardIdNumber;
}