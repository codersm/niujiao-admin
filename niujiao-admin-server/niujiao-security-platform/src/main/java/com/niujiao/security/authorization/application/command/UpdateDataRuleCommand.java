package com.niujiao.security.authorization.application.command;

/**
 * 更新数据规则命令
 */
public class UpdateDataRuleCommand {
    private final Long ruleId;
    private final String ruleName;
    private final String description;
    private final String ruleExpression;
    private final Boolean enabled;
    
    public UpdateDataRuleCommand(Long ruleId, String ruleName, String description, 
                               String ruleExpression, Boolean enabled) {
        this.ruleId = ruleId;
        this.ruleName = ruleName;
        this.description = description;
        this.ruleExpression = ruleExpression;
        this.enabled = enabled;
    }
    
    public Long getRuleId() {
        return ruleId;
    }
    
    public String getRuleName() {
        return ruleName;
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