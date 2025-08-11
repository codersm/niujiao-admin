package com.niujiao.security.authentication.domain.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.Objects;

import com.niujiao.common.ddd.annotation.AggregateRoot;

@Entity
@Table(name = "auth_account_status")
@AggregateRoot("账户状态聚合根")
public class AccountStatus {

    @Id
    @Column(name = "user_id")
    private Long userId;

    @Column(name = "account_non_locked")
    private Boolean accountNonLocked = true;

    @Column(name = "credentials_expired_at")
    private LocalDateTime credentialsExpiredAt;

    @Column(name = "account_expired_at")
    private LocalDateTime accountExpiredAt;

    @Column(name = "failed_attempts")
    private Integer failedAttempts = 0;

    @Column(name = "lock_until")
    private LocalDateTime lockUntil;

    @Column(name = "last_login_time")
    private LocalDateTime lastLoginTime;

    @Column(name = "create_time")
    private LocalDateTime createTime;

    @Column(name = "update_time")
    private LocalDateTime updateTime;

    public AccountStatus() {
    }

    public AccountStatus(Long userId) {
        this.userId = Objects.requireNonNull(userId, "userId不能为空");
    }

    public Long getUserId() {
        return userId;
    }

    public Boolean getAccountNonLocked() {
        return accountNonLocked != null && accountNonLocked;
    }

    public void setAccountNonLocked(Boolean accountNonLocked) {
        this.accountNonLocked = accountNonLocked;
    }

    public LocalDateTime getCredentialsExpiredAt() {
        return credentialsExpiredAt;
    }

    public void setCredentialsExpiredAt(LocalDateTime credentialsExpiredAt) {
        this.credentialsExpiredAt = credentialsExpiredAt;
    }

    public LocalDateTime getAccountExpiredAt() {
        return accountExpiredAt;
    }

    public void setAccountExpiredAt(LocalDateTime accountExpiredAt) {
        this.accountExpiredAt = accountExpiredAt;
    }

    public Integer getFailedAttempts() {
        return failedAttempts;
    }

    public void setFailedAttempts(Integer failedAttempts) {
        this.failedAttempts = failedAttempts;
    }

    public LocalDateTime getLockUntil() {
        return lockUntil;
    }

    public void setLockUntil(LocalDateTime lockUntil) {
        this.lockUntil = lockUntil;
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

    public LocalDateTime getUpdateTime() {
        return updateTime;
    }

    // 领域方法

    public boolean isAccountNonExpired() {
        return accountExpiredAt == null || LocalDateTime.now().isBefore(accountExpiredAt);
    }

    public boolean isCredentialsNonExpired() {
        return credentialsExpiredAt == null || LocalDateTime.now().isBefore(credentialsExpiredAt);
    }

    public boolean isAccountNonLocked() {
        boolean flag = getAccountNonLocked();
        boolean lockWindowPassed = (lockUntil == null) || LocalDateTime.now().isAfter(lockUntil);
        return flag && lockWindowPassed;
    }

    public void lockUntil(LocalDateTime until) {
        this.accountNonLocked = false;
        this.lockUntil = until;
        this.updateTime = LocalDateTime.now();
    }

    public void unlock() {
        this.accountNonLocked = true;
        this.lockUntil = null;
        this.failedAttempts = 0;
        this.updateTime = LocalDateTime.now();
    }

    public void recordFailedAttempt() {
        this.failedAttempts = (this.failedAttempts == null ? 0 : this.failedAttempts) + 1;
        this.updateTime = LocalDateTime.now();
    }

    public void resetFailedAttempts() {
        this.failedAttempts = 0;
        this.updateTime = LocalDateTime.now();
    }

    public void updateLastLoginTime() {
        this.lastLoginTime = LocalDateTime.now();
        this.updateTime = LocalDateTime.now();
    }

    @PrePersist
    protected void onCreate() {
        createTime = LocalDateTime.now();
        updateTime = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updateTime = LocalDateTime.now();
    }
}