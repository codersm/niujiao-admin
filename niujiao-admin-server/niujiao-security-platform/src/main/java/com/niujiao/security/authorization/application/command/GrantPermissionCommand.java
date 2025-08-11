package com.niujiao.security.authorization.application.command;

/**
 * 授予权限命令
 */
public class GrantPermissionCommand {
    private final Long roleId;
    private final String permissionCode;
    private final String resourceCode;
    
    public GrantPermissionCommand(Long roleId, String permissionCode, String resourceCode) {
        this.roleId = roleId;
        this.permissionCode = permissionCode;
        this.resourceCode = resourceCode;
    }
    
    // Getters
    public Long getRoleId() { return roleId; }
    public String getPermissionCode() { return permissionCode; }
    public String getResourceCode() { return resourceCode; }
}