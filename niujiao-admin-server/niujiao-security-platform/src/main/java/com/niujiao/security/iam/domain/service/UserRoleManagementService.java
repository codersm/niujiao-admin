package com.niujiao.security.iam.domain.service;

import com.niujiao.security.iam.domain.model.user.User;
import com.niujiao.security.iam.domain.model.user.UserRole;
import com.niujiao.security.iam.domain.model.role.Role;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * UserRoleManagementService Domain Service
 * Manages user-role assignments with time-based dynamic authorization support.
 * This service handles temporary authorization and other business scenarios.
 */
@Service
public class UserRoleManagementService {
    
    /**
     * Assign a role to a user with optional time constraints
     */
    public UserRole assignRoleToUser(User user, Role role, LocalDateTime startTime, LocalDateTime endTime) {
        UserRole userRole = new UserRole();
        userRole.setUser(user); // Use setUser() instead of setUserId()
        userRole.setRoleId(role.getId());
        userRole.setStartTime(startTime);
        userRole.setEndTime(endTime);
        userRole.setCreateTime(LocalDateTime.now());
        
        return userRole;
    }
    
    /**
     * Remove a role from a user
     */
    public void removeRoleFromUser(User user, Role role) {
        // This would typically involve removing the user role mapping
        // Implementation depends on the specific repository interface
    }
    
    /**
     * Get all active roles for a user at a specific time
     */
    public Set<Role> getActiveRolesForUser(User user, Set<UserRole> userRoles, 
                                         Set<Role> allRoles, LocalDateTime atTime) {
        Set<Long> activeRoleIds = userRoles.stream()
            .filter(ur -> ur.getUserId().equals(user.getId()))
            .filter(ur -> isRoleActive(ur, atTime))
            .map(UserRole::getRoleId)
            .collect(Collectors.toSet());
        
        return allRoles.stream()
            .filter(role -> activeRoleIds.contains(role.getId()))
            .filter(Role::isEnabled)
            .collect(Collectors.toSet());
    }
    
    /**
     * Check if a user role is active at a specific time
     */
    public boolean isRoleActive(UserRole userRole, LocalDateTime atTime) {
        if (atTime == null) {
            atTime = LocalDateTime.now();
        }
        
        // Check start time
        if (userRole.getStartTime() != null && atTime.isBefore(userRole.getStartTime())) {
            return false;
        }
        
        // Check end time
        if (userRole.getEndTime() != null && atTime.isAfter(userRole.getEndTime())) {
            return false;
        }
        
        return true;
    }
    
    /**
     * Get all users for a specific role at a specific time
     */
    public Set<User> getUsersForRole(Role role, Set<UserRole> userRoles, 
                                   Set<User> allUsers, LocalDateTime atTime) {
        Set<Long> activeUserIds = userRoles.stream()
            .filter(ur -> ur.getRoleId().equals(role.getId()))
            .filter(ur -> isRoleActive(ur, atTime))
            .map(UserRole::getUserId)
            .collect(Collectors.toSet());
        
        return allUsers.stream()
            .filter(user -> activeUserIds.contains(user.getId()))
            .collect(Collectors.toSet());
    }
    
    /**
     * Check if a user has a specific role at a specific time
     */
    public boolean hasRole(User user, Role role, Set<UserRole> userRoles, LocalDateTime atTime) {
        return userRoles.stream()
            .anyMatch(ur -> ur.getUserId().equals(user.getId()) 
                && ur.getRoleId().equals(role.getId())
                && isRoleActive(ur, atTime));
    }
    
    /**
     * Get all user roles that will expire within a specified time range
     */
    public Set<UserRole> getExpiringUserRoles(Set<UserRole> userRoles, 
                                            LocalDateTime fromTime, LocalDateTime toTime) {
        return userRoles.stream()
            .filter(ur -> ur.getEndTime() != null)
            .filter(ur -> ur.getEndTime().isAfter(fromTime) && ur.getEndTime().isBefore(toTime))
            .collect(Collectors.toSet());
    }
    
    /**
     * Validate user role assignment
     */
    public boolean isValidUserRoleAssignment(UserRole userRole) {
        return userRole != null 
            && userRole.getUserId() != null
            && userRole.getRoleId() != null
            && (userRole.getEndTime() == null || 
                userRole.getStartTime() == null || 
                userRole.getEndTime().isAfter(userRole.getStartTime()));
    }
}
