package com.niujiao.security.authorization.domain.repository;

import com.niujiao.security.authorization.domain.model.resource.Resource;
import java.util.List;
import java.util.Optional;
import java.util.Set;

/**
 * Repository interface for Resource aggregate
 */
public interface ResourceRepository {
    
    /**
     * Save a resource
     */
    Resource save(Resource resource);
    
    /**
     * Find resource by resource code
     */
    Optional<Resource> findByResourceCode(String resourceCode);
    
    /**
     * Find resource by ID
     */
    Optional<Resource> findById(Long id);
    
    /**
     * Find all resources by module
     */
    List<Resource> findByModuleCode(String moduleCode);
    
    /**
     * Find all resources by type
     */
    List<Resource> findByResourceType(String resourceType);
    
    /**
     * Find all resources
     */
    List<Resource> findAll();
    
    /**
     * Delete resource by resource code
     */
    void deleteByResourceCode(String resourceCode);
    
    /**
     * Check if resource exists
     */
    boolean existsByResourceCode(String resourceCode);
    
    /**
     * Find resources by permission code
     */
    List<Resource> findByPermissionCode(String permissionCode);
    
    /**
     * Find resources by parent code
     */
    List<Resource> findByParentCode(String parentCode);
    
    /**
     * Find root resources (no parent)
     */
    List<Resource> findRootResources();
    
    /**
     * Find all resource codes by permission code
     */
    Set<String> findResourceCodesByPermissionCode(String permissionCode);


    void deleteById(Long id);

    Optional<Resource> findByCode(String resourceCode);
}