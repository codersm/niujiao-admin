package com.niujiao.security.authorization.application.command;

/**
 * 解绑资源与权限码命令
 */
public class UnbindResourceFromPermissionCommand {
    private final String resourceCode;
    private final String permissionCode;
    
    public UnbindResourceFromPermissionCommand(String resourceCode, String permissionCode) {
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