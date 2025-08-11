package com.niujiao.security.iam.application.command;

/**
 * 切换用户状态命令
 */
public class ToggleUserStatusCommand {
    private Long userId;
    private boolean enabled;
    
    public ToggleUserStatusCommand() {}
    
    public ToggleUserStatusCommand(Long userId, boolean enabled) {
        this.userId = userId;
        this.enabled = enabled;
    }
    
    // Getters and Setters
    public Long getUserId() {
        return userId;
    }
    
    public void setUserId(Long userId) {
        this.userId = userId;
    }
    
    public boolean isEnabled() {
        return enabled;
    }
    
    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }
}