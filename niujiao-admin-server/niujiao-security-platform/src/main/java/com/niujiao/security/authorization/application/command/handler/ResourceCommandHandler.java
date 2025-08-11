package com.niujiao.security.authorization.application.command.handler;

import com.niujiao.security.authorization.application.command.*;
import com.niujiao.security.authorization.domain.repository.ResourceRepository;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import com.niujiao.security.authorization.domain.model.resource.Resource;

/**
 * 资源命令处理器
 */
@Component
@Transactional
public class ResourceCommandHandler {
    
    private final ResourceRepository resourceRepository;
    
    public ResourceCommandHandler(ResourceRepository resourceRepository) {
        this.resourceRepository = resourceRepository;
    }
    
    /**
     * 处理创建资源
     */
    public Long handle(CreateResourceCommand command) {
        Resource resource = new Resource();
        resourceRepository.save(resource);
        return resource.getId();
    }
    
    /**
     * 处理更新资源
     */
    public void handle(UpdateResourceCommand command) {
        Resource resource = resourceRepository.findById(command.getResourceId())
            .orElseThrow(() -> new IllegalArgumentException("资源不存在"));
        
        // resource.update(
        //     command.getResourceName(),
        //     command.getDescription(),
        //     command.getFields()
        // );
        
        resourceRepository.save(resource);
    }
    
    /**
     * 处理删除资源
     */
    public void handle(DeleteResourceCommand command) {
        Resource resource = resourceRepository.findById(command.getResourceId())
            .orElseThrow(() -> new IllegalArgumentException("资源不存在"));
        
        // if (!resource.canBeDeleted()) {
        //     throw new IllegalStateException("该资源不能被删除");
        // }
        resourceRepository.deleteById(resource.getId());
    }
    
    /**
     * 处理绑定资源到权限码
     */
    public void handle(BindResourceToPermissionCommand command) {
        Resource resource = resourceRepository.findByCode(command.getResourceCode())
            .orElseThrow(() -> new IllegalArgumentException("资源不存在"));
        
        // 实现绑定逻辑
        // resource.bindToPermission(command.getPermissionCode());
        resourceRepository.save(resource);
    }
    
    /**
     * 处理解绑资源与权限码
     */
    public void handle(UnbindResourceFromPermissionCommand command) {
        Resource resource = resourceRepository.findByCode(command.getResourceCode())
            .orElseThrow(() -> new IllegalArgumentException("资源不存在"));
        
        // 实现解绑逻辑
        // resource.unbindFromPermission(command.getPermissionCode());
        resourceRepository.save(resource);
    }
}