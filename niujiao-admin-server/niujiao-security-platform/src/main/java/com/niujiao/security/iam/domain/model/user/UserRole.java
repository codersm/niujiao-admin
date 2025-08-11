package com.niujiao.security.iam.domain.model.user;

import com.niujiao.common.ddd.annotation.DomainEntity;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.Objects;

/**
 * 用户角色关联实体
 * 表示用户与角色之间的关联关系，支持时间范围控制
 * 这是User聚合内的实体，不是聚合根
 */
@Entity
@Table(name = "sys_user_role")
@DomainEntity("用户角色关联实体")
public class UserRole {
    
    /**
     * 用户角色关联唯一标识
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    
    /**
     * 关联的用户实体
     * 多对一关系，多个用户角色关联可以属于同一个用户
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
    
    /**
     * 角色ID
     * 关联的角色标识，不直接关联Role实体以避免跨聚合引用
     */
    @Column(name = "role_id", nullable = false)
    private Long roleId;
    
    /**
     * 授权生效时间
     * 为空表示立即生效
     * 用于实现定时授权功能
     */
    @Column(name = "start_time")
    private LocalDateTime startTime;
    
    /**
     * 授权失效时间
     * 为空表示永不失效
     * 用于实现临时授权功能
     */
    @Column(name = "end_time")
    private LocalDateTime endTime;
    
    /**
     * 创建时间
     * 记录授权关系的建立时间
     */
    @Column(name = "create_time")
    private LocalDateTime createTime;
    
    // 构造函数
    public UserRole() {
        this.createTime = LocalDateTime.now();
    }
    
    public UserRole(User user, Long roleId, LocalDateTime startTime, LocalDateTime endTime) {
        this();
        this.user = user;
        this.roleId = roleId;
        this.startTime = startTime;
        this.endTime = endTime;
    }
    
    public UserRole(Long userId, Long roleId, LocalDateTime startTime, LocalDateTime endTime) {
        this();
        this.roleId = roleId;
        this.startTime = startTime;
        this.endTime = endTime;
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public User getUser() {
        return user;
    }
    
    public void setUser(User user) {
        this.user = user;
    }
    
    /**
     * 获取用户ID
     * 从关联的用户实体中获取ID
     */
    public Long getUserId() {
        return user != null ? user.getId() : null;
    }
    
    public Long getRoleId() {
        return roleId;
    }
    
    public void setRoleId(Long roleId) {
        this.roleId = roleId;
    }
    
    public LocalDateTime getStartTime() {
        return startTime;
    }
    
    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }
    
    public LocalDateTime getEndTime() {
        return endTime;
    }
    
    public void setEndTime(LocalDateTime endTime) {
        this.endTime = endTime;
    }
    
    public LocalDateTime getCreateTime() {
        return createTime;
    }
    
    public void setCreateTime(LocalDateTime createTime) {
        this.createTime = createTime;
    }
    
    // 领域业务方法
    
    /**
     * 检查角色授权是否当前活跃
     * 根据当前时间判断授权是否在有效期内
     */
    public boolean isActive() {
        LocalDateTime now = LocalDateTime.now();
        return (startTime == null || !startTime.isAfter(now)) &&
               (endTime == null || !endTime.isBefore(now));
    }
    
    /**
     * 检查角色授权在指定时间是否活跃
     */
    public boolean isActiveAt(LocalDateTime time) {
        if (time == null) {
            return isActive();
        }
        return (startTime == null || !startTime.isAfter(time)) &&
               (endTime == null || !endTime.isBefore(time));
    }
    
    /**
     * 检查是否为永久授权
     * 既没有开始时间限制，也没有结束时间限制
     */
    public boolean isPermanent() {
        return startTime == null && endTime == null;
    }
    
    /**
     * 检查时间设置是否有效
     * 如果同时设置了开始和结束时间，开始时间必须早于结束时间
     */
    public boolean isValid() {
        if (startTime != null && endTime != null) {
            return startTime.isBefore(endTime);
        }
        return true;
    }
    
    /**
     * 检查是否为指定用户的角色
     */
    public boolean isForUser(Long userId) {
        return Objects.equals(getUserId(), userId);
    }
    
    /**
     * 检查是否为指定角色
     */
    public boolean isForRole(Long roleId) {
        return Objects.equals(this.roleId, roleId);
    }
    
    /**
     * 延长授权结束时间
     * 只有新的结束时间晚于当前结束时间才会更新
     */
    public void extendEndTime(LocalDateTime newEndTime) {
        if (newEndTime != null && (endTime == null || newEndTime.isAfter(endTime))) {
            this.endTime = newEndTime;
        }
    }
    
    /**
     * 设置立即生效
     * 清除开始时间限制
     */
    public void setImmediateActivation() {
        this.startTime = null;
    }
    
    /**
     * 设置为永久授权
     * 清除所有时间限制
     */
    public void setPermanent() {
        this.startTime = null;
        this.endTime = null;
    }
    
    /**
     * 检查授权是否即将过期
     * 在指定的天数内将过期
     */
    public boolean isExpiringWithin(int days) {
        if (endTime == null) {
            return false; // 永不过期
        }
        LocalDateTime threshold = LocalDateTime.now().plusDays(days);
        return endTime.isBefore(threshold);
    }
    
    @PrePersist
    protected void onCreate() {
        if (createTime == null) {
            createTime = LocalDateTime.now();
        }
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        UserRole userRole = (UserRole) o;
        return Objects.equals(getUserId(), userRole.getUserId()) && 
               Objects.equals(roleId, userRole.roleId);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(getUserId(), roleId);
    }
    
    @Override
    public String toString() {
        return "UserRole{" +
                "id=" + id +
                ", userId=" + getUserId() +
                ", roleId=" + roleId +
                ", startTime=" + startTime +
                ", endTime=" + endTime +
                ", active=" + isActive() +
                '}';
    }
}