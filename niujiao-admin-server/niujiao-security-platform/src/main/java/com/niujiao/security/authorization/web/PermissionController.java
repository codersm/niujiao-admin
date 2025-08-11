package com.niujiao.security.authorization.web;

import com.niujiao.security.authorization.application.command.*;
import com.niujiao.security.authorization.application.command.handler.PermissionCommandHandler;
import com.niujiao.security.authorization.application.query.*;
import com.niujiao.security.authorization.application.query.handler.PermissionQueryHandler;
import com.niujiao.security.authorization.web.dto.PermissionCodeResponse;
import com.niujiao.security.authorization.web.dto.PermissionTreeResponse;
import com.niujiao.security.authorization.web.dto.UserPermissionResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

/**
 * PermissionController
 * REST API endpoints for permission management operations.
 * 符合CQRS架构，严格分离命令和查询操作
 */
@RestController
@RequestMapping("/api/v1/permissions")
@CrossOrigin(origins = "*")
public class PermissionController {
    
    private final PermissionCommandHandler commandHandler;
    private final PermissionQueryHandler queryHandler;
    
    public PermissionController(PermissionCommandHandler commandHandler,
                              PermissionQueryHandler queryHandler) {
        this.commandHandler = commandHandler;
        this.queryHandler = queryHandler;
    }
    
    // ========== 命令操作（写操作） ==========
    
    /**
     * 创建权限码
     */
    @PostMapping
    public ResponseEntity<Void> createPermissionCode(@RequestBody CreatePermissionCodeCommand command) {
        commandHandler.handle(command);
        return ResponseEntity.ok().build();
    }
    
    /**
     * 更新权限码
     */
    @PutMapping("/{code}")
    public ResponseEntity<Void> updatePermissionCode(
            @PathVariable String code, 
            @RequestBody UpdatePermissionCodeCommand command) {
        // 确保路径参数和请求体中的code一致
        command.setCode(code);
        commandHandler.handle(command);
        return ResponseEntity.ok().build();
    }
    
    /**
     * 删除权限码
     */
    @DeleteMapping("/{code}")
    public ResponseEntity<Void> deletePermissionCode(@PathVariable String code) {
        DeletePermissionCodeCommand command = new DeletePermissionCodeCommand(code);
        commandHandler.handle(command);
        return ResponseEntity.ok().build();
    }
    
    /**
     * 授予权限
     */
    @PostMapping("/grant")
    public ResponseEntity<Void> grantPermission(@RequestBody GrantPermissionCommand command) {
        commandHandler.handle(command);
        return ResponseEntity.ok().build();
    }
    
    /**
     * 撤销权限
     */
    @PostMapping("/revoke")
    public ResponseEntity<Void> revokePermission(@RequestBody RevokePermissionCommand command) {
        commandHandler.handle(command);
        return ResponseEntity.ok().build();
    }
    
    // ========== 查询操作（读操作） ==========
    
    /**
     * 根据编码获取权限码
     */
    @GetMapping("/{code}")
    public ResponseEntity<PermissionCodeResponse> getPermissionCode(@PathVariable String code) {
        GetPermissionCodeQuery query = new GetPermissionCodeQuery(code);
        Optional<PermissionCodeResponse> response = queryHandler.handle(query);
        
        return response.map(ResponseEntity::ok)
                      .orElse(ResponseEntity.notFound().build());
    }
    
    /**
     * 根据模块获取权限码列表
     */
    @GetMapping("/module/{moduleCode}")
    public ResponseEntity<List<PermissionCodeResponse>> getPermissionCodesByModule(@PathVariable String moduleCode) {
        GetPermissionCodesByModuleQuery query = new GetPermissionCodesByModuleQuery(moduleCode);
        List<PermissionCodeResponse> response = queryHandler.handle(query);
        return ResponseEntity.ok(response);
    }
    
    /**
     * 获取权限树结构
     */
    @GetMapping("/tree")
    public ResponseEntity<PermissionTreeResponse> getPermissionTree() {
        GetPermissionTreeQuery query = new GetPermissionTreeQuery();
        PermissionTreeResponse response = queryHandler.handle(query);
        return ResponseEntity.ok(response);
    }
    
    /**
     * 获取用户权限
     */
    @GetMapping("/user/{userId}")
    public ResponseEntity<UserPermissionResponse> getUserPermissions(@PathVariable Long userId) {
        GetUserPermissionsQuery query = new GetUserPermissionsQuery(userId);
        UserPermissionResponse response = queryHandler.handle(query);
        return ResponseEntity.ok(response);
    }
    
    /**
     * 检查用户权限
     */
    @GetMapping("/check")
    public ResponseEntity<Boolean> hasPermission(
            @RequestParam Long userId, 
            @RequestParam String permissionCode, 
            @RequestParam String resourceCode) {
        HasPermissionQuery query = new HasPermissionQuery(userId, permissionCode, resourceCode);
        Boolean hasPermission = queryHandler.handle(query);
        return ResponseEntity.ok(hasPermission);
    }
    
    /**
     * 获取用户数据权限规则
     */
    @GetMapping("/user/{userId}/data-rules/{resourceCode}")
    public ResponseEntity<List<String>> getUserDataPermissionRules(
            @PathVariable Long userId, 
            @PathVariable String resourceCode) {
        GetUserDataPermissionRulesQuery query = new GetUserDataPermissionRulesQuery(userId, resourceCode);
        List<String> rules = queryHandler.handle(query);
        return ResponseEntity.ok(rules);
    }
    
    /**
     * 获取用户允许的字段
     */
    @GetMapping("/user/{userId}/allowed-fields/{resourceCode}")
    public ResponseEntity<List<String>> getUserAllowedFields(
            @PathVariable Long userId, 
            @PathVariable String resourceCode) {
        GetUserAllowedFieldsQuery query = new GetUserAllowedFieldsQuery(userId, resourceCode);
        List<String> fields = queryHandler.handle(query);
        return ResponseEntity.ok(fields);
    }
}
