package com.niujiao.security.authorization.domain.model.permission;

import com.niujiao.common.ddd.annotation.AggregateRoot;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.Set;
import java.util.HashSet;

/**
 * PermissionCode Aggregate Root
 * Represents a functional permission code that can be granted to roles.
 * This is the core of the permission system.
 * Supports hierarchical structure for building permission trees.
 */
@AggregateRoot
@Entity
@Table(name = "permission_code")
public class PermissionCode {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    @Column(name = "code", length = 100)
    private String code;
    
    @Column(name = "module_code", length = 50, nullable = false)
    private String moduleCode;
    
    @Column(name = "name", length = 100, nullable = false)
    private String name;
    
    @Column(name = "parent_code", length = 100)
    private String parentCode;
    
    @Column(name = "is_visible")
    private Boolean isVisible;
    
    @Column(name = "description", length = 500)
    private String description;
    
    @Column(name = "create_time")
    private LocalDateTime createTime;
    
    @Column(name = "update_time")
    private LocalDateTime updateTime;
    
    // 关联的资源集合
    @OneToMany(mappedBy = "permissionCode", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Set<PermissionCodeResource> resources = new HashSet<>();
    
    // 子权限码集合 - 通过parentCode关联
    @Transient
    private Set<PermissionCode> children = new HashSet<>();
    
    // Constructors
    public PermissionCode() {}
    
    public PermissionCode(String code, String moduleCode, String name, String description) {
        this.code = code;
        this.moduleCode = moduleCode;
        this.name = name;
        this.description = description;
        this.isVisible = true;
    }
    
    // Getters and Setters
    public String getCode() {
        return code;
    }
    
    public void setCode(String code) {
        this.code = code;
    }
    
    public String getModuleCode() {
        return moduleCode;
    }
    
    public void setModuleCode(String moduleCode) {
        this.moduleCode = moduleCode;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getParentCode() {
        return parentCode;
    }
    
    public void setParentCode(String parentCode) {
        this.parentCode = parentCode;
    }
    
    public Boolean getIsVisible() {
        return isVisible;
    }
    
    public void setIsVisible(Boolean isVisible) {
        this.isVisible = isVisible;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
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
    
    public Set<PermissionCodeResource> getResources() {
        return new HashSet<>(resources);
    }
    
    public void setResources(Set<PermissionCodeResource> resources) {
        this.resources = resources != null ? new HashSet<>(resources) : new HashSet<>();
    }
    
    public Set<PermissionCode> getChildren() {
        return new HashSet<>(children);
    }
    
    public void setChildren(Set<PermissionCode> children) {
        this.children = children != null ? new HashSet<>(children) : new HashSet<>();
    }
    
    // Business methods
    
    /**
     * 更新权限码名称
     * @param name 新的权限码名称
     */
    public void updateName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("权限码名称不能为空");
        }
        this.name = name.trim();
        this.updateTime = LocalDateTime.now();
    }
    
    /**
     * 更新父权限码
     * @param parentCode 新的父权限码
     */
    public void updateParentCode(String parentCode) {
        // 防止循环引用
        if (this.code != null && this.code.equals(parentCode)) {
            throw new IllegalArgumentException("权限码不能设置自己为父权限码");
        }
        this.parentCode = parentCode;
        this.updateTime = LocalDateTime.now();
    }
    
    /**
     * 更新可见性
     * @param isVisible 是否可见
     */
    public void updateVisibility(Boolean isVisible) {
        this.isVisible = isVisible;
        this.updateTime = LocalDateTime.now();
    }
    
    /**
     * 更新描述
     * @param description 新的描述
     */
    public void updateDescription(String description) {
        this.description = description;
        this.updateTime = LocalDateTime.now();
    }
    
    /**
     * 更新模块代码
     * @param moduleCode 新的模块代码
     */
    public void updateModuleCode(String moduleCode) {
        if (moduleCode == null || moduleCode.trim().isEmpty()) {
            throw new IllegalArgumentException("模块代码不能为空");
        }
        this.moduleCode = moduleCode.trim();
        this.updateTime = LocalDateTime.now();
    }
    
    public void addResource(PermissionCodeResource resource) {
        if (resource != null) {
            this.resources.add(resource);
        }
    }
    
    public void removeResource(PermissionCodeResource resource) {
        if (resource != null) {
            this.resources.remove(resource);
        }
    }
    
    public void addChild(PermissionCode child) {
        if (child != null) {
            this.children.add(child);
        }
    }
    
    public void removeChild(PermissionCode child) {
        if (child != null) {
            this.children.remove(child);
        }
    }
    
    public boolean isRoot() {
        return parentCode == null || parentCode.trim().isEmpty();
    }
    
    public boolean isLeaf() {
        return children == null || children.isEmpty();
    }
    
    public boolean containsResource(String resourceCode) {
        return resources.stream()
                .anyMatch(resource -> resource.getResourceCode().equals(resourceCode));
    }
    
    public Set<String> getAllResourceCodes() {
        Set<String> resourceCodes = new HashSet<>();
        resources.forEach(resource -> resourceCodes.add(resource.getResourceCode()));
        return resourceCodes;
    }
    
    public boolean isVisible() {
        return Boolean.TRUE.equals(isVisible);
    }
    
    public boolean isValid() {
        return code != null && !code.trim().isEmpty() 
            && moduleCode != null && !moduleCode.trim().isEmpty()
            && name != null && !name.trim().isEmpty();
    }
    
    @PreUpdate
    public void preUpdate() {
        this.updateTime = LocalDateTime.now();
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        PermissionCode that = (PermissionCode) o;
        return Objects.equals(code, that.code);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(code);
    }
    
    @Override
    public String toString() {
        return "PermissionCode{" +
                "code='" + code + '\'' +
                ", moduleCode='" + moduleCode + '\'' +
                ", name='" + name + '\'' +
                ", parentCode='" + parentCode + '\'' +
                ", isVisible=" + isVisible +
                ", description='" + description + '\'' +
                '}';
    }
}