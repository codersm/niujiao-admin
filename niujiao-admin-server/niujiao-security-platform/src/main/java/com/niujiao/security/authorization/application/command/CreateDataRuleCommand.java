package com.niujiao.security.authorization.application.command;

/**
 * 创建数据规则命令
 */
public class CreateDataRuleCommand {
    private final String ruleName;
    private final String ruleCode;
    private final String module;
    private final String description;
    private final String ruleExpression;
    private final Boolean enabled;
    
    public CreateDataRuleCommand(String ruleName, String ruleCode, String module, 
                               String description, String ruleExpression, Boolean enabled) {
        this.ruleName = ruleName;
        this.ruleCode = ruleCode;
        this.module = module;
        this.description = description;
        this.ruleExpression = ruleExpression;
        this.enabled = enabled;
    }
    
    public String getRuleName() {
        return ruleName;
    }
    
    public String getRuleCode() {
        return ruleCode;
    }
    
    public String getModule() {
        return module;
    }
    
    public String getDescription() {
        return description;
    }
    
    public String getRuleExpression() {
        return ruleExpression;
    }
    
    public Boolean getEnabled() {
        return enabled;
    }
}