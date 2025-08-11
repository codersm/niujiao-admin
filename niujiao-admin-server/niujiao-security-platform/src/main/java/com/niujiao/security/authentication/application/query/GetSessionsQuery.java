package com.niujiao.security.authentication.application.query;

import org.springframework.data.domain.Pageable;

/**
 * 查询会话列表查询对象
 */
public class GetSessionsQuery {
    private final Pageable pageable;
    private final Long userId;
    private final String loginType;
    
    public GetSessionsQuery(Pageable pageable, Long userId, String loginType) {
        this.pageable = pageable;
        this.userId = userId;
        this.loginType = loginType;
    }
    
    public Pageable getPageable() {
        return pageable;
    }
    
    public Long getUserId() {
        return userId;
    }
    
    public String getLoginType() {
        return loginType;
    }
}