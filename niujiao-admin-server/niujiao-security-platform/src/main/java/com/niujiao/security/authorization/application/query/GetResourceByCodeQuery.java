package com.niujiao.security.authorization.application.query;

/**
 * 根据资源代码查询资源查询对象
 */
public class GetResourceByCodeQuery {
    private final String resourceCode;
    
    public GetResourceByCodeQuery(String resourceCode) {
        this.resourceCode = resourceCode;
    }
    
    public String getResourceCode() {
        return resourceCode;
    }
}