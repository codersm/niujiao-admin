package com.niujiao.security.authorization.application.query;

/**
 * 获取用户允许字段查询
 */
public class GetUserAllowedFieldsQuery {
    private final Long userId;
    private final String resourceCode;
    
    public GetUserAllowedFieldsQuery(Long userId, String resourceCode) {
        this.userId = userId;
        this.resourceCode = resourceCode;
    }
    
    public Long getUserId() {
        return userId;
    }
    
    public String getResourceCode() {
        return resourceCode;
    }
}