package com.niujiao.security.authorization.domain.model.datarule;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * DataRule Aggregate Root
 * Represents a data permission rule that can be applied to control row-level data access.
 * This is the core of the data permission system.
 */
public class DataRule {
    
    private Long id;
    private String name;
    private String scopeFieldName;
    private String scopeValue;
    private Boolean enabled;
    private String description;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    
    // Constructors
    public DataRule() {}
    
    public DataRule(String name, String scopeFieldName, String scopeValue, String description) {
        this.name = name;
        this.scopeFieldName = scopeFieldName;
        this.scopeValue = scopeValue;
        this.description = description;
        this.enabled = true;
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getScopeFieldName() {
        return scopeFieldName;
    }
    
    public void setScopeFieldName(String scopeFieldName) {
        this.scopeFieldName = scopeFieldName;
    }
    
    public String getScopeValue() {
        return scopeValue;
    }
    
    public void setScopeValue(String scopeValue) {
        this.scopeValue = scopeValue;
    }
    
    public Boolean getEnabled() {
        return enabled;
    }
    
    public void setEnabled(Boolean enabled) {
        this.enabled = enabled;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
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
        return scopeFieldName != null && !scopeFieldName.trim().isEmpty() 
            && scopeValue != null && !scopeValue.trim().isEmpty();
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        DataRule dataRule = (DataRule) o;
        return Objects.equals(id, dataRule.id);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
    
    @Override
    public String toString() {
        return "DataRule{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", scopeFieldName='" + scopeFieldName + '\'' +
                ", scopeValue='" + scopeValue + '\'' +
                ", enabled=" + enabled +
                ", description='" + description + '\'' +
                '}';
    }
}