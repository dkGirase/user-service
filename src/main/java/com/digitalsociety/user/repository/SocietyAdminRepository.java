package com.digitalsociety.user.repository;

import com.digitalsociety.user.entity.Owner;
import com.digitalsociety.user.entity.SocietyAdmin;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface SocietyAdminRepository
        extends JpaRepository<SocietyAdmin, Long> {

    boolean existsByUserId(Long userId);

    Optional<SocietyAdmin> findByUserId(Long userId);

    List<SocietyAdmin> findBySocietyId(Long societyId);
}