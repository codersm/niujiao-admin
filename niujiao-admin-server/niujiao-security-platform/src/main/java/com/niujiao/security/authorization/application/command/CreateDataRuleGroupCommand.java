package com.niujiao.security.authorization.application.command;

/**
 * 创建数据规则组命令
 */
public class CreateDataRuleGroupCommand {
    private final String name;
    private final String description;
    private final Boolean enabled;
    
    public CreateDataRuleGroupCommand(String name, String description, Boolean enabled) {
        this.name = name;
        this.description = description;
        this.enabled = enabled;
    }
    
    public String getName() {
        return name;
    }
    
    public String getDescription() {
        return description;
    }
    
    public Boolean getEnabled() {
        return enabled;
    }
}