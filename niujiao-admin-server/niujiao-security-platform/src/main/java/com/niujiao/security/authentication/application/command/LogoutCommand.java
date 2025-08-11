package com.niujiao.security.authentication.application.command;

/**
 * 用户登出命令
 */
public class LogoutCommand {
    
    /**
     * 访问令牌
     */
    private String accessToken;
    
    /**
     * 是否登出所有设备
     */
    private boolean logoutAllDevices = false;
    
    /**
     * 用户ID（可选，通过Token解析获得）
     */
    private Long userId;
    
    public LogoutCommand() {}
    
    public LogoutCommand(String accessToken) {
        this.accessToken = accessToken;
    }
    
    public LogoutCommand(String accessToken, boolean logoutAllDevices) {
        this.accessToken = accessToken;
        this.logoutAllDevices = logoutAllDevices;
    }
    
    // Getters and Setters
    public String getAccessToken() {
        return accessToken;
    }
    
    public void setAccessToken(String accessToken) {
        this.accessToken = accessToken;
    }
    
    public boolean isLogoutAllDevices() {
        return logoutAllDevices;
    }
    
    public void setLogoutAllDevices(boolean logoutAllDevices) {
        this.logoutAllDevices = logoutAllDevices;
    }
    
    public Long getUserId() {
        return userId;
    }
    
    public void setUserId(Long userId) {
        this.userId = userId;
    }
}