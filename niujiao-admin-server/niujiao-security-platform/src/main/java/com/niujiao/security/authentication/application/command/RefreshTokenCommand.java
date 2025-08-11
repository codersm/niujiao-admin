package com.niujiao.security.authentication.application.command;

/**
 * 刷新Token命令
 */
public class RefreshTokenCommand {
    
    /**
     * 刷新令牌
     */
    private String refreshToken;
    
    /**
     * 客户端IP地址
     */
    private String clientIp;
    
    /**
     * 用户代理信息
     */
    private String userAgent;
    
    public RefreshTokenCommand() {}
    
    public RefreshTokenCommand(String refreshToken, String clientIp, String userAgent) {
        this.refreshToken = refreshToken;
        this.clientIp = clientIp;
        this.userAgent = userAgent;
    }
    
    // Getters and Setters
    public String getRefreshToken() {
        return refreshToken;
    }
    
    public void setRefreshToken(String refreshToken) {
        this.refreshToken = refreshToken;
    }
    
    public String getClientIp() {
        return clientIp;
    }
    
    public void setClientIp(String clientIp) {
        this.clientIp = clientIp;
    }
    
    public String getUserAgent() {
        return userAgent;
    }
    
    public void setUserAgent(String userAgent) {
        this.userAgent = userAgent;
    }
}