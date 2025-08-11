package com.niujiao.security.iam.web.controller;

import com.niujiao.security.iam.application.command.*;
import com.niujiao.security.iam.application.command.handler.UserCommandHandler;
import com.niujiao.security.iam.application.query.*;
import com.niujiao.security.iam.application.query.handler.UserQueryHandler;
import com.niujiao.security.iam.application.dto.UserDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

/**
 * 用户管理控制器
 * 提供用户管理相关的REST API接口
 * 符合CQRS架构，严格分离命令和查询操作
 */
@RestController
@RequestMapping("/api/v1/users")
@CrossOrigin(origins = "*")
public class UserController {
    
    private final UserCommandHandler commandHandler;
    private final UserQueryHandler queryHandler;
    
    @Autowired
    public UserController(UserCommandHandler commandHandler, UserQueryHandler queryHandler) {
        this.commandHandler = commandHandler;
        this.queryHandler = queryHandler;
    }
    
    // ========== 命令操作（写操作） ==========
    
    /**
     * 创建用户
     */
    @PostMapping
    public ResponseEntity<Long> createUser(@RequestBody CreateUserCommand command) {
        Long userId = commandHandler.handle(command);
        return ResponseEntity.ok(userId);
    }
    
    /**
     * 更新用户信息
     */
    @PutMapping("/{id}")
    public ResponseEntity<Void> updateUser(@PathVariable Long id, @RequestBody UpdateUserCommand command) {
        command.setUserId(id);
        commandHandler.handle(command);
        return ResponseEntity.ok().build();
    }
    
    /**
     * 删除用户
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        DeleteUserCommand command = new DeleteUserCommand(id);
        commandHandler.handle(command);
        return ResponseEntity.noContent().build();
    }
    
    /**
     * 分配角色给用户
     */
    @PostMapping("/{userId}/roles/{roleId}")
    public ResponseEntity<Void> assignRole(@RequestBody AssignRoleCommand command) {
        commandHandler.handle(command);
        return ResponseEntity.ok().build();
    }
    
    /**
     * 移除用户角色
     */
    @DeleteMapping("/{userId}/roles/{roleId}")
    public ResponseEntity<Void> removeRole(@PathVariable Long userId, @PathVariable Long roleId) {
        RemoveRoleCommand command = new RemoveRoleCommand(userId, roleId);
        commandHandler.handle(command);
        return ResponseEntity.ok().build();
    }
    
    /**
     * 切换用户状态
     */
    @PatchMapping("/{id}/status")
    public ResponseEntity<Void> toggleUserStatus(@RequestBody ToggleUserStatusCommand command) {
        commandHandler.handle(command);
        return ResponseEntity.ok().build();
    }
    
    // ========== 查询操作（读操作） ==========
    
    /**
     * 分页查询用户列表
     */
    @GetMapping
    public ResponseEntity<Page<UserDTO>> getUsers(Pageable pageable,
                                                  @RequestParam(required = false) String keyword) {
        GetUsersQuery query = new GetUsersQuery(pageable, keyword);
        Page<UserDTO> users = queryHandler.handle(query);
        return ResponseEntity.ok(users);
    }
    
    /**
     * 根据ID查询用户
     */
    @GetMapping("/{id}")
    public ResponseEntity<UserDTO> getUserById(@PathVariable Long id) {
        GetUserByIdQuery query = new GetUserByIdQuery(id);
        Optional<UserDTO> user = queryHandler.handle(query);
        return user.map(ResponseEntity::ok)
                  .orElse(ResponseEntity.notFound().build());
    }
    
    /**
     * 根据用户名查询用户
     */
    @GetMapping("/username/{username}")
    public ResponseEntity<UserDTO> getUserByUsername(@PathVariable String username) {
        GetUserByUsernameQuery query = new GetUserByUsernameQuery(username);
        Optional<UserDTO> user = queryHandler.handle(query);
        return user.map(ResponseEntity::ok)
                  .orElse(ResponseEntity.notFound().build());
    }
    
    /**
     * 查询用户的角色列表
     */
    @GetMapping("/{userId}/roles")
    public ResponseEntity<List<String>> getUserRoles(@PathVariable Long userId) {
        GetUserRolesQuery query = new GetUserRolesQuery(userId);
        List<String> roles = queryHandler.handle(query);
        return ResponseEntity.ok(roles);
    }
}