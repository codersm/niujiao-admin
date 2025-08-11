package com.niujiao.security.authorization.application.query;

import org.springframework.data.domain.Pageable;

/**
 * 查询资源列表查询对象
 */
public class GetResourcesQuery {
    private final Pageable pageable;
    private final String keyword;
    private final String resourceType;
    
    public GetResourcesQuery(Pageable pageable, String keyword, String resourceType) {
        this.pageable = pageable;
        this.keyword = keyword;
        this.resourceType = resourceType;
    }
    
    public Pageable getPageable() {
        return pageable;
    }
    
    public String getKeyword() {
        return keyword;
    }
    
    public String getResourceType() {
        return resourceType;
    }
}