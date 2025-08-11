package com.niujiao.security.iam.web.controller;

import com.niujiao.security.iam.application.command.*;
import com.niujiao.security.iam.application.command.handler.RoleCommandHandler;
import com.niujiao.security.iam.application.query.*;
import com.niujiao.security.iam.application.query.handler.RoleQueryHandler;
import com.niujiao.security.iam.application.dto.RoleDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

/**
 * 角色管理控制器
 * 提供角色管理相关的REST API接口
 * 符合CQRS架构，严格分离命令和查询操作
 */
@RestController
@RequestMapping("/api/v1/roles")
@CrossOrigin(origins = "*")
public class RoleController {
    
    private final RoleCommandHandler commandHandler;
    private final RoleQueryHandler queryHandler;
    
    public RoleController(RoleCommandHandler commandHandler, RoleQueryHandler queryHandler) {
        this.commandHandler = commandHandler;
        this.queryHandler = queryHandler;
    }
    
    // ========== 命令操作（写操作） ==========
    
    /**
     * 创建角色
     */
    @PostMapping
    public ResponseEntity<Long> createRole(@RequestBody CreateRoleCommand command) {
        Long roleId = commandHandler.handle(command);
        return ResponseEntity.ok(roleId);
    }
    
    /**
     * 更新角色
     */
    @PutMapping("/{id}")
    public ResponseEntity<Void> updateRole(@PathVariable Long id, @RequestBody UpdateRoleCommand command) {
        command.setRoleId(id);
        commandHandler.handle(command);
        return ResponseEntity.ok().build();
    }
    
    /**
     * 删除角色
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRole(@PathVariable Long id) {
        DeleteRoleCommand command = new DeleteRoleCommand(id);
        commandHandler.handle(command);
        return ResponseEntity.noContent().build();
    }
    
    // ========== 查询操作（读操作） ==========
    
    /**
     * 查询所有角色
     */
    @GetMapping
    public ResponseEntity<List<RoleDTO>> getAllRoles() {
        GetRolesQuery query = new GetRolesQuery();
        List<RoleDTO> roles = queryHandler.handle(query);
        return ResponseEntity.ok(roles);
    }
    
    /**
     * 根据ID查询角色
     */
    @GetMapping("/{id}")
    public ResponseEntity<RoleDTO> getRoleById(@PathVariable Long id) {
        GetRoleByIdQuery query = new GetRoleByIdQuery(id);
        Optional<RoleDTO> role = queryHandler.handle(query);
        return role.map(ResponseEntity::ok)
                  .orElse(ResponseEntity.notFound().build());
    }
    
    /**
     * 根据编码查询角色
     */
    @GetMapping("/code/{code}")
    public ResponseEntity<RoleDTO> getRoleByCode(@PathVariable String code) {
        GetRoleByCodeQuery query = new GetRoleByCodeQuery(code);
        Optional<RoleDTO> role = queryHandler.handle(query);
        return role.map(ResponseEntity::ok)
                  .orElse(ResponseEntity.notFound().build());
    }
}
