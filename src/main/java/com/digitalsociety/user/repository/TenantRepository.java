package com.digitalsociety.user.repository;

import com.digitalsociety.user.entity.Tenant;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TenantRepository
        extends JpaRepository<Tenant, Long> {

    boolean existsByUserId(Long userId);

    boolean existsByOwnerUserId(Long ownerUserId);

    List<Tenant> findAllBySocietyId(Long societyId);

    Optional<Tenant> findByUserId(Long userId);
    boolean existsByUserIdAndFlatId(
            Long userId,
            Long flatId
    );
}