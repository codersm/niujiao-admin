package com.niujiao.security.iam.application.query;

/**
 * 根据ID查询用户
 */
public class GetUserByIdQuery {
    private final Long userId;
    
    public GetUserByIdQuery(Long userId) {
        this.userId = userId;
    }
    
    public Long getUserId() {
        return userId;
    }
}