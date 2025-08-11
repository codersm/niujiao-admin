package com.niujiao.security.authorization.web.dto;

import java.util.List;
import java.util.Map;

/**
 * 用户权限响应
 */
public class UserPermissionResponse {
    private Long userId;
    private List<String> permissionCodes;
    private Map<String, List<String>> resourcePermissions;
    private Map<String, List<String>> dataPermissions;
    private Map<String, List<String>> fieldPermissions;
    
    public UserPermissionResponse() {
        this.permissionCodes = List.of();
        this.resourcePermissions = Map.of();
        this.dataPermissions = Map.of();
        this.fieldPermissions = Map.of();
    }
    
    // Getters and Setters
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    
    public List<String> getPermissionCodes() { return permissionCodes; }
    public void setPermissionCodes(List<String> permissionCodes) { this.permissionCodes = permissionCodes; }
    
    public Map<String, List<String>> getResourcePermissions() { return resourcePermissions; }
    public void setResourcePermissions(Map<String, List<String>> resourcePermissions) { this.resourcePermissions = resourcePermissions; }
    
    public Map<String, List<String>> getDataPermissions() { return dataPermissions; }
    public void setDataPermissions(Map<String, List<String>> dataPermissions) { this.dataPermissions = dataPermissions; }
    
    public Map<String, List<String>> getFieldPermissions() { return fieldPermissions; }
    public void setFieldPermissions(Map<String, List<String>> fieldPermissions) { this.fieldPermissions = fieldPermissions; }
}