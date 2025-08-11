package com.niujiao.security.iam.domain.repository;

import com.niujiao.security.iam.domain.model.role.RolePermission;
import java.util.List;

/**
 * Repository interface for RolePermission aggregate
 */
public interface RolePermissionRepository {
    
    /**
     * Save a role permission
     */
    RolePermission save(RolePermission rolePermission);
    
    /**
     * Find role permissions by role ID
     */
    List<RolePermission> findByRoleId(Long roleId);
    
    /**
     * Find role permissions by permission code
     */
    List<RolePermission> findByPermissionCode(String permissionCode);
    
    /**
     * Find role permissions by role ID and permission code
     */
    List<RolePermission> findByRoleIdAndPermissionCode(Long roleId, String permissionCode);
    
    /**
     * Find role permissions by role IDs and permission code
     */
    List<RolePermission> findByRoleIdsAndPermissionCode(List<Long> roleIds, String permissionCode);
    
    /**
     * Delete role permission by role ID and permission code
     */
    void deleteByRoleIdAndPermissionCode(Long roleId, String permissionCode);
    
    /**
     * Delete role permission by role ID, permission code and resource code
     */
    void deleteByRoleIdAndPermissionCodeAndResourceCode(Long roleId, String permissionCode, String resourceCode);
    
    /**
     * Check if role permission exists
     */
    boolean existsByRoleIdAndPermissionCode(Long roleId, String permissionCode);
    
    /**
     * Check if role permission exists by permission code
     */
    boolean existsByPermissionCode(String permissionCode);
    
    /**
     * Check if role permission exists by role IDs, permission code and resource code
     */
    boolean existsByRoleIdsAndPermissionCodeAndResourceCode(List<Long> roleIds, String permissionCode, String resourceCode);
}
