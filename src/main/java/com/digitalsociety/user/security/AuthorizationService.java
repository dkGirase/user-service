package com.digitalsociety.user.security;

import com.digitalsociety.user.entity.Owner;
import com.digitalsociety.user.entity.SecurityGuard;
import com.digitalsociety.user.entity.SocietyAdmin;
import com.digitalsociety.user.entity.Tenant;
import com.digitalsociety.user.repository.OwnerRepository;
import com.digitalsociety.user.repository.SecurityGuardRepository;
import com.digitalsociety.user.repository.SocietyAdminRepository;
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
    private final SocietyAdminRepository societyAdminRepository;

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


    public boolean canAccessTenant(
            Long tenantId,
            Authentication authentication) {

        Jwt jwt = (Jwt) authentication.getPrincipal();
        String role = jwt.getClaim("role");

        Object userClaim = jwt.getClaim("sub");
        Long jwtUserId = (userClaim != null)
                ? Long.valueOf(userClaim.toString()) : null;

        Object societyClaim = jwt.getClaim("societyId");
        Long jwtSocietyId = (societyClaim != null)
                ? Long.valueOf(societyClaim.toString()) : null;

        if ("SUPER_ADMIN".equals(role)) {
            return true;
        }

        Tenant tenant = tenantRepository
                .findById(tenantId)
                .orElse(null);

        if (tenant == null) {
            return false;
        }

        // Tenant can only see their own record
        if ("TENANT".equals(role)) {
            return tenant.getUserId().equals(jwtUserId);
        }

        // Owner can only see their own tenant
        if ("OWNER".equals(role)) {
            return tenant.getOwnerUserId().equals(jwtUserId);
        }

        if ("SOCIETY_ADMIN".equals(role)) {
            return tenant.getSocietyId().equals(jwtSocietyId);
        }

        return false;
    }



    public boolean canAccessSecurityGuard(
            Long guardId,
            Authentication authentication) {

        Jwt jwt = (Jwt) authentication.getPrincipal();
        String role = jwt.getClaim("role");

        // FIX: parse safely like you do in canViewOwner
        Object userClaim = jwt.getClaim("sub");
        Long jwtUserId = (userClaim != null)
                ? Long.valueOf(userClaim.toString()) : null;

        Object societyClaim = jwt.getClaim("societyId");
        Long jwtSocietyId = (societyClaim != null)
                ? Long.valueOf(societyClaim.toString()) : null;

        if ("SUPER_ADMIN".equals(role)) {
            return true;
        }

        SecurityGuard guard = securityGuardRepository
                .findById(guardId)
                .orElse(null);

        if (guard == null) {
            return false;
        }

        if ("SECURITY_GUARD".equals(role)) {
            return guard.getUserId().equals(jwtUserId);
        }

        if ("SOCIETY_ADMIN".equals(role)) {
            return guard.getSocietyId().equals(jwtSocietyId);
        }

        return false;
    }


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

    public boolean canManageGuard(
            Long guardId,
            Authentication authentication) {

        Jwt jwt = (Jwt) authentication.getPrincipal();
        String role = jwt.getClaim("role");

        Object societyClaim = jwt.getClaim("societyId");
        Long jwtSocietyId = (societyClaim != null)
                ? Long.valueOf(societyClaim.toString()) : null;

        if ("SUPER_ADMIN".equals(role)) {
            return true;
        }

        // OWNER and TENANT are explicitly denied
        if ("OWNER".equals(role) || "TENANT".equals(role)) {
            return false;
        }

        if ("SOCIETY_ADMIN".equals(role)) {
            SecurityGuard guard = securityGuardRepository
                    .findById(guardId)
                    .orElse(null);

            return guard != null
                    && guard.getSocietyId().equals(jwtSocietyId);
        }

        return false;
    }


    public boolean canCreateGuard(
            Long societyId,
            Authentication authentication) {

        Jwt jwt = (Jwt) authentication.getPrincipal();
        String role = jwt.getClaim("role");

        Object societyClaim = jwt.getClaim("societyId");
        Long jwtSocietyId = (societyClaim != null)
                ? Long.valueOf(societyClaim.toString()) : null;

        if ("SUPER_ADMIN".equals(role)) {
            return true;
        }

        return "SOCIETY_ADMIN".equals(role)
                && societyId.equals(jwtSocietyId);
    }

    public boolean canCreateTenant(
            Long ownerUserId,
            Long societyId,
            Authentication authentication) {

        Jwt jwt = (Jwt) authentication.getPrincipal();
        String role = jwt.getClaim("role");

        Object userClaim = jwt.getClaim("sub");
        Long jwtUserId = (userClaim != null)
                ? Long.valueOf(userClaim.toString()) : null;

        Object societyClaim = jwt.getClaim("societyId");
        Long jwtSocietyId = (societyClaim != null)
                ? Long.valueOf(societyClaim.toString()) : null;

        if ("SUPER_ADMIN".equals(role)) {
            return true;
        }

        // Explicitly deny — never reaches owner/admin check
        if ("TENANT".equals(role) || "SECURITY_GUARD".equals(role)) {
            return false;
        }

        if ("SOCIETY_ADMIN".equals(role)) {
            return societyId.equals(jwtSocietyId);
        }

        if ("OWNER".equals(role)) {
            return jwtUserId != null
                    && jwtUserId.equals(ownerUserId);
        }

        return false;
    }

    public boolean canDeleteTenant(
            Long tenantId,
            Authentication authentication) {

        Jwt jwt = (Jwt) authentication.getPrincipal();
        String role = jwt.getClaim("role");

        Object userClaim = jwt.getClaim("sub");
        Long jwtUserId = (userClaim != null)
                ? Long.valueOf(userClaim.toString()) : null;

        Object societyClaim = jwt.getClaim("societyId");
        Long jwtSocietyId = (societyClaim != null)
                ? Long.valueOf(societyClaim.toString()) : null;

        if ("SUPER_ADMIN".equals(role)) {
            return true;
        }

        Tenant tenant = tenantRepository
                .findById(tenantId)
                .orElse(null);

        if (tenant == null) {
            return false;
        }

        if ("SOCIETY_ADMIN".equals(role)) {
            return tenant.getSocietyId().equals(jwtSocietyId);
        }

        // Owner can only delete their own tenant
        if ("OWNER".equals(role)) {
            return tenant.getOwnerUserId().equals(jwtUserId);
        }

        // TENANT cannot delete themselves
        return false;
    }

    public boolean canAccessSocietyAdmin(
            Long societyAdminId,
            Authentication authentication) {

        Jwt jwt = (Jwt) authentication.getPrincipal();
        String role = jwt.getClaim("role");

        Object userClaim = jwt.getClaim("sub");
        Long jwtUserId = (userClaim != null)
                ? Long.valueOf(userClaim.toString()) : null;

        if ("SUPER_ADMIN".equals(role)) {
            return true;
        }

        if ("SOCIETY_ADMIN".equals(role)) {

            SocietyAdmin societyAdmin = societyAdminRepository
                    .findById(societyAdminId)
                    .orElse(null);

            return societyAdmin != null
                    && societyAdmin.getUserId().equals(jwtUserId);
        }

        return false;
    }

    public boolean canManageSocietyAdmin(
            Authentication authentication) {

        Jwt jwt = (Jwt) authentication.getPrincipal();
        String role = jwt.getClaim("role");

        return "SUPER_ADMIN".equals(role);
    }
}