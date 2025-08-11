package com.niujiao.security.authorization.application.query;

import org.springframework.data.domain.Pageable;

/**
 * 查询数据规则组列表查询对象
 */
public class GetDataRuleGroupsQuery {
    private final Pageable pageable;
    
    public GetDataRuleGroupsQuery(Pageable pageable) {
        this.pageable = pageable;
    }
    
    public Pageable getPageable() {
        return pageable;
    }
}