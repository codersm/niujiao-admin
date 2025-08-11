package com.niujiao.security.iam.domain.model.user;
import com.niujiao.common.ddd.annotation.AggregateRoot;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.Set;
import java.util.HashSet;

/**
 * 用户聚合根
 * 代表系统中的用户，具有认证和授权能力
 * 这是用户聚合的根实体，负责维护用户相关的业务规则和数据一致性
 */
@Entity
@Table(name = "sys_user")
@AggregateRoot("用户聚合根")
public class User {
    
    /**
     * 用户唯一标识
     * 主键，系统自动生成
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    
    /**
     * 用户名
     * 用于登录的唯一用户名，不可重复
     * 长度限制：3-50个字符
     */
    @Column(name = "username", length = 50, nullable = false, unique = true)
    private String username;
    
    /**
     * 邮箱地址
     * 用户的邮箱，可用于登录和找回密码
     * 必须符合邮箱格式，不可重复
     */
    @Column(name = "email", length = 100, unique = true)
    private String email;
    
    /**
     * 手机号码
     * 用户的手机号，可用于短信验证
     * 长度限制：11位数字
     */
    @Column(name = "phone", length = 20)
    private String phone;
    
    /**
     * 真实姓名
     * 用户的真实姓名，用于显示和身份识别
     */
    @Column(name = "real_name", length = 50)
    private String realName;
    
    /**
     * 头像URL
     * 用户头像的存储路径或URL
     */
    @Column(name = "avatar", length = 500)
    private String avatar;
    
    /**
     * 密码
     * 加密后的用户密码，用于身份验证
     * 存储时必须经过加密处理
     */
    @Column(name = "password", length = 255, nullable = false)
    private String password;
    
    /**
     * 账户启用状态
     */
    @Column(name = "enabled")
    private Boolean enabled = true;
    
    /**
     * 创建时间
     * 用户账户的创建时间
     */
    @Column(name = "create_time")
    private LocalDateTime createTime;
    
    /**
     * 更新时间
     * 用户信息的最后更新时间
     */
    @Column(name = "update_time")
    private LocalDateTime updateTime;
    
    /**
     * 用户角色关联集合
     * 一个用户可以拥有多个角色，支持时间范围控制
     * 使用级联操作，当用户被删除时，相关的用户角色关联也会被删除
     */
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Set<UserRole> userRoles = new HashSet<>();
    
    // 构造函数
    public User() {
        this.createTime = LocalDateTime.now();
    }
    
