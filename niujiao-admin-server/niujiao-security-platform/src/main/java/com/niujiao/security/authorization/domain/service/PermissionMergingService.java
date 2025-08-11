package com.niujiao.security.authorization.domain.service;

import com.niujiao.security.iam.domain.model.role.RoleDataPermission;
import com.niujiao.security.iam.domain.model.role.RoleFieldPermission;
import com.niujiao.security.iam.domain.model.role.RolePermission;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;

/**
 * PermissionMergingService Domain Service
 * Implements the final strategy for merging permissions from multiple roles.
 * - Functional permissions: Union (OR) - permissions are additive
 * - Data permissions (row): Union (OR) - expands data visibility range
 * - Field permissions (column): Intersection (AND) - follows least privilege principle
 */
@Service
public class PermissionMergingService {
    
    /**
     * Merge functional permissions from multiple roles
     * Strategy: Union (OR) - permissions are additive
     * 
     * @param rolePermissionsList list of role permissions from different roles
     * @return merged functional permissions
     */
    public Set<RolePermission> mergeFunctionalPermissions(Set<RolePermission>... rolePermissionsList) {
        Set<RolePermission> mergedPermissions = new HashSet<>();
        
        if (rolePermissionsList == null) {
            return mergedPermissions;
        }
        
        for (Set<RolePermission> rolePermissions : rolePermissionsList) {
            if (rolePermissions != null) {
                mergedPermissions.addAll(rolePermissions);
            }
        }
        
        return mergedPermissions;
    }
    
    /**
     * Merge data permissions from multiple roles
     * Strategy: Union (OR) - expands data visibility range
     * 
     * @param roleDataPermissionsList list of role data permissions from different roles
     * @return merged data permissions
     */
    public Set<RoleDataPermission> mergeDataPermissions(Set<RoleDataPermission>... roleDataPermissionsList) {
        Set<RoleDataPermission> mergedDataPermissions = new HashSet<>();
        
        if (roleDataPermissionsList == null) {
            return mergedDataPermissions;
        }
        
        for (Set<RoleDataPermission> roleDataPermissions : roleDataPermissionsList) {
            if (roleDataPermissions != null) {
                mergedDataPermissions.addAll(roleDataPermissions);
            }
        }
        
        return mergedDataPermissions;
    }
    
    /**
     * Merge field permissions from multiple roles
     * Strategy: Intersection (AND) - follows least privilege principle
     * Only fields that are allowed by ALL roles are permitted
     * 
     * @param roleFieldPermissionsList list of role field permissions from different roles
     * @return merged field permissions
     */
    public Set<RoleFieldPermission> mergeFieldPermissions(Set<RoleFieldPermission>... roleFieldPermissionsList) {
        Set<RoleFieldPermission> mergedFieldPermissions = new HashSet<>();
        
        if (roleFieldPermissionsList == null || roleFieldPermissionsList.length == 0) {
            return mergedFieldPermissions;
        }
        
        // Find the intersection of allowed fields across all roles
        Set<String> commonAllowedFields = null;
        
        for (Set<RoleFieldPermission> roleFieldPermissions : roleFieldPermissionsList) {
            if (roleFieldPermissions != null && !roleFieldPermissions.isEmpty()) {
                Set<String> currentAllowedFields = new HashSet<>();
                
                for (RoleFieldPermission fieldPermission : roleFieldPermissions) {
                    currentAllowedFields.addAll(fieldPermission.getAllowedFields());
                }
                
                if (commonAllowedFields == null) {
                    commonAllowedFields = new HashSet<>(currentAllowedFields);
                } else {
                    commonAllowedFields.retainAll(currentAllowedFields);
                }
            }
        }
        
        // Create merged field permissions with common allowed fields
        if (commonAllowedFields != null && !commonAllowedFields.isEmpty()) {
            // Use the first role's permission as template for resource and permission code
            for (Set<RoleFieldPermission> roleFieldPermissions : roleFieldPermissionsList) {
                if (roleFieldPermissions != null && !roleFieldPermissions.isEmpty()) {
                    RoleFieldPermission template = roleFieldPermissions.iterator().next();
                    RoleFieldPermission mergedPermission = new RoleFieldPermission(
                        template.getRoleId(),
                        template.getPermissionCode(),
                        template.getResourceCode(),
                        commonAllowedFields
                    );
                    mergedFieldPermissions.add(mergedPermission);
                    break;
                }
            }
        }
        
        return mergedFieldPermissions;
    }
    
    /**
     * Get all unique permission codes from merged functional permissions
     * 
     * @param mergedPermissions merged functional permissions
     * @return set of unique permission codes
     */
    public Set<String> extractPermissionCodes(Set<RolePermission> mergedPermissions) {
        Set<String> permissionCodes = new HashSet<>();
        
        if (mergedPermissions != null) {
            for (RolePermission permission : mergedPermissions) {
                if (permission.getPermissionCode() != null) {
                    permissionCodes.add(permission.getPermissionCode());
                }
            }
        }
        
        return permissionCodes;
    }
    
    /**
     * Get all unique resource codes from merged functional permissions
     * 
     * @param mergedPermissions merged functional permissions
     * @return set of unique resource codes
     */
    public Set<String> extractResourceCodes(Set<RolePermission> mergedPermissions) {
        Set<String> resourceCodes = new HashSet<>();
        
        if (mergedPermissions != null) {
            for (RolePermission permission : mergedPermissions) {
                if (permission.getResourceCode() != null) {
                    resourceCodes.add(permission.getResourceCode());
                }
            }
        }
        
        return resourceCodes;
    }
    
    /**
     * Check if a specific permission is granted on a specific resource
     * 
     * @param mergedPermissions merged functional permissions
     * @param permissionCode the permission code to check
     * @param resourceCode the resource code to check
     * @return true if the permission is granted
     */
    public boolean hasPermissionOnResource(Set<RolePermission> mergedPermissions, 
                                         String permissionCode, String resourceCode) {
        if (mergedPermissions == null || permissionCode == null || resourceCode == null) {
            return false;
        }
        
        return mergedPermissions.stream()
            .anyMatch(permission -> 
                permissionCode.equals(permission.getPermissionCode()) && 
                resourceCode.equals(permission.getResourceCode()));
    }
    
    /**
     * Check if a specific permission is granted (on any resource)
     * 
     * @param mergedPermissions merged functional permissions
     * @param permissionCode the permission code to check
     * @return true if the permission is granted
     */
    public boolean hasPermission(Set<RolePermission> mergedPermissions, String permissionCode) {
        if (mergedPermissions == null || permissionCode == null) {
            return false;
        }
        
        return mergedPermissions.stream()
            .anyMatch(permission -> permissionCode.equals(permission.getPermissionCode()));
    }
}
