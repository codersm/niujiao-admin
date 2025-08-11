package com.niujiao.security.iam.application.query;

import javax.validation.constraints.NotNull;

/**
 * 根据ID查询角色查询对象
 */
public class GetRoleByIdQuery {
    
    @NotNull(message = "角色ID不能为空")
    private Long roleId;
    
    public GetRoleByIdQuery() {}
    
    public GetRoleByIdQuery(Long roleId) {
        this.roleId = roleId;
    }
    
    // Getters and Setters
    public Long getRoleId() {
        return roleId;
    }
    
    public void setRoleId(Long roleId) {
        this.roleId = roleId;
    }
}