package com.niujiao.security.iam.domain.model.role;

import com.niujiao.common.ddd.annotation.DomainEntity;
import com.niujiao.security.authorization.domain.model.permission.PermissionCode;
import com.niujiao.security.authorization.domain.model.resource.ResourceCode;
import jakarta.persistence.*;
import java.util.Objects;

/**
 * RoleDataPermission Entity
 * Represents the data permission configuration for a role on a specific resource.
 * This entity is part of the Role aggregate.
 */
@DomainEntity
@Entity
@Table(name = "role_data_permission")
public class RoleDataPermission {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "role_id", nullable = false)
    private Long roleId;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "permission_code", referencedColumnName = "code")
    private PermissionCode permissionCode;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "resource_code", referencedColumnName = "code")
    private ResourceCode resourceCode;
    
    @Column(name = "group_id", nullable = false)
    private Long groupId;
    
    // Constructors
    public RoleDataPermission() {}
    
    public RoleDataPermission(Long roleId, ResourceCode resourceCode, Long groupId) {
        this.roleId = roleId;
        this.resourceCode = resourceCode;
        this.groupId = groupId;
    }
    
    public RoleDataPermission(Long roleId, PermissionCode permissionCode, ResourceCode resourceCode, Long groupId) {
        this.roleId = roleId;
        this.permissionCode = permissionCode;
        this.resourceCode = resourceCode;
        this.groupId = groupId;
    }
    
    // Getters and Setters
    public Long getRoleId() {
        return roleId;
    }
    
    public void setRoleId(Long roleId) {
        this.roleId = roleId;
    }
    
    public PermissionCode getPermissionCode() {
        return permissionCode;
    }
    
    public void setPermissionCode(PermissionCode permissionCode) {
        this.permissionCode = permissionCode;
    }
    
    public ResourceCode getResourceCode() {
        return resourceCode;
    }
    
    public void setResourceCode(ResourceCode resourceCode) {
        this.resourceCode = resourceCode;
    }
    
    public Long getGroupId() {
        return groupId;
    }
    
    public void setGroupId(Long groupId) {
        this.groupId = groupId;
    }
    
    // Business Methods
    
    /**
     * 检查是否为指定角色的数据权限
     */
    public boolean isForRole(Long roleId) {
        return Objects.equals(this.roleId, roleId);
    }
    
    /**
     * 检查是否为指定权限码的数据权限
     */
    public boolean isForPermission(String permissionCode) {
        return this.permissionCode != null && 
               this.permissionCode.getCode().equals(permissionCode);
    }
    
    /**
     * 检查是否为指定资源的数据权限
     */
    public boolean isForResource(String resourceCode) {
        return this.resourceCode != null && 
               this.resourceCode.getCode().equals(resourceCode);
    }
    
    /**
     * 检查是否为指定规则组的数据权限
     */
    public boolean isForGroup(Long groupId) {
        return Objects.equals(this.groupId, groupId);
    }
    
    /**
     * 检查是否为全局数据权限（未指定具体权限码）
     */
    public boolean isGlobalDataPermission() {
        return permissionCode == null;
    }
    
    /**
     * 检查是否为权限码特定的数据权限
     */
    public boolean isPermissionSpecificDataPermission() {
        return permissionCode != null;
    }
    
    /**
     * 检查数据权限配置是否有效
     */
    public boolean isValid() {
        return roleId != null && resourceCode != null && groupId != null;
    }
    
    /**
     * 获取权限码字符串
     */
    public String getPermissionCodeString() {
        return permissionCode != null ? permissionCode.getCode() : null;
    }
    
    /**
     * 获取资源编码字符串
     */
    public String getResourceCodeString() {
        return resourceCode != null ? resourceCode.getCode() : null;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        RoleDataPermission that = (RoleDataPermission) o;
        return Objects.equals(roleId, that.roleId) && 
               Objects.equals(permissionCode, that.permissionCode) && 
               Objects.equals(resourceCode, that.resourceCode) && 
               Objects.equals(groupId, that.groupId);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(roleId, permissionCode, resourceCode, groupId);
    }
    
    @Override
    public String toString() {
        return "RoleDataPermission{" +
                "roleId=" + roleId +
                ", permissionCode=" + getPermissionCodeString() +
                ", resourceCode=" + getResourceCodeString() +
                ", groupId=" + groupId +
                '}';
    }
}