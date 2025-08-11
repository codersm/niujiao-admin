package com.niujiao.security.iam.application.query;

/**
 * 查询用户角色
 */
public class GetUserRolesQuery {
    private final Long userId;
    
    public GetUserRolesQuery(Long userId) {
        this.userId = userId;
    }
    
    public Long getUserId() {
        return userId;
    }
}