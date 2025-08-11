package com.niujiao.security.authorization.application.command;

/**
 * 向规则组添加规则命令
 */
public class AddRuleToGroupCommand {
    private final Long groupId;
    private final Long ruleId;
    
    public AddRuleToGroupCommand(Long groupId, Long ruleId) {
        this.groupId = groupId;
        this.ruleId = ruleId;
    }
    
    public Long getGroupId() {
        return groupId;
    }
    
    public Long getRuleId() {
        return ruleId;
    }
}