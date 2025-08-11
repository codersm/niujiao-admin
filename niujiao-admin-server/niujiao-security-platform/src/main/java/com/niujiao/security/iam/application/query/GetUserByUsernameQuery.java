package com.niujiao.security.iam.application.query;

/**
 * 根据用户名查询用户
 */
public class GetUserByUsernameQuery {
    private final String username;
    
    public GetUserByUsernameQuery(String username) {
        this.username = username;
    }
    
    public String getUsername() {
        return username;
    }
}