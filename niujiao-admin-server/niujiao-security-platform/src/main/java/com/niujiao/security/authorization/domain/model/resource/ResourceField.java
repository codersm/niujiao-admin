package com.niujiao.security.authorization.domain.model.resource;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * ResourceField Entity
 * Represents a configurable field that can be controlled by field permissions.
 * This entity is part of the Resource aggregate.
 * Used to register fields that can be filtered for column-level access control.
 */
public class ResourceField {
    
    private Long id;
    private String resourceCode;
    private String fieldName;
    private String fieldDesc;
    private Boolean enabled;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    
    // Constructors
    public ResourceField() {}
    
    public ResourceField(String resourceCode, String fieldName, String fieldDesc) {
        this.resourceCode = resourceCode;
        this.fieldName = fieldName;
        this.fieldDesc = fieldDesc;
        this.enabled = true;
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getResourceCode() {
        return resourceCode;
    }
    
    public void setResourceCode(String resourceCode) {
        this.resourceCode = resourceCode;
    }
    
    public String getFieldName() {
        return fieldName;
    }
    
    public void setFieldName(String fieldName) {
        this.fieldName = fieldName;
    }
    
    public String getFieldDesc() {
        return fieldDesc;
    }
    
    public void setFieldDesc(String fieldDesc) {
        this.fieldDesc = fieldDesc;
    }
    
    public Boolean getEnabled() {
        return enabled;
    }
    
    public void setEnabled(Boolean enabled) {
        this.enabled = enabled;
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
    public boolean isEnabled() {
        return Boolean.TRUE.equals(enabled);
    }
    
    public void enable() {
        this.enabled = true;
    }
    
    public void disable() {
        this.enabled = false;
    }
    
    public boolean isValid() {
        return resourceCode != null && !resourceCode.trim().isEmpty() 
            && fieldName != null && !fieldName.trim().isEmpty();
    }
    
    public boolean isForResource(String resourceCode) {
        return Objects.equals(this.resourceCode, resourceCode);
    }
    
    public boolean isForField(String fieldName) {
        return Objects.equals(this.fieldName, fieldName);
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ResourceField that = (ResourceField) o;
        return Objects.equals(id, that.id);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
    
    @Override
    public String toString() {
        return "ResourceField{" +
                "id=" + id +
                ", resourceCode='" + resourceCode + '\'' +
                ", fieldName='" + fieldName + '\'' +
                ", fieldDesc='" + fieldDesc + '\'' +
                ", enabled=" + enabled +
                '}';
    }
}
