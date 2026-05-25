package com.digitalsociety.user.entity;

import com.digitalsociety.user.enums.Gate;
import com.digitalsociety.user.enums.GuardShift;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "security_guards")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SecurityGuard {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private Long userId;

    @Column(nullable = false)
    private Long societyId;

    @Enumerated(EnumType.STRING)
    private GuardShift shift;

    @Enumerated(EnumType.STRING)
    private Gate assignedGate;

    @Column(unique = true)
    private String guardIdNumber;

    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    @PrePersist
    public void prePersist() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    public void preUpdate() {
        updatedAt = LocalDateTime.now();
    }
}