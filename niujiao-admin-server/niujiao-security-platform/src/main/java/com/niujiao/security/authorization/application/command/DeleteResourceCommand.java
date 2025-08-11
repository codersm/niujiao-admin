package com.niujiao.security.authorization.application.command;

/**
 * 删除资源命令
 */
public class DeleteResourceCommand {
    private final Long resourceId;
    
    public DeleteResourceCommand(Long resourceId) {
        this.resourceId = resourceId;
    }
    
    public Long getResourceId() {
        return resourceId;
    }
}