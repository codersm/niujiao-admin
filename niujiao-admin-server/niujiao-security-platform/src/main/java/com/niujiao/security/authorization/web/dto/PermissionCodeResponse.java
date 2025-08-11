package com.niujiao.security.authorization.web.dto;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 权限码响应
 */
public class PermissionCodeResponse {
    private String code;
    private String moduleCode;
    private String name;
    private String parentCode;
    private Boolean isVisible;
    private String description;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private List<PermissionCodeResponse> children;
    
    // Getters and Setters
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    
    public String getModuleCode() { return moduleCode; }
    public void setModuleCode(String moduleCode) { this.moduleCode = moduleCode; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getParentCode() { return parentCode; }
    public void setParentCode(String parentCode) { this.parentCode = parentCode; }
    
    public Boolean getIsVisible() { return isVisible; }
    public void setIsVisible(Boolean isVisible) { this.isVisible = isVisible; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
    
    public List<PermissionCodeResponse> getChildren() { return children; }
    public void setChildren(List<PermissionCodeResponse> children) { this.children = children; }
}