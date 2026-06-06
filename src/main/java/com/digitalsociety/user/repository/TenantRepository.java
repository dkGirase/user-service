package com.digitalsociety.user.repository;

import com.digitalsociety.user.entity.Tenant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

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

    // Active tenant = no end date, or end date is today or future
    @Query("""
        SELECT t FROM Tenant t
        WHERE t.flatId = :flatId
          AND (t.rentEndDate IS NULL OR t.rentEndDate >= CURRENT_DATE)
        ORDER BY t.createdAt DESC
        """)
    Optional<Tenant> findActiveTenantByFlatId(@Param("flatId") Long flatId);
}