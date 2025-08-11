package com.niujiao.security.authorization.domain.model.permission;

import com.niujiao.common.ddd.annotation.DomainEntity;
import jakarta.persistence.*;
import java.util.Objects;

/**
 * PermissionCodeResource Entity
 * Represents the static binding relationship between PermissionCode and Resource.
 * This entity is part of the PermissionCode aggregate.
 * This binding is defined during development and serves as the data source for "write-time expansion".
 */
@DomainEntity
@Entity
@Table(name = "permission_code_resource")
public class PermissionCodeResource {
    
    @EmbeddedId
    private PermissionCodeResourceId id;
    
    @Column(name = "permission_code", length = 100, insertable = false, updatable = false)
    private String permissionCode;
    
    @Column(name = "resource_code", length = 100, insertable = false, updatable = false)
    private String resourceCode;
    
    // Constructors
    public PermissionCodeResource() {}
    
    public PermissionCodeResource(String permissionCode, String resourceCode) {
        this.permissionCode = permissionCode;
        this.resourceCode = resourceCode;
    }
    
    // Getters and Setters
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
    
    // Business methods
    public boolean isValid() {
        return permissionCode != null && !permissionCode.trim().isEmpty() 
            && resourceCode != null && !resourceCode.trim().isEmpty();
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        PermissionCodeResource that = (PermissionCodeResource) o;
        return Objects.equals(permissionCode, that.permissionCode) && 
               Objects.equals(resourceCode, that.resourceCode);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(permissionCode, resourceCode);
    }
    
    @Override
    public String toString() {
        return "PermissionCodeResource{" +
                "permissionCode='" + permissionCode + '\'' +
                ", resourceCode='" + resourceCode + '\'' +
                '}';
    }
    
    @Embeddable
    public static class PermissionCodeResourceId {
        
        @Column(name = "permission_code", length = 100)
        private String permissionCode;
        
        @Column(name = "resource_code", length = 100)
        private String resourceCode;
    }
}
