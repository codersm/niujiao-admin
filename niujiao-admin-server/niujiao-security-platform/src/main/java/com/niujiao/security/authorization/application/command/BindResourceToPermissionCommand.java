package com.niujiao.security.authorization.application.command;

/**
 * 绑定资源到权限码命令
 */
public class BindResourceToPermissionCommand {
    private final String resourceCode;
    private final String permissionCode;
    
    public BindResourceToPermissionCommand(String resourceCode, String permissionCode) {
        this.resourceCode = resourceCode;
        this.permissionCode = permissionCode;
    }
    
    public String getResourceCode() {
        return resourceCode;
    }
    
    public String getPermissionCode() {
        return permissionCode;
    }
}