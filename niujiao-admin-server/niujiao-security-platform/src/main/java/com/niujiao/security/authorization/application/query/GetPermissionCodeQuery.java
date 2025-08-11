package com.niujiao.security.authorization.application.query;

/**
 * 获取权限码查询
 */
public class GetPermissionCodeQuery {
    private final String code;
    
    public GetPermissionCodeQuery(String code) {
        this.code = code;
    }
    
    public String getCode() {
        return code;
    }
}