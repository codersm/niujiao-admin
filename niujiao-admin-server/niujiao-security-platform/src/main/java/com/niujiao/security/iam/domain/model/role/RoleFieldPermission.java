package com.niujiao.security.iam.domain.model.role;

import com.niujiao.common.ddd.annotation.DomainEntity;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.Set;
import java.util.HashSet;

/**
 * RoleFieldPermission Entity
 * Represents the field permission authorization record for a role on a specific resource.
 * This entity is part of the Role aggregate.
 * Controls column/field-level data access by filtering sensitive fields.
 */
@DomainEntity
@Entity
@Table(name = "role_field_permission")
public class RoleFieldPermission {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "role_id", nullable = false)
    private Long roleId;
    
    @Column(name = "permission_code", length = 100)
    private String permissionCode;
    
    @Column(name = "resource_code", length = 100, nullable = false)
    private String resourceCode;
    
    @ElementCollection(fetch = FetchType.LAZY)
    @CollectionTable(name = "role_field_permission_allowed_fields", 
                    joinColumns = @JoinColumn(name = "role_field_permission_id"))
    @Column(name = "field_name")
    private Set<String> allowedFields;
    
    @Column(name = "create_time")
    private LocalDateTime createTime;
    
    @Column(name = "update_time")
    private LocalDateTime updateTime;
    
    // Constructors
    public RoleFieldPermission() {
        this.allowedFields = new HashSet<>();
    }
    
    public RoleFieldPermission(Long roleId, String permissionCode, String resourceCode, Set<String> allowedFields) {
        this.roleId = roleId;
        this.permissionCode = permissionCode;
        this.resourceCode = resourceCode;
        this.allowedFields = allowedFields != null ? new HashSet<>(allowedFields) : new HashSet<>();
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
    
    public Set<String> getAllowedFields() {
        return new HashSet<>(allowedFields);
    }
    
    public void setAllowedFields(Set<String> allowedFields) {
        this.allowedFields = allowedFields != null ? new HashSet<>(allowedFields) : new HashSet<>();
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
        return roleId != null && resourceCode != null && !resourceCode.trim().isEmpty() 
            && allowedFields != null && !allowedFields.isEmpty();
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
    
    public boolean hasPermissionCode() {
        return permissionCode != null && !permissionCode.trim().isEmpty();
    }
    
    public void addAllowedField(String fieldName) {
        if (fieldName != null && !fieldName.trim().isEmpty()) {
            this.allowedFields.add(fieldName.trim());
        }
    }
    
    public void removeAllowedField(String fieldName) {
        if (fieldName != null) {
            this.allowedFields.remove(fieldName);
        }
    }
    
    public boolean isFieldAllowed(String fieldName) {
        return allowedFields.contains(fieldName);
    }
    
    public boolean hasAllowedFields() {
        return allowedFields != null && !allowedFields.isEmpty();
    }
    
    public int getAllowedFieldCount() {
        return allowedFields != null ? allowedFields.size() : 0;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        RoleFieldPermission that = (RoleFieldPermission) o;
        return Objects.equals(id, that.id);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
    
    @Override
    public String toString() {
        return "RoleFieldPermission{" +
                "id=" + id +
                ", roleId=" + roleId +
                ", permissionCode='" + permissionCode + '\'' +
                ", resourceCode='" + resourceCode + '\'' +
                ", allowedFields=" + allowedFields +
                '}';
    }
    
    @PreUpdate
    public void preUpdate() {
        this.updateTime = LocalDateTime.now();
    }
    
    @PrePersist
    public void prePersist() {
        this.createTime = LocalDateTime.now();
        this.updateTime = LocalDateTime.now();
    }
}