package com.niujiao.security.authorization.application.query.repository;

import com.niujiao.security.authorization.application.dto.ResourceDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

/**
 * 资源查询仓储接口
 */
public interface ResourceQueryRepository {
    
    /**
     * 分页查询资源
     */
    Page<ResourceDTO> findResources(Pageable pageable, String keyword, String resourceType);
    
    /**
     * 根据资源代码查询资源
     */
    Optional<ResourceDTO> findByCode(String resourceCode);

	List<ResourceDTO> findByResourceType(String resourceType);

    List<ResourceDTO> findByPermissionCode(String permissionCode);
}