package com.niujiao.security.authorization.domain.model.resource;

import com.niujiao.common.ddd.annotation.AggregateRoot;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.Set;
import java.util.HashSet;

/**
 * Resource Aggregate Root
 * Represents a unified abstraction of all resources that need permission control.
 * This includes backend APIs, frontend menus, buttons, and UI blocks.
 * This is an Aggregate Root.
 */
@AggregateRoot
@Entity
@Table(name = "resource")
public class Resource {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "resource_code", length = 100)
    private String resourceCode;
    
    @Column(name = "module_code", length = 50, nullable = false)
    private String moduleCode;
    
    @Column(name = "parent_code", length = 100)
    private String parentCode;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "resource_type", length = 20, nullable = false)
    private ResourceType resourceType;
    
    @Column(name = "permission_code", length = 100)
    private String permissionCode;
    
    @Column(name = "name", length = 100, nullable = false)
    private String name;
    
    @Column(name = "description", length = 500)
    private String description;
    
    @Column(name = "sort")
    private Integer sort;
    
    @Column(name = "enabled")
    private Boolean enabled;
    
    @Column(name = "create_time")
    private LocalDateTime createTime;
    
    @Column(name = "update_time")
    private LocalDateTime updateTime;
    
    // 关联的资源字段
    @OneToMany(mappedBy = "resource", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private Set<ResourceField> fields = new HashSet<>();
    
    // Constructors
    public Resource() {}
    
    public Resource(String resourceCode, String moduleCode, ResourceType resourceType, String name) {
        this.resourceCode = resourceCode;
        this.moduleCode = moduleCode;
        this.resourceType = resourceType;
        this.name = name;
        this.enabled = true;
        this.sort = 0;
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getResourceCode() {
        return resourceCode;
    }
    
    public void setResourceCode(String resourceCode) {
        this.resourceCode = resourceCode;
    }
    
    public String getModuleCode() {
        return moduleCode;
    }
    
    public void setModuleCode(String moduleCode) {
        this.moduleCode = moduleCode;
    }
    
    public String getParentCode() {
        return parentCode;
    }
    
    public void setParentCode(String parentCode) {
        this.parentCode = parentCode;
    }
    
    public ResourceType getResourceType() {
        return resourceType;
    }
    
    public void setResourceType(ResourceType resourceType) {
        this.resourceType = resourceType;
    }
    
    public String getPermissionCode() {
        return permissionCode;
    }
    
    public void setPermissionCode(String permissionCode) {
        this.permissionCode = permissionCode;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public Integer getSort() {
        return sort;
    }
    
    public void setSort(Integer sort) {
        this.sort = sort;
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
    
    public Set<ResourceField> getFields() {
        return new HashSet<>(fields);
    }
    
    public void setFields(Set<ResourceField> fields) {
        this.fields = fields != null ? new HashSet<>(fields) : new HashSet<>();
    }
    
    // Business methods
    public boolean isEnabled() {
        return Boolean.TRUE.equals(enabled);
    }
    
    public void enable() {
        this.enabled = true;
    }
    
    public void disable() {
        this.enabled = false;
    }
    
    public boolean isRoot() {
        return parentCode == null || parentCode.trim().isEmpty();
    }
    
    public boolean isLeaf() {
        return fields == null || fields.isEmpty();
    }
    
    public boolean hasPermissionCode() {
        return permissionCode != null && !permissionCode.trim().isEmpty();
    }
    
    public boolean isApiResource() {
        return ResourceType.API.equals(resourceType);
    }
    
    public boolean isMenuResource() {
        return ResourceType.MENU.equals(resourceType);
    }
    
    public boolean isButtonResource() {
        return ResourceType.BUTTON.equals(resourceType);
    }
    
    public boolean isUiBlockResource() {
        return ResourceType.UI_BLOCK.equals(resourceType);
    }
    
    public void addField(ResourceField field) {
        if (field != null) {
            this.fields.add(field);
        }
    }
    
    public void removeField(ResourceField field) {
        if (field != null) {
            this.fields.remove(field);
        }
    }
    
    public boolean hasFields() {
        return fields != null && !fields.isEmpty();
    }
    
    public boolean isValid() {
        return resourceCode != null && !resourceCode.trim().isEmpty() 
            && moduleCode != null && !moduleCode.trim().isEmpty()
            && resourceType != null && name != null && !name.trim().isEmpty();
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Resource resource = (Resource) o;
        return Objects.equals(id, resource.id);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
    
    @Override
    public String toString() {
        return "Resource{" +
                "id=" + id +
                ", resourceCode='" + resourceCode + '\'' +
                ", moduleCode='" + moduleCode + '\'' +
                ", parentCode='" + parentCode + '\'' +
                ", resourceType=" + resourceType +
                ", permissionCode='" + permissionCode + '\'' +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", sort=" + sort +
                ", enabled=" + enabled +
                '}';
    }
    
    @PreUpdate
    public void preUpdate() {
        this.updateTime = LocalDateTime.now();
    }
}