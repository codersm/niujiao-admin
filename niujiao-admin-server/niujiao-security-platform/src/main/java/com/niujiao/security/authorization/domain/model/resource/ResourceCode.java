package com.niujiao.security.authorization.domain.model.resource;

import java.util.Objects;

/**
 * ResourceCode Value Object
 * Represents the unique identifier for a resource in the permission system.
 * This is a value object that encapsulates resource identification.
 */
public class ResourceCode {
    
    private final String code;
    
    // Constructors
    public ResourceCode(String code) {
        if (code == null || code.trim().isEmpty()) {
            throw new IllegalArgumentException("Resource code cannot be null or empty");
        }
        this.code = code.trim();
    }
    
    // Getters
    public String getCode() {
        return code;
    }
    
    // Business methods
    public boolean isValid() {
        return code != null && !code.trim().isEmpty();
    }
    
    public boolean equals(String otherCode) {
        return Objects.equals(this.code, otherCode);
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ResourceCode that = (ResourceCode) o;
        return Objects.equals(code, that.code);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(code);
    }
    
    @Override
    public String toString() {
        return code;
    }
}
