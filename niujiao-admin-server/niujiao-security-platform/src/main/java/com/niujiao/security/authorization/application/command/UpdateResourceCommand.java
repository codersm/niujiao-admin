package com.niujiao.security.authorization.application.command;

import java.util.List;

/**
 * 更新资源命令
 */
public class UpdateResourceCommand {
    private final Long resourceId;
    private final String resourceName;
    private final String description;
    private final List<String> fields;
    
    public UpdateResourceCommand(Long resourceId, String resourceName, 
                               String description, List<String> fields) {
        this.resourceId = resourceId;
        this.resourceName = resourceName;
        this.description = description;
        this.fields = fields;
    }
    
    public Long getResourceId() {
        return resourceId;
    }
    
    public String getResourceName() {
        return resourceName;
    }
    
    public String getDescription() {
        return description;
    }
    
    public List<String> getFields() {
        return fields;
    }
}