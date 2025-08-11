package com.niujiao.security.iam.domain.repository;

import com.niujiao.security.iam.domain.model.role.RoleFieldPermission;
import java.util.List;

/**
 * Repository interface for RoleFieldPermission aggregate
 */
public interface RoleFieldPermissionRepository {
    
    /**
     * Save a role field permission
     */
    RoleFieldPermission save(RoleFieldPermission roleFieldPermission);
    
    /**
     * Find role field permissions by role ID
     */
    List<RoleFieldPermission> findByRoleId(Long roleId);
    
    /**
     * Find role field permissions by role ID and permission code
     */
    List<RoleFieldPermission> findByRoleIdAndPermissionCode(Long roleId, String permissionCode);
    
    /**
     * Find role field permissions by role IDs and resource code
     */
    List<RoleFieldPermission> findByRoleIdsAndResourceCode(List<Long> roleIds, String resourceCode);
    
    /**
     * Delete role field permission by role ID and permission code
     */
    void deleteByRoleIdAndPermissionCode(Long roleId, String permissionCode);
    
    /**
     * Check if role field permission exists
     */
    boolean existsByRoleIdAndPermissionCode(Long roleId, String permissionCode);
}
