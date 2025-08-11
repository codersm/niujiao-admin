package com.niujiao.security.authorization.domain.model.resource;

/**
 * ResourceType Enum
 * Defines the types of resources that can be controlled by the permission system.
 * This enum is part of the Resource aggregate.
 */
public enum ResourceType {
    
    /**
     * Menu resource - represents navigation menu items
     */
    MENU("MENU", "菜单"),
    
    /**
     * API resource - represents backend API endpoints
     */
    API("API", "接口"),
    
    /**
     * Button resource - represents UI buttons and action elements
     */
    BUTTON("BUTTON", "按钮"),
    
    /**
     * UI Block resource - represents UI blocks and sections
     */
    UI_BLOCK("UI_BLOCK", "UI区块");
    
    private final String code;
    private final String description;
    
    ResourceType(String code, String description) {
        this.code = code;
        this.description = description;
    }
    
    public String getCode() {
        return code;
    }
    
    public String getDescription() {
        return description;
    }
    
    /**
     * Get ResourceType by code
     */
    public static ResourceType fromCode(String code) {
        if (code == null) {
            return null;
        }
        
        for (ResourceType type : values()) {
            if (type.code.equals(code)) {
                return type;
            }
        }
        return null;
    }
    
    /**
     * Check if the given code is valid
     */
    public static boolean isValidCode(String code) {
        return fromCode(code) != null;
    }
    
    @Override
    public String toString() {
        return code;
    }
}
