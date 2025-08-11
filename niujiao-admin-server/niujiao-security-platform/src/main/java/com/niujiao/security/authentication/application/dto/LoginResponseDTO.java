package com.niujiao.security.authentication.application.dto;

import com.niujiao.security.authentication.domain.model.LoginType;
import java.time.LocalDateTime;

/**
 * 登录响应数据传输对象
 */
public class LoginResponseDTO {
    
    /**
     * 用户ID
     */
    private Long userId;
    
    /**
     * 会话ID
     */
    private String sessionId;
    
    /**
     * 访问令牌
     */
    private String accessToken;
    
    /**
     * 刷新令牌
     */
    private String refreshToken;
    
    /**
     * 访问令牌过期时间
     */
    private LocalDateTime accessTokenExpiresAt;
    
    /**
     * 刷新令牌过期时间
     */
    private LocalDateTime refreshTokenExpiresAt;
    
    /**
     * 登录类型
     */
    private LoginType loginType;
    
    /**
     * 用户基本信息
     */
    private UserBasicInfo userInfo;
    
    public LoginResponseDTO() {}
    
    public LoginResponseDTO(Long userId, String sessionId, String accessToken, 
                           String refreshToken, LocalDateTime accessTokenExpiresAt,
                           LocalDateTime refreshTokenExpiresAt, LoginType loginType) {
        this.userId = userId;
        this.sessionId = sessionId;
        this.accessToken = accessToken;
        this.refreshToken = refreshToken;
        this.accessTokenExpiresAt = accessTokenExpiresAt;
        this.refreshTokenExpiresAt = refreshTokenExpiresAt;
        this.loginType = loginType;
    }
    
    // Getters and Setters
    public Long getUserId() {
        return userId;
    }
    
    public void setUserId(Long userId) {
        this.userId = userId;
    }
    
    public String getSessionId() {
        return sessionId;
    }
    
    public void setSessionId(String sessionId) {
        this.sessionId = sessionId;
    }
    
    public String getAccessToken() {
        return accessToken;
    }
    
    public void setAccessToken(String accessToken) {
        this.accessToken = accessToken;
    }
    
    public String getRefreshToken() {
        return refreshToken;
    }
    
    public void setRefreshToken(String refreshToken) {
        this.refreshToken = refreshToken;
    }
    
    public LocalDateTime getAccessTokenExpiresAt() {
        return accessTokenExpiresAt;
    }
    
    public void setAccessTokenExpiresAt(LocalDateTime accessTokenExpiresAt) {
        this.accessTokenExpiresAt = accessTokenExpiresAt;
    }
    
    public LocalDateTime getRefreshTokenExpiresAt() {
        return refreshTokenExpiresAt;
    }
    
    public void setRefreshTokenExpiresAt(LocalDateTime refreshTokenExpiresAt) {
        this.refreshTokenExpiresAt = refreshTokenExpiresAt;
    }
    
    public LoginType getLoginType() {
        return loginType;
    }
    
    public void setLoginType(LoginType loginType) {
        this.loginType = loginType;
    }
    
    public UserBasicInfo getUserInfo() {
        return userInfo;
    }
    
    public void setUserInfo(UserBasicInfo userInfo) {
        this.userInfo = userInfo;
    }
    
    /**
     * 用户基本信息内部类
     */
    public static class UserBasicInfo {
        private String username;
        private String email;
        private String realName;
        private String avatar;
        
        public UserBasicInfo() {}
        
        public UserBasicInfo(String username, String email, String realName, String avatar) {
            this.username = username;
            this.email = email;
            this.realName = realName;
            this.avatar = avatar;
        }
        
        // Getters and Setters
        public String getUsername() {
            return username;
        }
        
        public void setUsername(String username) {
            this.username = username;
        }
        
        public String getEmail() {
            return email;
        }
        
        public void setEmail(String email) {
            this.email = email;
        }
        
        public String getRealName() {
            return realName;
        }
        
        public void setRealName(String realName) {
            this.realName = realName;
        }
        
        public String getAvatar() {
            return avatar;
        }
        
        public void setAvatar(String avatar) {
            this.avatar = avatar;
        }
    }
}