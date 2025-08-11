package com.niujiao.security.authorization.application.command;

import java.util.List;

/**
 * 创建资源命令
 */
public class CreateResourceCommand {
    private final String resourceName;
    private final String resourceCode;
    private final String resourceType;
    private final String description;
    private final List<String> fields;
    
    public CreateResourceCommand(String resourceName, String resourceCode, 
                               String resourceType, String description, List<String> fields) {
        this.resourceName = resourceName;
        this.resourceCode = resourceCode;
        this.resourceType = resourceType;
        this.description = description;
        this.fields = fields;
    }
    
    public String getResourceName() {
        return resourceName;
    }
    
    public String getResourceCode() {
        return resourceCode;
    }
    
    public String getResourceType() {
        return resourceType;
    }
    
    public String getDescription() {
        return description;
    }
    
    public List<String> getFields() {
        return fields;
    }
}