package com.niujiao.security.authorization.application.query;

/**
 * 根据模块获取权限码查询
 */
public class GetPermissionCodesByModuleQuery {
    private final String moduleCode;
    
    public GetPermissionCodesByModuleQuery(String moduleCode) {
        this.moduleCode = moduleCode;
    }
    
    public String getModuleCode() {
        return moduleCode;
    }
}