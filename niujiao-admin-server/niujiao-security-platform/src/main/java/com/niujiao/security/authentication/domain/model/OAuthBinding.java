package com.niujiao.security.authentication.domain.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.Objects;

import com.niujiao.common.ddd.annotation.DomainEntity;

/**
 * OAuth绑定实体
 * 存储用户与第三方OAuth提供商的绑定关系
 * 用于OAuth登录时的身份验证
 */
@Entity
@Table(name = "oauth_binding", 
       uniqueConstraints = {
           @UniqueConstraint(columnNames = {"provider", "provider_user_id"}),
           @UniqueConstraint(columnNames = {"user_id", "provider"})
       })
@DomainEntity
public class OAuthBinding {
    
    /**
     * 绑定记录唯一标识
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    
    /**
     * 系统用户ID
     * 关联到IAM BC中的用户
     */
    @Column(name = "user_id", nullable = false)
    private Long userId;
    
    /**
     * OAuth提供商
     * 如：wechat, alipay, github, google等
     */
    @Column(name = "provider", length = 20, nullable = false)
    private String provider;
    
    /**
     * 提供商用户ID
     * 第三方平台的用户唯一标识
     */
    @Column(name = "provider_user_id", length = 100, nullable = false)
    private String providerUserId;
    
    /**
     * 提供商用户名
     * 第三方平台的用户名或昵称
     */
    @Column(name = "provider_username", length = 100)
    private String providerUsername;
    
    /**
     * 提供商用户邮箱
     */
    @Column(name = "provider_email", length = 100)
    private String providerEmail;
    
    /**
     * 提供商用户头像
     */
    @Column(name = "provider_avatar", length = 500)
    private String providerAvatar;
    
    /**
     * 绑定状态
     * true: 绑定有效
     * false: 绑定已解除
     */
    @Column(name = "active")
    private Boolean active = true;
    
    /**
     * 最后登录时间
     */
    @Column(name = "last_login_time")
    private LocalDateTime lastLoginTime;
    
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
    public OAuthBinding() {
        this.createTime = LocalDateTime.now();
        this.active = true;
    }
    
    /**
     * 创建OAuth绑定
     * @param userId 系统用户ID
     * @param provider OAuth提供商
     * @param providerUserId 提供商用户ID
     * @param providerUsername 提供商用户名
     * @param providerEmail 提供商用户邮箱
     * @param providerAvatar 提供商用户头像
     */
    public OAuthBinding(Long userId, String provider, String providerUserId,
                       String providerUsername, String providerEmail, String providerAvatar) {
        this();
        this.userId = userId;
        this.provider = provider;
        this.providerUserId = providerUserId;
        this.providerUsername = providerUsername;
        this.providerEmail = providerEmail;
        this.providerAvatar = providerAvatar;
    }
    
    // Getter和Setter方法
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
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
    
    public Boolean getActive() {
        return active;
    }
    
    public void setActive(Boolean active) {
        this.active = active;
    }
    
    public LocalDateTime getLastLoginTime() {
        return lastLoginTime;
    }
    
    public void setLastLoginTime(LocalDateTime lastLoginTime) {
        this.lastLoginTime = lastLoginTime;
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
     * 检查绑定是否有效
     * @return true: 有效, false: 无效
     */
    public boolean isValid() {
        return active;
    }
    
    /**
     * 更新最后登录时间
     */
    public void updateLastLoginTime() {
        this.lastLoginTime = LocalDateTime.now();
        this.updateTime = LocalDateTime.now();
    }
    
    /**
     * 解除绑定
     */
    public void unbind() {
        this.active = false;
        this.updateTime = LocalDateTime.now();
    }
    
    /**
     * 重新绑定
     */
    public void rebind() {
        this.active = true;
        this.updateTime = LocalDateTime.now();
    }
    
    /**
     * 更新提供商用户信息
     * @param providerUsername 提供商用户名
     * @param providerEmail 提供商用户邮箱
     * @param providerAvatar 提供商用户头像
     */
    public void updateProviderInfo(String providerUsername, String providerEmail, String providerAvatar) {
        this.providerUsername = providerUsername;
        this.providerEmail = providerEmail;
        this.providerAvatar = providerAvatar;
        this.updateTime = LocalDateTime.now();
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
        OAuthBinding that = (OAuthBinding) o;
        return Objects.equals(provider, that.provider) &&
               Objects.equals(providerUserId, that.providerUserId);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(provider, providerUserId);
    }
    
    @Override
    public String toString() {
        return "OAuthBinding{" +
                "id=" + id +
                ", userId=" + userId +
                ", provider='" + provider + '\'' +
                ", providerUserId='" + providerUserId + '\'' +
                ", active=" + active +
                ", createTime=" + createTime +
                '}';
    }
}