package com.niujiao.security.iam.application.command;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

/**
 * 更新角色命令
 */
public class UpdateRoleCommand {
    
    @NotNull(message = "角色ID不能为空")
    private Long roleId;
    
    @Size(max = 100, message = "角色名称长度不能超过100个字符")
    private String name;
    
    @Size(max = 500, message = "角色描述长度不能超过500个字符")
    private String description;
    
    private Boolean enabled;
    
    public UpdateRoleCommand() {}
    
    public UpdateRoleCommand(Long roleId, String name, String description, Boolean enabled) {
        this.roleId = roleId;
        this.name = name;
        this.description = description;
        this.enabled = enabled;
    }
    
    // Getters and Setters
    public Long getRoleId() {
        return roleId;
    }
    
    public void setRoleId(Long roleId) {
        this.roleId = roleId;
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
    
    public Boolean getEnabled() {
        return enabled;
    }
    
    public void setEnabled(Boolean enabled) {
        this.enabled = enabled;
    }
}