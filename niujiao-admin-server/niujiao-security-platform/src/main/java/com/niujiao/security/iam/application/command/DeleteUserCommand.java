package com.niujiao.security.iam.application.command;

/**
 * 删除用户命令
 */
public class DeleteUserCommand {
    private Long userId;
    
    public DeleteUserCommand() {}
    
    public DeleteUserCommand(Long userId) {
        this.userId = userId;
    }
    
    // Getters and Setters
    public Long getUserId() {
        return userId;
    }
    
    public void setUserId(Long userId) {
        this.userId = userId;
    }
}