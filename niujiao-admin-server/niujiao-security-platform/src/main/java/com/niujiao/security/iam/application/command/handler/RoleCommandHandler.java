package com.niujiao.security.iam.application.command.handler;

import com.niujiao.security.iam.application.command.CreateRoleCommand;
import com.niujiao.security.iam.application.command.UpdateRoleCommand;
import com.niujiao.security.iam.application.command.DeleteRoleCommand;
import com.niujiao.security.iam.domain.model.role.Role;
import com.niujiao.security.iam.domain.repository.RoleRepository;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

/**
 * 角色命令处理器
 * 负责处理角色相关的写操作
 */
@Component
public class RoleCommandHandler {
    
    private final RoleRepository roleRepository;
    
    public RoleCommandHandler(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }
    
    /**
     * 处理创建角色命令
     */
    @Transactional
    public Long handle(CreateRoleCommand command) {
        // 检查角色编码是否已存在
        if (roleRepository.existsByCode(command.getCode())) {
            throw new IllegalArgumentException("角色编码已存在: " + command.getCode());
        }
        
        // 创建角色领域对象 - 注意参数顺序：name, code, description
        Role role = new Role(
            command.getName(),
            command.getCode(), 
            command.getDescription()
        );
        
        // 设置启用状态
        if (command.getEnabled() != null && !command.getEnabled()) {
            role.disable();
        }
        
        // 保存角色
        Role savedRole = roleRepository.save(role);
        return savedRole.getId();
    }
    
    /**
     * 处理更新角色命令
     */
    @Transactional
    public void handle(UpdateRoleCommand command) {
        Role role = roleRepository.findById(command.getRoleId())
            .orElseThrow(() -> new IllegalArgumentException("角色不存在: " + command.getRoleId()));
        
        // 更新角色信息
        if (command.getName() != null) {
            role.setName(command.getName());
        }
        if (command.getDescription() != null) {
            role.setDescription(command.getDescription());
        }
        if (command.getEnabled() != null) {
            if (command.getEnabled()) {
                role.enable();
            } else {
                role.disable();
            }
        }
        
        roleRepository.save(role);
    }
    
    /**
     * 处理删除角色命令
     */
    @Transactional
    public void handle(DeleteRoleCommand command) {
        Role role = roleRepository.findById(command.getRoleId())
            .orElseThrow(() -> new IllegalArgumentException("角色不存在: " + command.getRoleId()));
        
        // 检查是否可以删除
        if (!role.canBeDeleted()) {
            throw new IllegalArgumentException("系统角色不能删除: " + role.getCode());
        }
        
        roleRepository.deleteById(command.getRoleId());
    }
}