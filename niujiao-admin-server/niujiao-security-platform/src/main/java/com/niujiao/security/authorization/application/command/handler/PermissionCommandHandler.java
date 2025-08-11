package com.niujiao.security.authorization.application.command.handler;

import com.niujiao.security.authorization.application.command.*;
import com.niujiao.security.authorization.domain.exception.PermissionCodeNotFoundException;
import com.niujiao.security.authorization.domain.exception.PermissionGrantNotAllowedException;
import com.niujiao.security.authorization.domain.exception.PermissionRevokeNotAllowedException;
import com.niujiao.security.authorization.domain.exception.PermissionUpdateNotAllowedException;
import com.niujiao.security.authorization.domain.model.permission.PermissionCode;
import com.niujiao.security.authorization.domain.repository.PermissionCodeRepository;
import com.niujiao.security.authorization.domain.service.PermissionDomainService;
import com.niujiao.security.iam.domain.exception.RoleNotFoundException;
import com.niujiao.security.iam.domain.model.role.Role;
import com.niujiao.security.iam.domain.repository.RoleRepository;

import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

/**
 * 权限命令处理器
 * 符合CQRS架构，专门处理写操作
 */
@Component
public class PermissionCommandHandler {
    
    private final PermissionCodeRepository permissionCodeRepository;
    private final RoleRepository roleRepository;
    private final PermissionDomainService permissionDomainService;
    
    public PermissionCommandHandler(
            PermissionCodeRepository permissionCodeRepository,
            RoleRepository roleRepository,
            PermissionDomainService permissionDomainService) {
        this.permissionCodeRepository = permissionCodeRepository;
        this.roleRepository = roleRepository;
        this.permissionDomainService = permissionDomainService;
    }
    
    /**
     * 处理创建权限码命令
     */
    public void handle(CreatePermissionCodeCommand command) {
        PermissionCode permissionCode = new PermissionCode();
        permissionCodeRepository.save(permissionCode);
    }
    
    /**
     * 处理更新权限码命令
     */
    @Transactional
    public void handle(UpdatePermissionCodeCommand command) {
        // 1. 应用服务负责数据获取
        PermissionCode permissionCode = permissionCodeRepository.findByCode(command.getCode())
                .orElseThrow(() -> new PermissionCodeNotFoundException(command.getCode()));
        
        // 2. 领域服务负责业务规则验证
        if (!permissionDomainService.canUpdatePermissionCode(permissionCode.getCode(), command.getCode())) {
            throw new PermissionUpdateNotAllowedException("权限码更新不符合业务规则");
        }
        
        // 3. 聚合根负责状态变更
        permissionCode.setCode(command.getCode());
        permissionCode.updateName(command.getName());
        permissionCode.updateDescription(command.getDescription());
        
        // 4. 应用服务负责持久化
        permissionCodeRepository.save(permissionCode);
    }
    
    @Transactional
    public void handle(GrantPermissionCommand command) {
        // 1. 应用服务负责数据获取
        Role role = roleRepository.findById(command.getRoleId())
                .orElseThrow(() -> new RoleNotFoundException(command.getRoleId()));
        
        // 2. 领域服务负责业务规则验证
        if (!permissionDomainService.canGrantPermission(
                command.getRoleId(), 
                command.getPermissionCode(), 
                command.getResourceCode())) {
            throw new PermissionGrantNotAllowedException("权限授予不符合业务规则");
        }
    
        // 3. 聚合根负责状态变更
        
        // 4. 应用服务负责持久化
        roleRepository.save(role);
    }
    
    @Transactional
    public void handle(RevokePermissionCommand command) {
        // 1. 应用服务负责数据获取
        Role role = roleRepository.findById(command.getRoleId())
                .orElseThrow(() -> new RoleNotFoundException(command.getRoleId()));
        
        // 获取PermissionCode领域对象
        PermissionCode permissionCode = permissionCodeRepository.findByCode(command.getPermissionCode())
                .orElseThrow(() -> new PermissionCodeNotFoundException(command.getPermissionCode()));
        
        // 2. 领域服务负责业务规则验证
        if (!permissionDomainService.canRevokePermission(
                command.getRoleId(), 
                command.getPermissionCode(), 
                command.getResourceCode())) {
            throw new PermissionRevokeNotAllowedException("权限撤销不符合业务规则");
        }
        
        // 3. 聚合根负责状态变更
        if (command.getResourceCode() != null) {
            // 需要创建ResourceCode对象
            // ResourceCode resourceCode = new ResourceCode(command.getResourceCode());
            // role.revokePermission(permissionCode, resourceCode);
        } else {
            // role.revokePermission(permissionCode);
        }
        
        // 4. 应用服务负责持久化
        roleRepository.save(role);
    }
    
    /**
     * 处理删除权限码命令
     */
    public void handle(DeletePermissionCodeCommand command) {
        permissionCodeRepository.deleteByCode(command.getCode());
    }
}