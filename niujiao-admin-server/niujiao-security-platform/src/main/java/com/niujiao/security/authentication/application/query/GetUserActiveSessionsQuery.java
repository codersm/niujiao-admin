package com.niujiao.security.authentication.application.query;

/**
 * 查询用户活跃会话查询对象
 */
public class GetUserActiveSessionsQuery {
    private final Long userId;
    
    public GetUserActiveSessionsQuery(Long userId) {
        this.userId = userId;
    }
    
    public Long getUserId() {
        return userId;
    }
}