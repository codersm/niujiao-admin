package com.niujiao.security.authorization.domain.exception;

/**
 * 权限撤销不被允许异常
 */
public class PermissionRevokeNotAllowedException extends RuntimeException {
    
    public PermissionRevokeNotAllowedException(String message) {
        super(message);
    }
    
    public PermissionRevokeNotAllowedException(String message, Throwable cause) {
        super(message, cause);
    }
}