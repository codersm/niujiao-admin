package com.niujiao.security.authorization.application.query;

/**
 * 根据ID查询数据规则查询对象
 */
public class GetDataRuleByIdQuery {
    private final Long ruleId;
    
    public GetDataRuleByIdQuery(Long ruleId) {
        this.ruleId = ruleId;
    }
    
    public Long getRuleId() {
        return ruleId;
    }
}