package com.niujiao.security.iam.application.command;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

/**
 * 创建角色命令
 */
public class CreateRoleCommand {
    
    @NotBlank(message = "角色编码不能为空")
    @Size(max = 50, message = "角色编码长度不能超过50个字符")
    private String code;
    
    @NotBlank(message = "角色名称不能为空")
    @Size(max = 100, message = "角色名称长度不能超过100个字符")
    private String name;
    
    @Size(max = 500, message = "角色描述长度不能超过500个字符")
    private String description;
    
    private Boolean enabled = true;
    
    public CreateRoleCommand() {}
    
    public CreateRoleCommand(String code, String name, String description, Boolean enabled) {
        this.code = code;
        this.name = name;
        this.description = description;
        this.enabled = enabled;
    }
    
    // Getters and Setters
    public String getCode() {
        return code;
    }
    
    public void setCode(String code) {
        this.code = code;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public Boolean getEnabled() {
        return enabled;
    }
    
    public void setEnabled(Boolean enabled) {
        this.enabled = enabled;
    }
}