package com.niujiao.security.authorization.application.query.handler;

import com.niujiao.security.authorization.application.dto.ResourceDTO;
import com.niujiao.security.authorization.application.query.GetResourceByCodeQuery;
import com.niujiao.security.authorization.application.query.GetResourcesByPermissionQuery;
import com.niujiao.security.authorization.application.query.GetResourcesByTypeQuery;
import com.niujiao.security.authorization.application.query.GetResourcesQuery;
import com.niujiao.security.authorization.application.query.repository.ResourceQueryRepository;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * 资源查询处理器
 */
@Component
@Transactional(readOnly = true)
public class ResourceQueryHandler {
    
    private final ResourceQueryRepository resourceQueryRepository;
    
    public ResourceQueryHandler(ResourceQueryRepository resourceQueryRepository) {
        this.resourceQueryRepository = resourceQueryRepository;
    }
    
    /**
     * 处理分页查询资源
     */
    public Page<ResourceDTO> handle(GetResourcesQuery query) {
        return resourceQueryRepository.findResources(
            query.getPageable(), 
            query.getKeyword(), 
            query.getResourceType()
        );
    }
    
    /**
     * 处理根据资源代码查询资源
     */
    public Optional<ResourceDTO> handle(GetResourceByCodeQuery query) {
        return resourceQueryRepository.findByCode(query.getResourceCode());
    }
    
    /**
     * 处理根据资源类型查询资源列表
     */
    public List<ResourceDTO> handle(GetResourcesByTypeQuery query) {
        return resourceQueryRepository.findByResourceType(query.getResourceType());
    }
    
    /**
     * 处理根据权限码查询关联的资源列表
     */
    public List<ResourceDTO> handle(GetResourcesByPermissionQuery query) {
        return resourceQueryRepository.findByPermissionCode(query.getPermissionCode());
    }
}