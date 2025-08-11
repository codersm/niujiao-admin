package com.niujiao.security.authorization.application.query;

/**
 * 根据权限代码查询资源查询对象
 */
public class GetResourcesByPermissionQuery {
    private final String permissionCode;
    
    public GetResourcesByPermissionQuery(String permissionCode) {
        this.permissionCode = permissionCode;
    }
    
    public String getPermissionCode() {
        return permissionCode;
    }
}