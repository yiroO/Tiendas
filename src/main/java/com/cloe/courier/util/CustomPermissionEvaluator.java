package com.cloe.courier.util;

import com.cloe.courier.model.CustomUserDetails;
import com.cloe.courier.model.entity.Role;
import com.cloe.courier.model.entity.RoleAccess;
import org.springframework.security.access.PermissionEvaluator;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

import java.io.Serializable;

@Component
public class CustomPermissionEvaluator implements PermissionEvaluator {
    /**
     * @param authentication     represents the user in question. Should not be null.
     * @param targetDomainObject the domain object for which permissions should be
     *                           checked. May be null in which case implementations should return false, as the null
     *                           condition can be checked explicitly in the expression.
     * @param permission         a representation of the permission object as supplied by the
     *                           expression system. Not null.
     * @return true if the permission is granted, false otherwise
     */
    @Override
    public boolean hasPermission(Authentication authentication, Object targetDomainObject, Object permission) {
        if (authentication == null || !(authentication.getPrincipal() instanceof CustomUserDetails)) {
            return false;
        }

        CustomUserDetails user = (CustomUserDetails) authentication.getPrincipal();

        if (user.isSuperUser()) {
            return true;
        }

        String module = (String) targetDomainObject;
        String requiredPermission = (String) permission;

        for (Role role : user.getRoles()) {
            for (RoleAccess access : role.getAccesses()) {
                if (access.getModule().equals(module)) {
                    return access.getPermissions().contains("ALL") || access.getPermissions().contains(requiredPermission);
                }
            }
        }

        return false;
    }

    /**
     * Alternative method for evaluating a permission where only the identifier of the
     * target object is available, rather than the target instance itself.
     *
     * @param authentication represents the user in question. Should not be null.
     * @param targetId       the identifier for the object instance (usually a Long)
     * @param targetType     a String representing the target's type (usually a Java
     *                       classname). Not null.
     * @param permission     a representation of the permission object as supplied by the
     *                       expression system. Not null.
     * @return true if the permission is granted, false otherwise
     */
    @Override
    public boolean hasPermission(Authentication authentication, Serializable targetId, String targetType, Object permission) {
        return false;
    }
}
