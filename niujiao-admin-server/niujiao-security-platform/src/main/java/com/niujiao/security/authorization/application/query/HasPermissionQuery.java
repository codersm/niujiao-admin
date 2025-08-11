package com.niujiao.security.authorization.application.query;

/**
 * 检查权限查询
 */
public class HasPermissionQuery {
    private final Long userId;
    private final String permissionCode;
    private final String resourceCode;
    
    public HasPermissionQuery(Long userId, String permissionCode, String resourceCode) {
        this.userId = userId;
        this.permissionCode = permissionCode;
        this.resourceCode = resourceCode;
    }
    
    // Getters
    public Long getUserId() { return userId; }
    public String getPermissionCode() { return permissionCode; }
    public String getResourceCode() { return resourceCode; }
}