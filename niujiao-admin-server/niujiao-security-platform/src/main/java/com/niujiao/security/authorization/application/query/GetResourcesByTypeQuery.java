package com.niujiao.security.authorization.application.query;

/**
 * 根据资源类型查询资源列表查询对象
 */
public class GetResourcesByTypeQuery {
    private final String resourceType;
    
    public GetResourcesByTypeQuery(String resourceType) {
        this.resourceType = resourceType;
    }
    
    public String getResourceType() {
        return resourceType;
    }
}