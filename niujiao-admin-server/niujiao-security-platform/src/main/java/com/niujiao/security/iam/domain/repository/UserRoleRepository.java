package com.niujiao.security.iam.domain.repository;

import com.niujiao.security.iam.domain.model.user.UserRole;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Repository interface for UserRole aggregate
 */
public interface UserRoleRepository {
    
    /**
     * Save a user role
     */
    UserRole save(UserRole userRole);
    
    /**
     * Find user roles by user ID
     */
    List<UserRole> findByUserId(Long userId);
    
    /**
     * Find user roles by role ID
     */
    List<UserRole> findByRoleId(Long roleId);
    
    /**
     * Find user role by user ID and role ID
     */
    UserRole findByUserIdAndRoleId(Long userId, Long roleId);
    
    /**
     * Find active user roles by user ID (considering time constraints)
     */
    List<UserRole> findActiveByUserId(Long userId, LocalDateTime currentTime);
    
    /**
     * Find role IDs by user ID
     */
    List<Long> findRoleIdsByUserId(Long userId);
    
    /**
     * Find active role IDs by user ID (considering time constraints)
     */
    List<Long> findActiveRoleIdsByUserId(Long userId, LocalDateTime currentTime);
    
    /**
     * Delete user role by user ID and role ID
     */
    void deleteByUserIdAndRoleId(Long userId, Long roleId);
    
    /**
     * Check if user role exists
     */
    boolean existsByUserIdAndRoleId(Long userId, Long roleId);
}
