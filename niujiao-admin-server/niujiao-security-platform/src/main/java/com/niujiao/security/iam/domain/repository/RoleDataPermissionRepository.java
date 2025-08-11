package com.niujiao.security.iam.domain.repository;

import com.niujiao.security.iam.domain.model.role.RoleDataPermission;
import java.util.List;

/**
 * Repository interface for RoleDataPermission aggregate
 */
public interface RoleDataPermissionRepository {
    
    /**
     * Save a role data permission
     */
    RoleDataPermission save(RoleDataPermission roleDataPermission);
    
    /**
     * Find role data permissions by role ID
     */
    List<RoleDataPermission> findByRoleId(Long roleId);
    
    /**
     * Find role data permissions by role ID and permission code
     */
    List<RoleDataPermission> findByRoleIdAndPermissionCode(Long roleId, String permissionCode);
    
    /**
     * Find role data permissions by role IDs and resource code
     */
    List<RoleDataPermission> findByRoleIdsAndResourceCode(List<Long> roleIds, String resourceCode);
    
    /**
     * Delete role data permission by role ID and permission code
     */
    void deleteByRoleIdAndPermissionCode(Long roleId, String permissionCode);
    
    /**
     * Check if role data permission exists
     */
    boolean existsByRoleIdAndPermissionCode(Long roleId, String permissionCode);
}
