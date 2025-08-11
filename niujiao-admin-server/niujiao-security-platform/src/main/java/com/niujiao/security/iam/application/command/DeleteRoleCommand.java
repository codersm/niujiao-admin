package com.niujiao.security.iam.application.command;

import javax.validation.constraints.NotNull;

/**
 * 删除角色命令
 */
public class DeleteRoleCommand {
    
    @NotNull(message = "角色ID不能为空")
    private Long roleId;
    
    public DeleteRoleCommand() {}
    
    public DeleteRoleCommand(Long roleId) {
        this.roleId = roleId;
    }
    
    // Getters and Setters
    public Long getRoleId() {
        return roleId;
    }
    
    public void setRoleId(Long roleId) {
        this.roleId = roleId;
    }
}