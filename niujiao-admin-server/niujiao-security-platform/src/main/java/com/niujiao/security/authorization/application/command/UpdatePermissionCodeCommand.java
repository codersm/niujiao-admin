package com.niujiao.security.authorization.application.command;

/**
 * 更新权限码命令
 */
public class UpdatePermissionCodeCommand {
    private String code;
    private String name;
    private String parentCode;
    private Boolean isVisible;
    private String description;
    
    // 构造函数
    public UpdatePermissionCodeCommand() {}
    
    public UpdatePermissionCodeCommand(String code, String name, String parentCode, 
                                     Boolean isVisible, String description) {
        this.code = code;
        this.name = name;
        this.parentCode = parentCode;
        this.isVisible = isVisible;
        this.description = description;
    }
    
    // Getters and Setters
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getParentCode() { return parentCode; }
    public void setParentCode(String parentCode) { this.parentCode = parentCode; }
    
    public Boolean getIsVisible() { return isVisible; }
    public void setIsVisible(Boolean isVisible) { this.isVisible = isVisible; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}