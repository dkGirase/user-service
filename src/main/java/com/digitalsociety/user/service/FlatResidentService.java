package com.digitalsociety.user.service;

import com.digitalsociety.user.dto.response.FlatAssignmentResponse;

public interface FlatResidentService {

    FlatAssignmentResponse checkUserFlatAssignment(
            Long userId,
            Long flatId
    );
}