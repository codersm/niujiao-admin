package com.niujiao.security.authentication.application.command;

import com.niujiao.security.authentication.domain.model.LoginType;

/**
 * 用户登录命令
 */
public class LoginCommand {
    
    /**
     * 登录标识符
     * 可以是用户名、邮箱、手机号等
     */
    private String identifier;
    
    /**
     * 登录凭证
     * 可以是密码、验证码、OAuth授权码等
     */
    private String credential;
    
    /**
     * 登录类型
     */
    private LoginType loginType;
    
    /**
     * 登录IP地址
     */
    private String loginIp;
    
    /**
     * 用户代理信息
     */
    private String userAgent;
    
    /**
     * OAuth提供商用户信息（仅OAuth登录时使用）
     */
    private OAuthUserInfo oauthUserInfo;
    
    public LoginCommand() {}
    
    public LoginCommand(String identifier, String credential, LoginType loginType, 
                       String loginIp, String userAgent) {
        this.identifier = identifier;
        this.credential = credential;
        this.loginType = loginType;
        this.loginIp = loginIp;
        this.userAgent = userAgent;
    }
    
    // Getters and Setters
    public String getIdentifier() {
        return identifier;
    }
    
    public void setIdentifier(String identifier) {
        this.identifier = identifier;
    }
    
    public String getCredential() {
        return credential;
    }
    
    public void setCredential(String credential) {
        this.credential = credential;
    }
    
    public LoginType getLoginType() {
        return loginType;
    }
    
    public void setLoginType(LoginType loginType) {
        this.loginType = loginType;
    }
    
    public String getLoginIp() {
        return loginIp;
    }
    
    public void setLoginIp(String loginIp) {
        this.loginIp = loginIp;
    }
    
    public String getUserAgent() {
        return userAgent;
    }
    
    public void setUserAgent(String userAgent) {
        this.userAgent = userAgent;
    }
    
    public OAuthUserInfo getOauthUserInfo() {
        return oauthUserInfo;
    }
    
    public void setOauthUserInfo(OAuthUserInfo oauthUserInfo) {
        this.oauthUserInfo = oauthUserInfo;
    }
    
    /**
     * OAuth用户信息内部类
     */
    public static class OAuthUserInfo {
        private String providerUserId;
        private String providerUsername;
        private String providerEmail;
        private String providerAvatar;
        
        public OAuthUserInfo() {}
        
        public OAuthUserInfo(String providerUserId, String providerUsername, 
                           String providerEmail, String providerAvatar) {
            this.providerUserId = providerUserId;
            this.providerUsername = providerUsername;
            this.providerEmail = providerEmail;
            this.providerAvatar = providerAvatar;
        }
        
        // Getters and Setters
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
}