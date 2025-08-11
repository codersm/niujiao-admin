package com.niujiao.security.authorization.domain.service;

import com.niujiao.security.authorization.domain.model.permission.PermissionCode;
import com.niujiao.security.authorization.domain.model.permission.PermissionCodeResource;
import com.niujiao.security.iam.domain.model.role.RolePermission;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;

/**
 * PermissionExpansionService Domain Service
 * Implements the core logic of "write-time expansion" strategy.
 * When a role is granted a parent permission code, the system must expand it to all visible child permissions
 * and generate the finest-grained authorization records for storage.
 */
@Service
public class PermissionExpansionService {
    
    /**
     * Expand a permission code to all its associated resources
     * This method implements the "write-time expansion" strategy
     * 
     * @param roleId the role ID
     * @param permissionCode the permission code to expand
     * @param permissionCodeResources the permission code resource mappings
     * @return set of expanded role permissions
     */
    public Set<RolePermission> expandPermissionToResources(Long roleId, String permissionCode, 
                                                          Set<PermissionCodeResource> permissionCodeResources) {
        Set<RolePermission> expandedPermissions = new HashSet<>();
        
        if (roleId == null || permissionCode == null || permissionCodeResources == null) {
            return expandedPermissions;
        }
        
        // Expand to all resources associated with this permission code
        for (PermissionCodeResource mapping : permissionCodeResources) {
            if (permissionCode.equals(mapping.getPermissionCode())) {
                RolePermission rolePermission = new RolePermission(
                    roleId, 
                    permissionCode, 
                    mapping.getResourceCode()
                );
                expandedPermissions.add(rolePermission);
            }
        }
        
        return expandedPermissions;
    }
    
    /**
     * Expand a parent permission code to all its visible child permissions
     * This method handles hierarchical permission expansion
     * 
     * @param roleId the role ID
     * @param parentPermissionCode the parent permission code
     * @param allPermissionCodes all available permission codes
     * @param permissionCodeResources all permission code resource mappings
     * @return set of expanded role permissions
     */
    public Set<RolePermission> expandParentPermissionToChildren(Long roleId, String parentPermissionCode,
                                                               Set<PermissionCode> allPermissionCodes,
                                                               Set<PermissionCodeResource> permissionCodeResources) {
        Set<RolePermission> expandedPermissions = new HashSet<>();
        
        if (roleId == null || parentPermissionCode == null || allPermissionCodes == null) {
            return expandedPermissions;
        }
        
        // Find all child permission codes
        Set<String> childPermissionCodes = findChildPermissionCodes(parentPermissionCode, allPermissionCodes);
        
        // Expand each child permission code to its resources
        for (String childPermissionCode : childPermissionCodes) {
            Set<RolePermission> childPermissions = expandPermissionToResources(
                roleId, childPermissionCode, permissionCodeResources);
            expandedPermissions.addAll(childPermissions);
        }
        
        return expandedPermissions;
    }
    
    /**
     * Find all child permission codes for a given parent permission code
     * 
     * @param parentPermissionCode the parent permission code
     * @param allPermissionCodes all available permission codes
     * @return set of child permission codes
     */
    private Set<String> findChildPermissionCodes(String parentPermissionCode, Set<PermissionCode> allPermissionCodes) {
        Set<String> childCodes = new HashSet<>();
        
        for (PermissionCode permissionCode : allPermissionCodes) {
            if (parentPermissionCode.equals(permissionCode.getParentCode())) {
                childCodes.add(permissionCode.getCode());
                // Recursively find grandchildren
                childCodes.addAll(findChildPermissionCodes(permissionCode.getCode(), allPermissionCodes));
            }
        }
        
        return childCodes;
    }
    
    /**
     * Check if a permission code has children
     * 
     * @param permissionCode the permission code to check
     * @param allPermissionCodes all available permission codes
     * @return true if the permission code has children
     */
    public boolean hasChildren(String permissionCode, Set<PermissionCode> allPermissionCodes) {
        if (permissionCode == null || allPermissionCodes == null) {
            return false;
        }
        
        return allPermissionCodes.stream()
            .anyMatch(pc -> permissionCode.equals(pc.getParentCode()));
    }
    
    /**
     * Get all resource codes for a permission code (including children)
     * 
     * @param permissionCode the permission code
     * @param allPermissionCodes all available permission codes
     * @param permissionCodeResources all permission code resource mappings
     * @return set of resource codes
     */
    public Set<String> getAllResourceCodesForPermission(String permissionCode, 
                                                       Set<PermissionCode> allPermissionCodes,
                                                       Set<PermissionCodeResource> permissionCodeResources) {
        Set<String> allResourceCodes = new HashSet<>();
        
        if (permissionCode == null) {
            return allResourceCodes;
        }
        
        // Add direct resources
        for (PermissionCodeResource mapping : permissionCodeResources) {
            if (permissionCode.equals(mapping.getPermissionCode())) {
                allResourceCodes.add(mapping.getResourceCode());
            }
        }
        
        // Add resources from children
        Set<String> childPermissionCodes = findChildPermissionCodes(permissionCode, allPermissionCodes);
        for (String childPermissionCode : childPermissionCodes) {
            for (PermissionCodeResource mapping : permissionCodeResources) {
                if (childPermissionCode.equals(mapping.getPermissionCode())) {
                    allResourceCodes.add(mapping.getResourceCode());
                }
            }
        }
        
        return allResourceCodes;
    }
}
