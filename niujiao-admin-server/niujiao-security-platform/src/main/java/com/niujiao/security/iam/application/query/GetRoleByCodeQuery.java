package com.niujiao.security.iam.application.query;

import javax.validation.constraints.NotBlank;

/**
 * 根据编码查询角色查询对象
 */
public class GetRoleByCodeQuery {
    
    @NotBlank(message = "角色编码不能为空")
    private String code;
    
    public GetRoleByCodeQuery() {}
    
    public GetRoleByCodeQuery(String code) {
        this.code = code;
    }
    
    // Getters and Setters
    public String getCode() {
        return code;
    }
    
    public void setCode(String code) {
        this.code = code;
    }
}