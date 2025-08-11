package com.niujiao.security.authorization.infrastructure.persistence.repository;

import com.niujiao.security.authorization.domain.model.permission.PermissionCode;
import com.niujiao.security.authorization.domain.repository.PermissionCodeRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * JPA Repository implementation for PermissionCode aggregate
 * Directly operates on domain objects
 */
@Repository
public interface PermissionCodeRepositoryImpl extends PermissionCodeRepository, JpaRepository<PermissionCode, Integer> {
    
    /**
     * Find permission code by code string
     */
    Optional<PermissionCode> findByCode(String code);
    
    /**
     * Find permission codes by module code
     */
    List<PermissionCode> findByModuleCode(String moduleCode);
    
    /**
     * Find permission codes by parent code
     */
    List<PermissionCode> findByParentCode(String parentCode);
    
    /**
     * Find root permission codes (no parent)
     */
    @Query("SELECT p FROM PermissionCode p WHERE p.parentCode IS NULL OR p.parentCode = ''")
    List<PermissionCode> findRootPermissionCodes();
    
    /**
     * Check if permission code exists
     */
    boolean existsByCode(String code);
    
    /**
     * Find permission codes by module code and visibility
     */
    List<PermissionCode> findByModuleCodeAndIsVisibleTrue(String moduleCode);
    
    /**
     * Find permission codes by parent code and visibility
     */
    List<PermissionCode> findByParentCodeAndIsVisibleTrue(String parentCode);
    
    /**
     * Delete permission code by code
     */
    void deleteByCode(String code);
}