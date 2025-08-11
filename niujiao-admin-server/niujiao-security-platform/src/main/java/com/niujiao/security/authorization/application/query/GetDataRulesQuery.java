package com.niujiao.security.authorization.application.query;

import org.springframework.data.domain.Pageable;

/**
 * 查询数据规则列表查询对象
 */
public class GetDataRulesQuery {
    private final Pageable pageable;
    private final String keyword;
    private final String module;
    
    public GetDataRulesQuery(Pageable pageable, String keyword, String module) {
        this.pageable = pageable;
        this.keyword = keyword;
        this.module = module;
    }
    
    public Pageable getPageable() {
        return pageable;
    }
    
    public String getKeyword() {
        return keyword;
    }
    
    public String getModule() {
        return module;
    }
}