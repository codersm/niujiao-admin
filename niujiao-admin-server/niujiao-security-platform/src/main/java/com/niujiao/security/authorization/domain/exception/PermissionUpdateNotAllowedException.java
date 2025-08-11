package com.niujiao.security.authorization.domain.exception;

/**
 * 权限更新不被允许异常
 */
public class PermissionUpdateNotAllowedException extends RuntimeException {
    
    public PermissionUpdateNotAllowedException(String message) {
        super(message);
    }
    
    public PermissionUpdateNotAllowedException(String message, Throwable cause) {
        super(message, cause);
    }
}