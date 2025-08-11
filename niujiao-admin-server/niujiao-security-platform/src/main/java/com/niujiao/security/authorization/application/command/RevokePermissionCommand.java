package com.niujiao.security.authorization.application.command;

/**
 * 撤销权限命令
 */
public class RevokePermissionCommand {
    private final Long roleId;
    private final String permissionCode;
    private final String resourceCode;
    
    public RevokePermissionCommand(Long roleId, String permissionCode, String resourceCode) {
        this.roleId = roleId;
        this.permissionCode = permissionCode;
        this.resourceCode = resourceCode;
    }
    
    // Getters
    public Long getRoleId() { return roleId; }
    public String getPermissionCode() { return permissionCode; }
    public String getResourceCode() { return resourceCode; }
}