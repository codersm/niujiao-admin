package com.niujiao.security.authorization.domain.model.permission;

/**
 * PermissionType Enum
 * Defines the types of permissions that can be granted.
 * This enum is part of the Permission aggregate.
 */
public enum PermissionType {
    
    /**
     * Function permission - represents functional capabilities
     */
    FUNCTION("FUNCTION", "功能权限"),
    
    /**
     * Data permission - represents data access control
     */
    DATA("DATA", "数据权限"),
    
    /**
     * Field permission - represents field-level access control
     */
    FIELD("FIELD", "字段权限");
    
    private final String code;
    private final String description;
    
    PermissionType(String code, String description) {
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
     * Get PermissionType by code
     */
    public static PermissionType fromCode(String code) {
        if (code == null) {
            return null;
        }
        
        for (PermissionType type : values()) {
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
