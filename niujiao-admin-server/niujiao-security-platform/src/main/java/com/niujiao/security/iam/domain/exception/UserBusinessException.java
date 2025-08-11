package com.niujiao.security.iam.domain.exception;

/**
 * 用户业务异常
 */
public class UserBusinessException extends RuntimeException {
    
    public UserBusinessException(String message) {
        super(message);
    }
    
    public UserBusinessException(String message, Throwable cause) {
        super(message, cause);
    }
    
    public static UserBusinessException userNotFound(Long userId) {
        return new UserBusinessException("用户不存在: " + userId);
    }
    
    public static UserBusinessException emailAlreadyExists(String email) {
        return new UserBusinessException("邮箱已被其他用户使用: " + email);
    }
    
    public static UserBusinessException phoneAlreadyExists(String phone) {
        return new UserBusinessException("手机号已被其他用户使用: " + phone);
    }
    
    public static UserBusinessException invalidEmailFormat(String email) {
        return new UserBusinessException("邮箱格式不正确: " + email);
    }
    
    public static UserBusinessException invalidPhoneFormat(String phone) {
        return new UserBusinessException("手机号格式不正确: " + phone);
    }
    
    // 新增角色相关异常
    public static UserBusinessException roleNotFound(Long roleId) {
        return new UserBusinessException("角色不存在: " + roleId);
    }
    
    public static UserBusinessException roleAlreadyAssigned(Long userId, Long roleId) {
        return new UserBusinessException("用户 " + userId + " 已经拥有角色 " + roleId);
    }
    
    public static UserBusinessException roleNotAssigned(Long userId, Long roleId) {
        return new UserBusinessException("用户 " + userId + " 没有角色 " + roleId);
    }
    
    public static UserBusinessException roleDisabled(Long roleId) {
        return new UserBusinessException("角色已被禁用，无法分配: " + roleId);
    }
    
    public static UserBusinessException invalidTimeRange() {
        return new UserBusinessException("角色授权时间范围无效：开始时间必须早于结束时间");
    }
}