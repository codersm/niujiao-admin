package com.niujiao.security.authentication.domain.model;

import com.niujiao.common.ddd.annotation.AggregateRoot;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

/**
 * 认证会话聚合根
 * 代表用户的认证会话，包含认证状态、Token信息等
 * 负责维护认证会话的生命周期和业务规则
 */
@Entity
@Table(name = "auth_session")
@AggregateRoot("认证会话聚合根")
public class AuthSession {
    
    /**
     * 会话唯一标识
     * 主键，系统自动生成
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    
    /**
     * 会话ID
     * 用于标识唯一会话的UUID
     */
    @Column(name = "session_id", length = 36, nullable = false, unique = true)
    private String sessionId;
    
    /**
     * 用户ID
     * 关联的用户标识
     */
    @Column(name = "user_id", nullable = false)
    private Long userId;
    
    /**
     * 登录类型
     * 标识用户使用的登录方式
     */
    @Enumerated(EnumType.STRING)
    @Column(name = "login_type", length = 20, nullable = false)
    private LoginType loginType;
    
    /**
     * 访问令牌
     * JWT格式的访问令牌
     */
    @Column(name = "access_token", length = 1000, nullable = false)
    private String accessToken;
    
    /**
     * 刷新令牌
     * 用于刷新访问令牌的刷新令牌
     */
    @Column(name = "refresh_token", length = 1000, nullable = false)
    private String refreshToken;
    
    /**
     * 访问令牌过期时间
     */
    @Column(name = "access_token_expires_at", nullable = false)
    private LocalDateTime accessTokenExpiresAt;
    
    /**
     * 刷新令牌过期时间
     */
    @Column(name = "refresh_token_expires_at", nullable = false)
    private LocalDateTime refreshTokenExpiresAt;
    
    /**
     * 登录IP地址
     */
    @Column(name = "login_ip", length = 45)
    private String loginIp;
    
    /**
     * 用户代理信息
     */
    @Column(name = "user_agent", length = 500)
    private String userAgent;
    
    /**
     * 会话状态
     * true: 活跃状态
     * false: 已失效
     */
    @Column(name = "active")
    private Boolean active = true;
    
    /**
     * 最后访问时间
     */
    @Column(name = "last_access_time")
    private LocalDateTime lastAccessTime;
    
    /**
     * 创建时间
     */
    @Column(name = "create_time")
    private LocalDateTime createTime;
    
    /**
     * 更新时间
     */
    @Column(name = "update_time")
    private LocalDateTime updateTime;
    
    /**
     * 默认构造函数
     */
    public AuthSession() {
        this.sessionId = UUID.randomUUID().toString();
        this.createTime = LocalDateTime.now();
        this.lastAccessTime = LocalDateTime.now();
        this.active = true;
    }
    
    /**
     * 创建认证会话
     * @param userId 用户ID
     * @param loginType 登录类型
     * @param accessToken 访问令牌
     * @param refreshToken 刷新令牌
     * @param accessTokenExpiresAt 访问令牌过期时间
     * @param refreshTokenExpiresAt 刷新令牌过期时间
     * @param loginIp 登录IP
     * @param userAgent 用户代理
     */
    public AuthSession(Long userId, LoginType loginType, String accessToken, 
                      String refreshToken, LocalDateTime accessTokenExpiresAt,
                      LocalDateTime refreshTokenExpiresAt, String loginIp, String userAgent) {
        this();
        this.userId = userId;
        this.loginType = loginType;
        this.accessToken = accessToken;
        this.refreshToken = refreshToken;
        this.accessTokenExpiresAt = accessTokenExpiresAt;
        this.refreshTokenExpiresAt = refreshTokenExpiresAt;
        this.loginIp = loginIp;
        this.userAgent = userAgent;
    }
    
    // Getter和Setter方法
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getSessionId() {
        return sessionId;
    }
    
    public void setSessionId(String sessionId) {
        this.sessionId = sessionId;
    }
    
    public Long getUserId() {
        return userId;
    }
    
    public void setUserId(Long userId) {
        this.userId = userId;
    }
    
    public LoginType getLoginType() {
        return loginType;
    }
    
    public void setLoginType(LoginType loginType) {
        this.loginType = loginType;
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
    
    public Boolean getActive() {
        return active;
    }
    
    public void setActive(Boolean active) {
        this.active = active;
    }
    
    public LocalDateTime getLastAccessTime() {
        return lastAccessTime;
    }
    
    public void setLastAccessTime(LocalDateTime lastAccessTime) {
        this.lastAccessTime = lastAccessTime;
    }
    
    public LocalDateTime getCreateTime() {
        return createTime;
    }
    
    public void setCreateTime(LocalDateTime createTime) {
        this.createTime = createTime;
    }
    
    public LocalDateTime getUpdateTime() {
        return updateTime;
    }
    
    public void setUpdateTime(LocalDateTime updateTime) {
        this.updateTime = updateTime;
    }
    
    // 业务方法
    
    /**
     * 检查访问令牌是否过期
     * @return true: 已过期, false: 未过期
     */
    public boolean isAccessTokenExpired() {
        return LocalDateTime.now().isAfter(accessTokenExpiresAt);
    }
    
    /**
     * 检查刷新令牌是否过期
     * @return true: 已过期, false: 未过期
     */
    public boolean isRefreshTokenExpired() {
        return LocalDateTime.now().isAfter(refreshTokenExpiresAt);
    }
    
    /**
     * 检查会话是否有效
     * @return true: 有效, false: 无效
     */
    public boolean isValid() {
        return active && !isRefreshTokenExpired();
    }
    
    /**
     * 刷新访问令牌
     * @param newAccessToken 新的访问令牌
     * @param newAccessTokenExpiresAt 新的访问令牌过期时间
     */
    public void refreshAccessToken(String newAccessToken, LocalDateTime newAccessTokenExpiresAt) {
        this.accessToken = newAccessToken;
        this.accessTokenExpiresAt = newAccessTokenExpiresAt;
        this.lastAccessTime = LocalDateTime.now();
        this.updateTime = LocalDateTime.now();
    }
    
    /**
     * 更新最后访问时间
     */
    public void updateLastAccessTime() {
        this.lastAccessTime = LocalDateTime.now();
        this.updateTime = LocalDateTime.now();
    }
    
    /**
     * 使会话失效
     */
    public void invalidate() {
        this.active = false;
        this.updateTime = LocalDateTime.now();
    }
    
    /**
     * 检查是否为OAuth登录
     * @return true: OAuth登录, false: 传统登录
     */
    public boolean isOAuthLogin() {
        return loginType.isOAuthLogin();
    }
    
    @PrePersist
    protected void onCreate() {
        this.createTime = LocalDateTime.now();
        this.updateTime = LocalDateTime.now();
    }
    
    @PreUpdate
    protected void onUpdate() {
        this.updateTime = LocalDateTime.now();
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        AuthSession that = (AuthSession) o;
        return Objects.equals(sessionId, that.sessionId);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(sessionId);
    }
    
    @Override
    public String toString() {
        return "AuthSession{" +
                "id=" + id +
                ", sessionId='" + sessionId + '\'' +
                ", userId=" + userId +
                ", loginType=" + loginType +
                ", active=" + active +
                ", createTime=" + createTime +
                '}';
    }
}