    public User(String username, String email, String password, String phone) {
        this();
        this.username = username;
        this.email = email;
        this.phone = phone;
        this.password = password;
        this.enabled = true;
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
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
    
    public String getPhone() {
        return phone;
    }
    
    public void setPhone(String phone) {
        this.phone = phone;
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
    
    public String getPassword() {
        return password;
    }
    
    public void setPassword(String password) {
        this.password = password;
    }
    
    public Boolean getEnabled() {
        return enabled;
    }
    
    public void setEnabled(Boolean enabled) {
        this.enabled = enabled;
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
    
    public Set<UserRole> getUserRoles() {
        return new HashSet<>(userRoles);
    }
    
    public void setUserRoles(Set<UserRole> userRoles) {
        this.userRoles = userRoles != null ? new HashSet<>(userRoles) : new HashSet<>();
    }
    
    // 领域业务方法
    
    /**
     * 添加用户角色
     * 为用户分配新的角色，支持时间范围控制
     */
    public void addRole(UserRole userRole) {
        Objects.requireNonNull(userRole, "用户角色不能为空");
        if (userRole.isForUser(this.id)) {
            this.userRoles.add(userRole);
            userRole.setUser(this); // 设置双向关联
        }
    }
    
    /**
     * 移除用户角色
     * 从用户的角色集合中移除指定角色
     */
    public void removeRole(Long roleId) {
        Objects.requireNonNull(roleId, "角色ID不能为空");
        this.userRoles.removeIf(userRole -> Objects.equals(userRole.getRoleId(), roleId));
    }
    
    /**
     * 移除用户角色（通过UserRole对象）
     */
    public void removeRole(UserRole userRole) {
        Objects.requireNonNull(userRole, "用户角色不能为空");
        this.userRoles.remove(userRole);
    }
    
    /**
     * 检查用户是否启用
     */
    public boolean isEnabled() {
        return enabled != null && enabled;
    }
    
    /**
     * 启用用户账户
     */
    public void enable() {
        this.enabled = true;
    }
    
    /**
     * 禁用用户账户
     */
    public void disable() {
        this.enabled = false;
    }
    
    /**
     * 获取所有活跃的角色ID
     * 返回当前时间有效的角色ID集合
     */
    public Set<Long> getActiveRoleIds() {
        Set<Long> roleIds = new HashSet<>();
        userRoles.stream()
                .filter(UserRole::isActive)
                .forEach(ur -> roleIds.add(ur.getRoleId()));
        return roleIds;
    }
    
    /**
     * 获取所有角色ID（包括非活跃的）
     */
    public Set<Long> getAllRoleIds() {
        Set<Long> roleIds = new HashSet<>();
        userRoles.forEach(ur -> roleIds.add(ur.getRoleId()));
        return roleIds;
    }
    
    /**
     * 检查用户是否拥有指定角色
     * 只检查当前活跃的角色
     */
    public boolean hasRole(Long roleId) {
        return userRoles.stream()
                .anyMatch(ur -> ur.isForRole(roleId) && ur.isActive());
    }
    
    /**
     * 检查用户是否有任何角色
     */
    public boolean hasAnyRole() {
        return userRoles.stream().anyMatch(UserRole::isActive);
    }
    
    /**
     * 修改密码
     * 业务方法，用于安全地修改用户密码
     */
    public void changePassword(String newPassword) {
        Objects.requireNonNull(newPassword, "新密码不能为空");
        this.password = newPassword;
        this.updateTime = LocalDateTime.now();
    }
    
    /**
     * 更新用户基本信息
     * 业务方法，用于更新用户的基本资料信息
     */
    public void updateBasicInfo(String realName, String email, String phone, String avatar) {
        // 验证邮箱格式（如果提供）
        if (email != null && !email.trim().isEmpty()) {
            if (!isValidEmail(email)) {
                throw new IllegalArgumentException("邮箱格式不正确: " + email);
            }
        }
        
        // 验证手机号格式（如果提供）
        if (phone != null && !phone.trim().isEmpty()) {
            if (!isValidPhone(phone)) {
                throw new IllegalArgumentException("手机号格式不正确: " + phone);
            }
        }
        
        this.realName = realName;
        this.email = email;
        this.phone = phone;
        this.avatar = avatar;
        this.updateTime = LocalDateTime.now();
    }
    
    /**
     * 验证邮箱格式
     */
    private boolean isValidEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            return false;
        }
        // 简单的邮箱格式验证
        return email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    }
    
    /**
     * 验证手机号格式
     */
    private boolean isValidPhone(String phone) {
        if (phone == null || phone.trim().isEmpty()) {
            return false;
        }
        // 简单的手机号格式验证（11位数字）
        return phone.matches("^1[3-9]\\d{9}$");
    }

    /**
     * 验证用户数据的有效性
     */
    public boolean isValid() {
        return username != null && !username.trim().isEmpty() &&
               password != null && !password.trim().isEmpty();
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
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        User user = (User) o;
        return Objects.equals(username, user.username);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(username);
    }
    
    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", username='" + username + '\'' +
                ", email='" + email + '\'' +
                ", enabled=" + enabled +
                ", roleCount=" + getActiveRoleIds().size() +
                '}';
    }
    
    /**
     * 检查用户是否可以被删除
     * 系统用户或管理员用户不能被删除
     */
    public boolean canBeDeleted() {
        // 根据业务规则判断，例如：
        // - 不能删除系统用户
        // - 不能删除超级管理员
        // - 不能删除当前登录用户
        return !"admin".equals(this.username) && !"system".equals(this.username);
    }
}