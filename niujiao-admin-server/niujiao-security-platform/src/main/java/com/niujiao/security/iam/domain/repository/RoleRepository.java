package com.niujiao.security.iam.domain.repository;

import com.niujiao.security.iam.domain.model.role.Role;
import java.util.List;
import java.util.Optional;

/**
 * Repository interface for Role aggregate
 */
public interface RoleRepository {
    
    /**
     * Save a role
     */
    Role save(Role role);
    
    /**
     * Find role by ID
     */
    Optional<Role> findById(Long id);
    
    /**
     * Find role by code
     */
    Optional<Role> findByCode(String code);
    
    /**
     * Find all roles
     */
    List<Role> findAll();
    
    /**
     * Find roles by user ID
     */
    List<Role> findByUserId(Long userId);
    
    /**
     * Delete role by ID
     */
    void deleteById(Long id);
    
    /**
     * Check if role exists
     */
    boolean existsById(Long id);
    
    /**
     * Check if role exists by code
     */
    boolean existsByCode(String code);
}