package com.digitalsociety.user.security;

import com.digitalsociety.user.entity.Owner;
import com.digitalsociety.user.entity.SecurityGuard;
import com.digitalsociety.user.entity.Tenant;
import com.digitalsociety.user.repository.OwnerRepository;
import com.digitalsociety.user.repository.SecurityGuardRepository;
import com.digitalsociety.user.repository.TenantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Service;

@Service("authorizationService")
@RequiredArgsConstructor
public class AuthorizationService {

    private final OwnerRepository ownerRepository;
    private final TenantRepository tenantRepository;
    private final SecurityGuardRepository
            securityGuardRepository;

    public boolean canViewOwner(
            Long ownerId,
            Authentication authentication) {

        Jwt jwt =
                (Jwt) authentication.getPrincipal();

        String role =
                jwt.getClaim("role");

        Object subClaim = jwt.getClaim("sub");
        Long jwtUserId = (subClaim != null) ? Long.valueOf(subClaim.toString()) : null;

        Object societyClaim = jwt.getClaim("societyId");
        Long jwtSocietyId = (societyClaim != null) ? Long.valueOf(societyClaim.toString()) : null;

        if ("SUPER_ADMIN".equals(role)) {
            return true;
        }

        Owner owner = ownerRepository
                .findById(ownerId)
                .orElse(null);

        if (owner == null) {
            return false;
        }

        // OWNER -> self only
        if ("OWNER".equals(role)) {

            return owner.getUserId()
                    .equals(jwtUserId);
        }

        // SOCIETY_ADMIN -> same society
        if ("SOCIETY_ADMIN".equals(role)) {

            return owner.getSocietyId()
                    .equals(jwtSocietyId);
        }


        return false;
    }

    public boolean canUpdateOwner(
            Long ownerId,
            Authentication authentication) {

        Jwt jwt =
                (Jwt) authentication.getPrincipal();

        String role =
                jwt.getClaim("role");

        Long jwtUserId =
                jwt.getClaim("userId");

        Long jwtSocietyId =
                jwt.getClaim("societyId");

        if ("SUPER_ADMIN".equals(role)) {
            return true;
        }

        Owner owner = ownerRepository
                .findById(ownerId)
                .orElse(null);

        if (owner == null) {
            return false;
        }

        // OWNER -> self only
        if ("OWNER".equals(role)) {

            return owner.getUserId()
                    .equals(jwtUserId);
        }

        // SOCIETY_ADMIN -> same society
        if ("SOCIETY_ADMIN".equals(role)) {

            return owner.getSocietyId()
                    .equals(jwtSocietyId);
        }

        return false;
    }

    public boolean canDeleteOwner(
            Long ownerId,
            Authentication authentication) {

        Jwt jwt =
                (Jwt) authentication.getPrincipal();

        String role =
                jwt.getClaim("role");

        Long jwtSocietyId =
                jwt.getClaim("societyId");

        // SUPER_ADMIN
        if ("SUPER_ADMIN".equals(role)) {
            return true;
        }

        // ONLY SOCIETY_ADMIN
        if (!"SOCIETY_ADMIN".equals(role)) {
            return false;
        }

        Owner owner = ownerRepository
                .findById(ownerId)
                .orElse(null);

        return owner != null
                &&
                owner.getSocietyId()
                        .equals(jwtSocietyId);
    }

    public boolean canCreateOwner(
            Long societyId,
            Authentication authentication) {

        Jwt jwt =
                (Jwt) authentication.getPrincipal();

        String role =
                jwt.getClaim("role");

        Long jwtSocietyId =
                jwt.getClaim("societyId");

        if ("SUPER_ADMIN".equals(role)) {
            return true;
        }

        return "SOCIETY_ADMIN".equals(role)
                &&
                societyId.equals(jwtSocietyId);
    }

    /*
     * TENANT ACCESS
     */
    public boolean canAccessTenant(
            Long tenantId,
            Authentication authentication) {

        Jwt jwt =
                (Jwt) authentication.getPrincipal();

        String role =
                jwt.getClaim("role");

        Long jwtUserId =
                jwt.getClaim("userId");

        Long jwtSocietyId =
                jwt.getClaim("societyId");

        if ("SUPER_ADMIN".equals(role)) {
            return true;
        }

        Tenant tenant = tenantRepository
                .findById(tenantId)
                .orElse(null);

        if (tenant == null) {
            return false;
        }

        if ("TENANT".equals(role)) {

            return tenant.getUserId()
                    .equals(jwtUserId);
        }

        if ("SOCIETY_ADMIN".equals(role)) {

            return tenant.getSocietyId()
                    .equals(jwtSocietyId);
        }

        return false;
    }

    /*
     * SECURITY GUARD ACCESS
     */
    public boolean canAccessSecurityGuard(
            Long guardId,
            Authentication authentication) {

        Jwt jwt =
                (Jwt) authentication.getPrincipal();

        String role =
                jwt.getClaim("role");

        Long jwtUserId =
                jwt.getClaim("userId");

        Long jwtSocietyId =
                jwt.getClaim("societyId");

        if ("SUPER_ADMIN".equals(role)) {
            return true;
        }

        SecurityGuard guard =
                securityGuardRepository
                        .findById(guardId)
                        .orElse(null);

        if (guard == null) {
            return false;
        }

        if ("SECURITY_GUARD".equals(role)) {

            return guard.getUserId()
                    .equals(jwtUserId);
        }

        if ("SOCIETY_ADMIN".equals(role)) {

            return guard.getSocietyId()
                    .equals(jwtSocietyId);
        }

        return false;
    }

    /*
     * SOCIETY ACCESS
     */
    public boolean canAccessSociety(
            Long societyId,
            Authentication authentication) {

        Jwt jwt =
                (Jwt) authentication.getPrincipal();

        String role =
                jwt.getClaim("role");

        Long jwtSocietyId =
                jwt.getClaim("societyId");

        if ("SUPER_ADMIN".equals(role)) {
            return true;
        }

        return "SOCIETY_ADMIN".equals(role)
                &&
                societyId.equals(jwtSocietyId);
    }
}