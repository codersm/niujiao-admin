package com.niujiao.security.iam.domain.model.role;

import com.niujiao.common.ddd.annotation.DomainEntity;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.Objects;

/**
 * RolePermission Entity
 * Represents the functional permission authorization record for a role on a specific resource.
 * This entity is part of the Role aggregate.
 * Due to "write-time expansion" strategy, this table stores the finest-grained authorization records.
 */
@DomainEntity
@Entity
@Table(name = "role_permission", indexes = {
    @Index(name = "idx_role_permission_role_id", columnList = "role_id"),
    @Index(name = "idx_role_permission_permission_code", columnList = "permission_code"),
    @Index(name = "idx_role_permission_resource_code", columnList = "resource_code"),
    @Index(name = "idx_role_permission_role_permission", columnList = "role_id, permission_code"),
    @Index(name = "idx_role_permission_role_resource", columnList = "role_id, resource_code")
})
public class RolePermission {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "role_id", nullable = false)
    private Long roleId;
    
    @Column(name = "permission_code", nullable = false, length = 100)
    private String permissionCode;
    
    @Column(name = "resource_code", nullable = false, length = 100)
    private String resourceCode;
    
    @Column(name = "create_time", nullable = false, updatable = false)
    private LocalDateTime createTime;
    
    @Column(name = "update_time")
    private LocalDateTime updateTime;
    
    // Constructors
    public RolePermission() {}
    
    public RolePermission(Long roleId, String permissionCode, String resourceCode) {
        this.roleId = roleId;
        this.permissionCode = permissionCode;
        this.resourceCode = resourceCode;
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public Long getRoleId() {
        return roleId;
    }
    
    public void setRoleId(Long roleId) {
        this.roleId = roleId;
    }
    
    public String getPermissionCode() {
        return permissionCode;
    }
    
    public void setPermissionCode(String permissionCode) {
        this.permissionCode = permissionCode;
    }
    
    public String getResourceCode() {
        return resourceCode;
    }
    
    public void setResourceCode(String resourceCode) {
        this.resourceCode = resourceCode;
    }
    
    public LocalDateTime getCreateTime() {
        return createTime;
    }
    
    public void setCreateTime(LocalDateTime createTime) {
        this.createTime = createTime;
    }
    
    public LocalDateTime getUpdateTime() {
        return updateTime;
    }
    
    public void setUpdateTime(LocalDateTime updateTime) {
        this.updateTime = updateTime;
    }
    
    // Business methods
    public boolean isValid() {
        return roleId != null && permissionCode != null && !permissionCode.trim().isEmpty() 
            && resourceCode != null && !resourceCode.trim().isEmpty();
    }
    
    public boolean isForRole(Long roleId) {
        return Objects.equals(this.roleId, roleId);
    }
    
    public boolean isForPermission(String permissionCode) {
        return Objects.equals(this.permissionCode, permissionCode);
    }
    
    public boolean isForResource(String resourceCode) {
        return Objects.equals(this.resourceCode, resourceCode);
    }
    
    @PrePersist
    protected void onCreate() {
        createTime = LocalDateTime.now();
        updateTime = LocalDateTime.now();
    }
    
    @PreUpdate
    protected void onUpdate() {
        updateTime = LocalDateTime.now();
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        RolePermission that = (RolePermission) o;
        return Objects.equals(id, that.id);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
    
    @Override
    public String toString() {
        return "RolePermission{" +
                "id=" + id +
                ", roleId=" + roleId +
                ", permissionCode='" + permissionCode + '\'' +
                ", resourceCode='" + resourceCode + '\'' +
                '}';
    }
}