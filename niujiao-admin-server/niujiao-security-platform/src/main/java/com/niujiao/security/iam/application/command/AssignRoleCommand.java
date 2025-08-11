package com.niujiao.security.iam.application.command;

import java.time.LocalDateTime;

/**
 * 分配角色命令
 */
public class AssignRoleCommand {
    private Long userId;
    private Long roleId;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    
    public AssignRoleCommand() {}
    
    public AssignRoleCommand(Long userId, Long roleId, LocalDateTime startTime, LocalDateTime endTime) {
        this.userId = userId;
        this.roleId = roleId;
        this.startTime = startTime;
        this.endTime = endTime;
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
}