package com.niujiao.security.authentication.application.query;

/**
 * 根据ID查询会话查询对象
 */
public class GetSessionByIdQuery {
    private final String sessionId;
    
    public GetSessionByIdQuery(String sessionId) {
        this.sessionId = sessionId;
    }
    
    public String getSessionId() {
        return sessionId;
    }
}