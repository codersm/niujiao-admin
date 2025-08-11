package com.niujiao.security.iam.domain.model.role;

import com.niujiao.common.ddd.annotation.AggregateRoot;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.Set;
import java.util.HashSet;

/**
 * 角色聚合根
 * 代表系统中的角色，用于权限管理和访问控制
 * 这是角色聚合的根实体，负责维护角色相关的业务规则
 */
@Entity
@Table(name = "sys_role")
@AggregateRoot("角色聚合根")
public class Role {
    
    /**
     * 角色唯一标识
     * 主键，系统自动生成
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    
    /**
     * 角色名称
     * 角色的显示名称，用于界面展示
     * 例如："系统管理员"、"普通用户"
     */
    @Column(name = "name", length = 100, nullable = false)
    private String name;
    
    /**
     * 角色编码
     * 角色的唯一编码，用于程序中的角色识别
     * 例如："ADMIN"、"USER"、"GUEST"
     * 必须唯一，不可重复
     */
    @Column(name = "code", length = 50, nullable = false, unique = true)
    private String code;
    
    /**
     * 角色描述
     * 角色的详细描述信息，说明角色的职责和权限范围
     */
    @Column(name = "description", length = 500)
    private String description;
    
    /**
     * 角色启用状态
     * true: 角色启用，可以分配给用户
     * false: 角色禁用，不能分配给用户，已分配的用户权限失效
     */
    @Column(name = "enabled")
    private Boolean enabled = true;
    
    /**
     * 创建时间
     * 角色的创建时间
     */
    @Column(name = "create_time")
    private LocalDateTime createTime;
    
    /**
     * 更新时间
     * 角色信息的最后更新时间
     */
    @Column(name = "update_time")
    private LocalDateTime updateTime;
    
    /**
     * 角色权限集合
     * 角色拥有的功能权限列表
     */
    @OneToMany(mappedBy = "roleId", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Set<RolePermission> permissions = new HashSet<>();
    
    /**
     * 角色数据权限集合
     * 角色拥有的数据访问权限列表
     */
    @OneToMany(mappedBy = "roleId", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Set<RoleDataPermission> dataPermissions = new HashSet<>();
    
    /**
     * 角色字段权限集合
     * 角色拥有的字段访问权限列表
     */
    @OneToMany(mappedBy = "roleId", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Set<RoleFieldPermission> fieldPermissions = new HashSet<>();
    
    // 构造函数
    public Role() {
        this.createTime = LocalDateTime.now();
    }
    
    public Role(String name, String code, String description) {
        this();
        this.name = name;
        this.code = code;
        this.description = description;
        this.enabled = true;
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getCode() {
        return code;
    }
    
    public void setCode(String code) {
        this.code = code;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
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
    
    public Set<RolePermission> getPermissions() {
        return new HashSet<>(permissions);
    }
    
    public void setPermissions(Set<RolePermission> permissions) {
        this.permissions = permissions != null ? new HashSet<>(permissions) : new HashSet<>();
    }
    
    public Set<RoleDataPermission> getDataPermissions() {
        return new HashSet<>(dataPermissions);
    }
    
    public void setDataPermissions(Set<RoleDataPermission> dataPermissions) {
        this.dataPermissions = dataPermissions != null ? new HashSet<>(dataPermissions) : new HashSet<>();
    }
    
    public Set<RoleFieldPermission> getFieldPermissions() {
        return new HashSet<>(fieldPermissions);
    }
    
    public void setFieldPermissions(Set<RoleFieldPermission> fieldPermissions) {
        this.fieldPermissions = fieldPermissions != null ? new HashSet<>(fieldPermissions) : new HashSet<>();
    }
    
    // 领域业务方法
    
    /**
     * 检查角色是否启用
     */
    public boolean isEnabled() {
        return enabled != null && enabled;
    }
    
    /**
     * 启用角色
     */
    public void enable() {
        this.enabled = true;
        this.updateTime = LocalDateTime.now();
    }
    
    /**
     * 禁用角色
     */
    public void disable() {
        this.enabled = false;
        this.updateTime = LocalDateTime.now();
    }
    
    /**
     * 检查是否为系统角色
     * 系统角色通常不允许删除或修改
     */
    public boolean isSystemRole() {
        return "SYSTEM".equals(this.code) || "ADMIN".equals(this.code);
    }
    
    /**
     * 检查角色是否可以被删除
     * 系统角色不能被删除
     */
    public boolean canBeDeleted() {
        return !isSystemRole();
    }
    
    /**
     * 添加权限
     */
    public void addPermission(RolePermission permission) {
        Objects.requireNonNull(permission, "权限不能为空");
        if (permission.isForRole(this.id)) {
            this.permissions.add(permission);
        }
    }
    
    /**
     * 移除权限
     */
    public void removePermission(RolePermission permission) {
        Objects.requireNonNull(permission, "权限不能为空");
        this.permissions.remove(permission);
    }
    
    /**
     * 检查是否拥有指定权限
     */
    public boolean hasPermission(String permissionCode) {
        return permissions.stream()
                .anyMatch(p -> p.isForPermission(permissionCode));
    }
    
    /**
     * 添加数据权限
     */
    public void addDataPermission(RoleDataPermission dataPermission) {
        Objects.requireNonNull(dataPermission, "数据权限不能为空");
        if (dataPermission.isForRole(this.id)) {
            this.dataPermissions.add(dataPermission);
        }
    }
    
    /**
     * 移除数据权限
     */
    public void removeDataPermission(RoleDataPermission dataPermission) {
        Objects.requireNonNull(dataPermission, "数据权限不能为空");
        this.dataPermissions.remove(dataPermission);
    }
    
    /**
     * 添加字段权限
     */
    public void addFieldPermission(RoleFieldPermission fieldPermission) {
        Objects.requireNonNull(fieldPermission, "字段权限不能为空");
        if (fieldPermission.isForRole(this.id)) {
            this.fieldPermissions.add(fieldPermission);
        }
    }
    
    /**
     * 移除字段权限
     */
    public void removeFieldPermission(RoleFieldPermission fieldPermission) {
        Objects.requireNonNull(fieldPermission, "字段权限不能为空");
        this.fieldPermissions.remove(fieldPermission);
    }
    
    /**
     * 验证角色数据的有效性
     */
    public boolean isValid() {
        return name != null && !name.trim().isEmpty() &&
               code != null && !code.trim().isEmpty();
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
        Role role = (Role) o;
        return Objects.equals(code, role.code);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(code);
    }
    
    @Override
    public String toString() {
        return "Role{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", code='" + code + '\'' +
                ", enabled=" + enabled +
                ", permissionCount=" + permissions.size() +
                '}';
    }
}