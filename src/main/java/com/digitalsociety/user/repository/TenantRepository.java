package com.digitalsociety.user.repository;

import com.digitalsociety.user.entity.Tenant;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TenantRepository
        extends JpaRepository<Tenant, Long> {

    boolean existsByUserId(Long userId);
    Optional<Tenant> findByUserId(Long userId);
}