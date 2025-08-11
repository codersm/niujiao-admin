package com.niujiao.security.authorization.domain.exception;

/**
 * 权限码未找到异常
 */
public class PermissionCodeNotFoundException extends RuntimeException {
    
    public PermissionCodeNotFoundException(String permissionCode) {
        super("权限码未找到: " + permissionCode);
    }
    
    public PermissionCodeNotFoundException(String permissionCode, Throwable cause) {
        super("权限码未找到: " + permissionCode, cause);
    }
}