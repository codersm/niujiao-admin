package com.niujiao.security.iam.application.command;

/**
 * 移除角色命令
 */
public class RemoveRoleCommand {
    private Long userId;
    private Long roleId;
    
    public RemoveRoleCommand() {}
    
    public RemoveRoleCommand(Long userId, Long roleId) {
        this.userId = userId;
        this.roleId = roleId;
    }
    
    // Getters and Setters
    public Long getUserId() {
        return userId;
    }
    
    public void setUserId(Long userId) {
        this.userId = userId;
    }
    
    public Long getRoleId() {
        return roleId;
    }
    
    public void setRoleId(Long roleId) {
        this.roleId = roleId;
    }
}