package com.niujiao.security.authorization.application.query;

/**
 * 根据ID查询数据规则组查询对象
 */
public class GetDataRuleGroupByIdQuery {
    private final Long id;
    
    public GetDataRuleGroupByIdQuery(Long id) {
        this.id = id;
    }
    
    public Long getId() {
        return id;
    }
}