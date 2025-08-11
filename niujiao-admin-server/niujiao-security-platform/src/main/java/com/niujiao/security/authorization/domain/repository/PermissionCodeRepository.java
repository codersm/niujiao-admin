package com.niujiao.security.authorization.domain.repository;

import com.niujiao.security.authorization.domain.model.permission.PermissionCode;
import java.util.List;
import java.util.Optional;

/**
 * Repository interface for PermissionCode aggregate
 */
public interface PermissionCodeRepository {
    
    /**
     * Save a permission code
     */
    PermissionCode save(PermissionCode permissionCode);
    
    /**
     * Find permission code by code
     */
    Optional<PermissionCode> findByCode(String code);
    
    /**
     * Find all permission codes by module
     */
    List<PermissionCode> findByModuleCode(String moduleCode);
    
    /**
     * Find all permission codes
     */
    List<PermissionCode> findAll();
    
    /**
     * Delete permission code by code
     */
    void deleteByCode(String code);
    
    /**
     * Check if permission code exists
     */
    boolean existsByCode(String code);
    
    /**
     * Find permission codes by parent code
     */
    List<PermissionCode> findByParentCode(String parentCode);
    
    /**
     * Find root permission codes (no parent)
     */
    List<PermissionCode> findRootPermissionCodes();
}
