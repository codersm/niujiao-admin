package com.niujiao.security.authorization.application.query;

/**
 * 获取用户数据权限规则查询
 */
public class GetUserDataPermissionRulesQuery {
    private final Long userId;
    private final String resourceCode;
    
    public GetUserDataPermissionRulesQuery(Long userId, String resourceCode) {
        this.userId = userId;
        this.resourceCode = resourceCode;
    }
    
    // Getters
    public Long getUserId() { return userId; }
    public String getResourceCode() { return resourceCode; }
}