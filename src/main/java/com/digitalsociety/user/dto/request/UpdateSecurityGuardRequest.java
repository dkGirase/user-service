package com.digitalsociety.user.dto.request;

import com.digitalsociety.user.enums.Gate;
import com.digitalsociety.user.enums.GuardShift;
import lombok.Data;

@Data
public class UpdateSecurityGuardRequest {

    private GuardShift shift;

    private Gate assignedGate;
}