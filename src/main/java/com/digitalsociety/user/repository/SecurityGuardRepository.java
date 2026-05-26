package com.digitalsociety.user.repository;

import com.digitalsociety.user.entity.SecurityGuard;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface SecurityGuardRepository
        extends JpaRepository<SecurityGuard, Long> {

    boolean existsByUserId(Long userId);

    boolean existsByGuardIdNumber(String guardIdNumber);
    Optional<SecurityGuard> findByUserId(Long userId);
    // ADD this method to existing interface
    List<SecurityGuard> findAllBySocietyId(Long societyId);
}