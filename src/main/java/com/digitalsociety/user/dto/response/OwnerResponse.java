package com.digitalsociety.user.dto.response;

import com.digitalsociety.user.enums.OwnershipType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor  // <--- Jackson needs this to create an empty instance first
@AllArgsConstructor
public class OwnerResponse {

    private Long id;
    private Long userId;
    private Long societyId;
    private Long flatId;
    private OwnershipType ownershipType;
    private String emergencyContactPhone;
    private Integer familyMembersCount;
}