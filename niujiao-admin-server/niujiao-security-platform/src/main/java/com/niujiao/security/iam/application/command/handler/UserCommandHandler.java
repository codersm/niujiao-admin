package com.niujiao.security.iam.application.command.handler;

import com.niujiao.security.iam.application.command.*;
import com.niujiao.security.iam.domain.exception.UserBusinessException;
import com.niujiao.security.iam.domain.model.role.Role;
import com.niujiao.security.iam.domain.model.user.User;
import com.niujiao.security.iam.domain.model.user.UserRole;
import com.niujiao.security.iam.domain.repository.RoleRepository;
import com.niujiao.security.iam.domain.repository.UserRepository;
import com.niujiao.security.iam.domain.repository.UserRoleRepository;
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
    private final RoleRepository roleRepository;
    private final UserRoleRepository userRoleRepository;
    private final PasswordEncoder passwordEncoder;
    
    public UserCommandHandler(
            UserRepository userRepository,
            RoleRepository roleRepository,
            UserRoleRepository userRoleRepository,
            PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.userRoleRepository = userRoleRepository;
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
        
        // 检查邮箱是否已存在（如果提供了邮箱）
        if (command.getEmail() != null && !command.getEmail().trim().isEmpty()) {
            if (userRepository.findByEmail(command.getEmail()).isPresent()) {
                throw new IllegalArgumentException("邮箱已存在: " + command.getEmail());
            }
        }
        
        // 检查手机号码是否已存在（如果提供了手机号码）
        if (command.getPhone() != null && !command.getPhone().trim().isEmpty()) {
            if (userRepository.findByPhone(command.getPhone()).isPresent()) {
                throw new IllegalArgumentException("手机号码已存在: " + command.getPhone());
            }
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
            .orElseThrow(() -> UserBusinessException.userNotFound(command.getUserId()));
        
        // 检查邮箱唯一性（如果邮箱有变更且不为空）
        if (command.getEmail() != null && !command.getEmail().trim().isEmpty()) {
            if (userRepository.existsByEmailAndIdNot(command.getEmail(), command.getUserId())) {
                throw UserBusinessException.emailAlreadyExists(command.getEmail());
            }
        }
        
        // 检查手机号唯一性（如果手机号有变更且不为空）
        if (command.getPhone() != null && !command.getPhone().trim().isEmpty()) {
            if (userRepository.existsByPhoneAndIdNot(command.getPhone(), command.getUserId())) {
                throw UserBusinessException.phoneAlreadyExists(command.getPhone());
            }
        }
        
        // 更新用户基本信息
        user.updateBasicInfo(
            command.getRealName(),
            command.getEmail(),
            command.getPhone(),
            null // avatar 暂时设为null，后续可以通过单独的命令处理
        );
        
        // 保存用户
        userRepository.save(user);
    }
    
    /**
     * 处理分配角色命令
     */
    @Transactional
    public void handle(AssignRoleCommand command) {
        // 1. 验证用户是否存在
        User user = userRepository.findById(command.getUserId())
            .orElseThrow(() -> UserBusinessException.userNotFound(command.getUserId()));
        
        // 2. 验证角色是否存在且启用
        Role role = roleRepository.findById(command.getRoleId())
            .orElseThrow(() -> UserBusinessException.roleNotFound(command.getRoleId()));
        
        if (!role.isEnabled()) {
            throw UserBusinessException.roleDisabled(command.getRoleId());
        }
        
        // 3. 检查用户是否已经拥有该角色
        if (userRoleRepository.existsByUserIdAndRoleId(command.getUserId(), command.getRoleId())) {
            throw UserBusinessException.roleAlreadyAssigned(command.getUserId(), command.getRoleId());
        }
        
        // 4. 验证时间范围的有效性
        if (command.getStartTime() != null && command.getEndTime() != null) {
            if (command.getStartTime().isAfter(command.getEndTime())) {
                throw UserBusinessException.invalidTimeRange();
            }
        }
        
        // 5. 创建用户角色关联
        UserRole userRole = new UserRole(
            user,
            command.getRoleId(),
            command.getStartTime(),
            command.getEndTime()
        );
        
        // 6. 通过用户聚合添加角色（维护聚合一致性）
        user.addRole(userRole);
        
        // 7. 保存用户聚合（级联保存UserRole）
        userRepository.save(user);
    }
    
    /**
     * 处理移除角色命令
     */
    @Transactional
    public void handle(RemoveRoleCommand command) {
        // 1. 验证用户是否存在
        User user = userRepository.findById(command.getUserId())
            .orElseThrow(() -> UserBusinessException.userNotFound(command.getUserId()));
        
        // 2. 验证角色是否存在
        roleRepository.findById(command.getRoleId())
            .orElseThrow(() -> UserBusinessException.roleNotFound(command.getRoleId()));
        
        // 3. 检查用户是否拥有该角色
        if (!userRoleRepository.existsByUserIdAndRoleId(command.getUserId(), command.getRoleId())) {
            throw UserBusinessException.roleNotAssigned(command.getUserId(), command.getRoleId());
        }
        
        // 4. 通过用户聚合移除角色（维护聚合一致性）
        user.removeRole(command.getRoleId());
        
        // 5. 保存用户聚合
        userRepository.save(user);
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