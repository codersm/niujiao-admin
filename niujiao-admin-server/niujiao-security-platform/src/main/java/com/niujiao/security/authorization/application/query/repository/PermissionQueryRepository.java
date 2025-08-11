package com.niujiao.security.authorization.application.query.repository;

import java.util.List;

/**
 * 权限查询仓储接口
 * 专门用于查询场景，返回DTO对象
 */
public interface PermissionQueryRepository {
    
    /**
     * 检查用户是否有权限
     */
    Boolean hasPermission(Long userId, String permissionCode, String resourceCode);
    
    /**
     * 获取用户数据权限规则
     */
    List<String> getUserDataPermissionRules(Long userId, String resourceCode);
    
    /**
     * 获取用户允许的字段
     */
    List<String> getUserAllowedFields(Long userId, String resourceCode);
}