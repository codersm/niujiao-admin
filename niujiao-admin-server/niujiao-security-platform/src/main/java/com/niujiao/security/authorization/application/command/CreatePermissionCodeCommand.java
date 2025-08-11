package com.niujiao.security.authorization.application.command;

/**
 * 创建权限码命令
 */
public class CreatePermissionCodeCommand {
    private final String code;
    private final String moduleCode;
    private final String name;
    private final String parentCode;
    private final Boolean isVisible;
    private final String description;
    
    public CreatePermissionCodeCommand(String code, String moduleCode, String name, 
                                     String parentCode, Boolean isVisible, String description) {
        this.code = code;
        this.moduleCode = moduleCode;
        this.name = name;
        this.parentCode = parentCode;
        this.isVisible = isVisible;
        this.description = description;
    }
    
    // Getters
    public String getCode() { return code; }
    public String getModuleCode() { return moduleCode; }
    public String getName() { return name; }
    public String getParentCode() { return parentCode; }
    public Boolean getIsVisible() { return isVisible; }
    public String getDescription() { return description; }
}