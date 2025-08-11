package com.niujiao.security.authorization.application.command;

/**
 * 删除数据规则命令
 */
public class DeleteDataRuleCommand {
    private final Long ruleId;
    
    public DeleteDataRuleCommand(Long ruleId) {
        this.ruleId = ruleId;
    }
    
    public Long getRuleId() {
        return ruleId;
    }
}