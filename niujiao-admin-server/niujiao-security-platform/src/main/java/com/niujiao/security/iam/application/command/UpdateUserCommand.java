package com.niujiao.security.iam.application.command;

/**
 * 更新用户命令
 */
public class UpdateUserCommand {
    private Long userId;
    private String realName;
    private String email;
    private String phone;
    private String description;
    
    public UpdateUserCommand() {}
    
    public UpdateUserCommand(Long userId, String realName, String email, 
                           String phone, String description) {
        this.userId = userId;
        this.realName = realName;
        this.email = email;
        this.phone = phone;
        this.description = description;
    }
    
    // Getters and Setters
    public Long getUserId() {
        return userId;
    }
    
    public void setUserId(Long userId) {
        this.userId = userId;
    }
    
    public String getRealName() {
        return realName;
    }
    
    public void setRealName(String realName) {
        this.realName = realName;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getPhone() {
        return phone;
    }
    
    public void setPhone(String phone) {
        this.phone = phone;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
}