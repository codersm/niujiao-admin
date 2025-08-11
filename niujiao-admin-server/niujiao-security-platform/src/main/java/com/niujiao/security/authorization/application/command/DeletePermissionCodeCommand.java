package com.niujiao.security.authorization.application.command;

/**
 * 删除权限码命令
 */
public class DeletePermissionCodeCommand {
    private final String code;
    
    public DeletePermissionCodeCommand(String code) {
        this.code = code;
    }
    
    public String getCode() {
        return code;
    }
}