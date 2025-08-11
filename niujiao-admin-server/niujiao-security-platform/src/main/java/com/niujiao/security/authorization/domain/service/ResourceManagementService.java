package com.niujiao.security.authorization.domain.service;

import com.niujiao.security.authorization.domain.model.resource.Resource;
import com.niujiao.security.authorization.domain.model.resource.ResourceType;
import com.niujiao.security.authorization.domain.model.permission.PermissionCodeResource;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;

/**
 * ResourceManagementService Domain Service
 * Manages resource operations and their relationships with permission codes.
 * This service ensures that resources are properly linked to permissions.
 */
@Service
public class ResourceManagementService {
    
    /**
     * Create a new resource and optionally link it to a permission code
     */
    public Resource createResource(String resourceCode, String moduleCode, String name, 
                                 ResourceType resourceType, String description, Integer sort) {
        Resource resource = new Resource();
        resource.setResourceCode(resourceCode);
        resource.setModuleCode(moduleCode);
        resource.setName(name);
        resource.setResourceType(resourceType);
        resource.setDescription(description);
        resource.setSort(sort);
        
        return resource;
    }
    
    /**
     * Link a resource to a permission code
     */
    public PermissionCodeResource linkResourceToPermission(String resourceCode, String permissionCode) {
        PermissionCodeResource mapping = new PermissionCodeResource();
        mapping.setResourceCode(resourceCode);
        mapping.setPermissionCode(permissionCode);
        return mapping;
    }
    
    /**
     * Unlink a resource from a permission code
     */
    public void unlinkResourceFromPermission(String resourceCode, String permissionCode) {
        // This would typically involve removing the mapping from the repository
        // Implementation depends on the specific repository interface
    }
    
    /**
     * Get all resources for a specific permission code
     */
    public Set<String> getResourcesForPermission(String permissionCode, 
                                               Set<PermissionCodeResource> mappings) {
        Set<String> resourceCodes = new HashSet<>();
        
        for (PermissionCodeResource mapping : mappings) {
            if (permissionCode.equals(mapping.getPermissionCode())) {
                resourceCodes.add(mapping.getResourceCode());
            }
        }
        
        return resourceCodes;
    }
    
    /**
     * Get all permission codes for a specific resource
     */
    public Set<String> getPermissionsForResource(String resourceCode, 
                                               Set<PermissionCodeResource> mappings) {
        Set<String> permissionCodes = new HashSet<>();
        
        for (PermissionCodeResource mapping : mappings) {
            if (resourceCode.equals(mapping.getResourceCode())) {
                permissionCodes.add(mapping.getPermissionCode());
            }
        }
        
        return permissionCodes;
    }
    
    /**
     * Validate resource configuration
     */
    public boolean isValidResource(Resource resource) {
        return resource != null 
            && resource.getResourceCode() != null && !resource.getResourceCode().trim().isEmpty()
            && resource.getModuleCode() != null && !resource.getModuleCode().trim().isEmpty()
            && resource.getName() != null && !resource.getName().trim().isEmpty()
            && resource.getResourceType() != null;
    }
}
