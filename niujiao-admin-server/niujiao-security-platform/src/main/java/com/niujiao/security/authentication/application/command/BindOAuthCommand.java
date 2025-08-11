package com.niujiao.security.authentication.application.command;

/**
 * 绑定OAuth账户命令
 */
public class BindOAuthCommand {
    
    /**
     * 用户ID
     */
    private Long userId;
    
    /**
     * OAuth提供商
     */
    private String provider;
    
    /**
     * OAuth授权码
     */
    private String authCode;
    
    /**
     * 提供商用户ID
     */
    private String providerUserId;
    
    /**
     * 提供商用户名
     */
    private String providerUsername;
    
    /**
     * 提供商用户邮箱
     */
    private String providerEmail;
    
    /**
     * 提供商用户头像
     */
    private String providerAvatar;
    
    public BindOAuthCommand() {}
    
    public BindOAuthCommand(Long userId, String provider, String authCode,
                           String providerUserId, String providerUsername,
                           String providerEmail, String providerAvatar) {
        this.userId = userId;
        this.provider = provider;
        this.authCode = authCode;
        this.providerUserId = providerUserId;
        this.providerUsername = providerUsername;
        this.providerEmail = providerEmail;
        this.providerAvatar = providerAvatar;
    }
    
    // Getters and Setters
    public Long getUserId() {
        return userId;
    }
    
    public void setUserId(Long userId) {
        this.userId = userId;
    }
    
    public String getProvider() {
        return provider;
    }
    
    public void setProvider(String provider) {
        this.provider = provider;
    }
    
    public String getAuthCode() {
        return authCode;
    }
    
    public void setAuthCode(String authCode) {
        this.authCode = authCode;
    }
    
    public String getProviderUserId() {
        return providerUserId;
    }
    
    public void setProviderUserId(String providerUserId) {
        this.providerUserId = providerUserId;
    }
    
    public String getProviderUsername() {
        return providerUsername;
    }
    
    public void setProviderUsername(String providerUsername) {
        this.providerUsername = providerUsername;
    }
    
    public String getProviderEmail() {
        return providerEmail;
    }
    
    public void setProviderEmail(String providerEmail) {
        this.providerEmail = providerEmail;
    }
    
    public String getProviderAvatar() {
        return providerAvatar;
    }
    
    public void setProviderAvatar(String providerAvatar) {
        this.providerAvatar = providerAvatar;
    }
}