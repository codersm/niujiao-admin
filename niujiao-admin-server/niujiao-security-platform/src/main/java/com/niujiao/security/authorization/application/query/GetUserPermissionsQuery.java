package com.niujiao.security.authorization.application.query;

/**
 * 获取用户权限查询
 */
public class GetUserPermissionsQuery {
    private final Long userId;
    
    public GetUserPermissionsQuery(Long userId) {
        this.userId = userId;
    }
    
    public Long getUserId() {
        return userId;
    }
}