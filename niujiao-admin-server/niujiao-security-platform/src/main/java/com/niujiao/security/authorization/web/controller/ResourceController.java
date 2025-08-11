package com.niujiao.security.authorization.web.controller;

import com.niujiao.security.authorization.application.command.*;
import com.niujiao.security.authorization.application.command.handler.ResourceCommandHandler;
import com.niujiao.security.authorization.application.query.*;
import com.niujiao.security.authorization.application.query.handler.ResourceQueryHandler;
import com.niujiao.security.authorization.application.dto.ResourceDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

/**
 * 资源管理控制器
 * 提供资源管理相关的REST API接口
 * 符合CQRS架构，严格分离命令和查询操作
 */
@RestController
@RequestMapping("/api/v1/resources")
@CrossOrigin(origins = "*")
public class ResourceController {
    
    private final ResourceCommandHandler commandHandler;
    private final ResourceQueryHandler queryHandler;
    
    public ResourceController(ResourceCommandHandler commandHandler, ResourceQueryHandler queryHandler) {
        this.commandHandler = commandHandler;
        this.queryHandler = queryHandler;
    }
    
    // ========== 命令操作（写操作） ==========
    
    /**
     * 创建资源
     */
    @PostMapping
    public ResponseEntity<Void> createResource(@RequestBody CreateResourceCommand command) {
        commandHandler.handle(command);
        return ResponseEntity.ok().build();
    }
    
    /**
     * 更新资源
     */
    @PutMapping("/update")
    public ResponseEntity<Void> updateResource(@RequestBody UpdateResourceCommand command) {
        commandHandler.handle(command);
        return ResponseEntity.ok().build();
    }
    
    /**
     * 删除资源
     */
    @DeleteMapping("/delete")
    public ResponseEntity<Void> deleteResource(@RequestBody DeleteResourceCommand command) {
        commandHandler.handle(command);
        return ResponseEntity.noContent().build();
    }
    
    /**
     * 绑定资源到权限码
     */
    @PostMapping("/{resourceCode}/permissions/{permissionCode}")
    public ResponseEntity<Void> bindResourceToPermission(@PathVariable String resourceCode, 
                                                         @PathVariable String permissionCode) {
        BindResourceToPermissionCommand command = new BindResourceToPermissionCommand(resourceCode, permissionCode);
        commandHandler.handle(command);
        return ResponseEntity.ok().build();
    }
    
    /**
     * 解绑资源与权限码
     */
    @DeleteMapping("/{resourceCode}/permissions/{permissionCode}")
    public ResponseEntity<Void> unbindResourceFromPermission(@PathVariable String resourceCode, 
                                                            @PathVariable String permissionCode) {
        UnbindResourceFromPermissionCommand command = new UnbindResourceFromPermissionCommand(resourceCode, permissionCode);
        commandHandler.handle(command);
        return ResponseEntity.ok().build();
    }
    
    // ========== 查询操作（读操作） ==========
    
    /**
     * 分页查询资源列表
     */
    @GetMapping
    public ResponseEntity<Page<ResourceDTO>> getResources(Pageable pageable,
                                                         @RequestParam(required = false) String resourceType,
                                                         @RequestParam(required = false) String keyword) {
        GetResourcesQuery query = new GetResourcesQuery(pageable, resourceType, keyword);
        Page<ResourceDTO> resources = queryHandler.handle(query);
        return ResponseEntity.ok(resources);
    }
    
    /**
     * 根据资源码查询资源
     */
    @GetMapping("/{code}")
    public ResponseEntity<ResourceDTO> getResourceByCode(@PathVariable String code) {
        GetResourceByCodeQuery query = new GetResourceByCodeQuery(code);
        Optional<ResourceDTO> resource = queryHandler.handle(query);
        return resource.map(ResponseEntity::ok)
                      .orElse(ResponseEntity.notFound().build());
    }
    
    /**
     * 根据资源类型查询资源列表
     */
    @GetMapping("/type/{resourceType}")
    public ResponseEntity<List<ResourceDTO>> getResourcesByType(@PathVariable String resourceType) {
        GetResourcesByTypeQuery query = new GetResourcesByTypeQuery(resourceType);
        List<ResourceDTO> resources = queryHandler.handle(query);
        return ResponseEntity.ok(resources);
    }
    
    /**
     * 根据权限码查询关联的资源列表
     */
    @GetMapping("/permission/{permissionCode}")
    public ResponseEntity<List<ResourceDTO>> getResourcesByPermission(@PathVariable String permissionCode) {
        GetResourcesByPermissionQuery query = new GetResourcesByPermissionQuery(permissionCode);
        List<ResourceDTO> resources = queryHandler.handle(query);
        return ResponseEntity.ok(resources);
    }
}