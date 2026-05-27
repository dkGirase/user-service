package com.digitalsociety.user.controller.internal;

import com.digitalsociety.user.dto.response.FlatAssignmentResponse;
import com.digitalsociety.user.service.FlatResidentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/internal/flat-residents")
@RequiredArgsConstructor
public class FlatResidentInternalController {

    private final FlatResidentService flatResidentService;

    @GetMapping("/check-assignment")
    public FlatAssignmentResponse checkAssignment(
            @RequestParam Long userId,
            @RequestParam Long flatId) {

        return flatResidentService
                .checkUserFlatAssignment(
                        userId,
                        flatId
                );
    }
}