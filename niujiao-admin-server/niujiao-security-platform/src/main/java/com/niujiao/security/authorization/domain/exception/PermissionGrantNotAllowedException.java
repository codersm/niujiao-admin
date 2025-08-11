package com.niujiao.security.authorization.domain.exception;

/**
 * 权限授予不被允许异常
 */
public class PermissionGrantNotAllowedException extends RuntimeException {
    
    public PermissionGrantNotAllowedException(String message) {
        super(message);
    }
    
    public PermissionGrantNotAllowedException(String message, Throwable cause) {
        super(message, cause);
    }
}