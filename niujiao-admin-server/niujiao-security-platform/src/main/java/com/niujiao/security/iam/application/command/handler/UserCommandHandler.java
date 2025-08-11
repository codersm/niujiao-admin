package com.niujiao.security.iam.application.command.handler;

import com.niujiao.security.iam.application.command.*;
import com.niujiao.security.iam.domain.model.user.User;
import com.niujiao.security.iam.domain.repository.UserRepository;
import com.niujiao.security.iam.domain.service.UserRoleManagementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

/**
 * 用户命令处理器
 */
@Component
@Transactional
public class UserCommandHandler {
    
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    
    @Autowired
    public UserCommandHandler(UserRepository userRepository,
                            UserRoleManagementService userRoleManagementService,
                            PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }
    
    /**
     * 处理创建用户命令
     */
    public Long handle(CreateUserCommand command) {
        // 检查用户名是否已存在
        if (userRepository.findByUsername(command.getUsername()).isPresent()) {
            throw new IllegalArgumentException("用户名已存在: " + command.getUsername());
        }
        
        // 加密密码
        String encodedPassword = passwordEncoder.encode(command.getPassword());
        
        // 创建用户聚合
        User user = new User(
            command.getUsername(),
            encodedPassword,
            command.getEmail(),
            command.getPhone()
        );
        
        // 保存用户
        userRepository.save(user);
        return user.getId();
    }
    
    /**
     * 处理更新用户命令
     */
    public void handle(UpdateUserCommand command) {
        User user = userRepository.findById(command.getUserId())
            .orElseThrow(() -> new IllegalArgumentException("用户不存在: " + command.getUserId()));
        
        // 更新用户信息
        // user.updateBasicInfo(
        //     command.getRealName(),
        //     command.getEmail(),
        //     command.getPhone(),
        //     command.getDescription()
        // );
        
        userRepository.save(user);
    }
    
    /**
     * 处理分配角色命令
     */
    public void handle(AssignRoleCommand command) {
        // userRoleManagementService.assignRole(
        //     command.getUserId(),
        //     command.getRoleId(),
        //     command.getStartTime(),
        //     command.getEndTime()
        // );
    }
    
    /**
     * 处理移除角色命令
     */
    public void handle(RemoveRoleCommand command) {
        // userRoleManagementService.removeRole(
        //     command.getUserId(),
        //     command.getRoleId()
        // );
    }
    
    /**
     * 处理启用/禁用用户命令
     */
    public void handle(ToggleUserStatusCommand command) {
        User user = userRepository.findById(command.getUserId())
            .orElseThrow(() -> new IllegalArgumentException("用户不存在: " + command.getUserId()));
        
        if (command.isEnabled()) {
            user.enable();
        } else {
            user.disable();
        }
        
        userRepository.save(user);
    }
    
    /**
     * 处理删除用户命令
     */
    public void handle(DeleteUserCommand command) {
        User user = userRepository.findById(command.getUserId())
            .orElseThrow(() -> new IllegalArgumentException("用户不存在: " + command.getUserId()));
        
        // 检查用户是否可以被删除（例如：不能删除系统用户）
        if (!user.canBeDeleted()) {
            throw new IllegalStateException("该用户不能被删除");
        }
        userRepository.deleteById(user.getId());
    }
}