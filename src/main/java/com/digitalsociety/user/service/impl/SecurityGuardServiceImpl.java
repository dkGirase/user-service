package com.digitalsociety.user.service.impl;

import com.digitalsociety.user.dto.request.CreateSecurityGuardRequest;
import com.digitalsociety.user.dto.request.UpdateSecurityGuardRequest;
import com.digitalsociety.user.dto.response.SecurityGuardResponse;
import com.digitalsociety.user.entity.SecurityGuard;
import com.digitalsociety.user.exception.DuplicateResourceException;
import com.digitalsociety.user.exception.ResourceNotFoundException;
import com.digitalsociety.user.repository.SecurityGuardRepository;
import com.digitalsociety.user.service.SecurityGuardService;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SecurityGuardServiceImpl implements SecurityGuardService {

    private final SecurityGuardRepository securityGuardRepository;

    @Override
    public SecurityGuardResponse createSecurityGuard(
            CreateSecurityGuardRequest request) {

        if (securityGuardRepository.existsByUserId(request.getUserId())) {
            throw new DuplicateResourceException("Security guard already exists");
        }

        if (securityGuardRepository.existsByGuardIdNumber(request.getGuardIdNumber())) {
            throw new DuplicateResourceException("Guard ID already exists");
        }

        SecurityGuard securityGuard = SecurityGuard.builder()
                .userId(request.getUserId())
                .societyId(request.getSocietyId())
                .shift(request.getShift())
                .assignedGate(request.getAssignedGate())
                .guardIdNumber(request.getGuardIdNumber())
                .build();

        SecurityGuard savedGuard = securityGuardRepository.save(securityGuard);
        return mapToResponse(savedGuard);
    }

    @Override
    public SecurityGuardResponse getSecurityGuardById(Long id) {

        SecurityGuard securityGuard = securityGuardRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Security guard not found"));

        return mapToResponse(securityGuard);
    }

    // NEW: Super admin gets all guards across all societies
    @Override
    @Cacheable(value = "guards", key = "'all'")
    public List<SecurityGuardResponse> getAllGuards() {

        return securityGuardRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    // NEW: Society admin gets all guards of their society
    @Override
    @Cacheable(value = "guards", key = "'society_' + #societyId")
    public List<SecurityGuardResponse> getGuardsBySocietyId(Long societyId) {

        return securityGuardRepository.findAllBySocietyId(societyId)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    // Evict the specific guard + society list + all-list caches on update
    @CacheEvict(value = "guards", allEntries = true)
    public SecurityGuardResponse updateSecurityGuard(
            Long id, UpdateSecurityGuardRequest request) {

        SecurityGuard securityGuard = securityGuardRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Security guard not found"));

        if (request.getShift() != null) {
            securityGuard.setShift(request.getShift());
        }

        if (request.getAssignedGate() != null) {
            securityGuard.setAssignedGate(request.getAssignedGate());
        }

        SecurityGuard updatedGuard = securityGuardRepository.save(securityGuard);
        return mapToResponse(updatedGuard);
    }

    @Override
    @CacheEvict(value = "guards", allEntries = true)
    public void deleteSecurityGuard(Long id) {

        SecurityGuard securityGuard = securityGuardRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Security guard not found"));

        securityGuardRepository.delete(securityGuard);
    }

    private SecurityGuardResponse mapToResponse(SecurityGuard securityGuard) {

        return SecurityGuardResponse.builder()
                .id(securityGuard.getId())
                .userId(securityGuard.getUserId())
                .societyId(securityGuard.getSocietyId())
                .shift(securityGuard.getShift())
                .assignedGate(securityGuard.getAssignedGate())
                .guardIdNumber(securityGuard.getGuardIdNumber())
                .build();
    }
}