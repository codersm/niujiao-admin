package com.niujiao.security.authorization.application.command;

/**
 * 从规则组移除规则命令
 */
public class RemoveRuleFromGroupCommand {
    private final Long groupId;
    private final Long ruleId;
    
    public RemoveRuleFromGroupCommand(Long groupId, Long ruleId) {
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