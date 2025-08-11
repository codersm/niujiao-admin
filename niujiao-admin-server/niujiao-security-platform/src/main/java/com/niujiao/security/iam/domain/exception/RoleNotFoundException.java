package com.niujiao.security.iam.domain.exception;

/**
 * 角色未找到异常
 */
public class RoleNotFoundException extends RuntimeException {
    
    public RoleNotFoundException(Long roleId) {
        super("角色未找到: " + roleId);
    }
    
    public RoleNotFoundException(String roleCode) {
        super("角色未找到: " + roleCode);
    }
    
    public RoleNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }
}