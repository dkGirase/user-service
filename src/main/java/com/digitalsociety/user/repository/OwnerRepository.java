package com.digitalsociety.user.repository;

import com.digitalsociety.user.entity.Owner;
import com.digitalsociety.user.enums.OwnershipType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface OwnerRepository
        extends JpaRepository<Owner, Long> {

    boolean existsByUserId(Long userId);
    List<Owner> findBySocietyId(Long societyId);
    Optional<Owner> findByUserId(Long userId);
    boolean existsByFlatIdAndOwnershipType(
            Long flatId,
            OwnershipType ownershipType
    );
    boolean existsByUserIdAndFlatId(
            Long userId,
            Long flatId
    );
    Optional<Owner> findByFlatId(Long flatId);

}