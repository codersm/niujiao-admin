package com.niujiao.security.iam.infrastructure.persistence.repository;

import com.niujiao.security.iam.application.dto.UserDTO;
import com.niujiao.security.iam.application.dto.UserRoleDTO;
import com.niujiao.security.iam.application.query.repository.UserQueryRepository;
import com.niujiao.security.iam.domain.model.user.User;
import com.niujiao.security.iam.domain.model.user.UserRole;
import com.niujiao.security.iam.domain.repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * 用户查询仓储实现
 * 直接使用领域对象进行查询，返回DTO对象
 */
@Repository
public class UserQueryRepositoryImpl implements UserQueryRepository {
    
    private final UserRepository userRepository;
    
    public UserQueryRepositoryImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
    
    @Override
    public Optional<UserDTO> findById(Long id) {
        return userRepository.findById(id)
            .map(this::convertToDTO);
    }
    
    @Override
    public Optional<UserDTO> findByUsername(String username) {
        return userRepository.findByUsername(username)
            .map(this::convertToDTO);
    }
    
    @Override
    public Page<UserDTO> findAll(Pageable pageable) {
        Page<User> userPage = userRepository.findAll(pageable);
        List<UserDTO> dtoList = userPage.getContent().stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
        return new PageImpl<>(dtoList, pageable, userPage.getTotalElements());
    }
    
    @Override
    public List<UserRoleDTO> findUserRolesByUserId(Long userId) {
        Optional<User> user = userRepository.findById(userId);
        if (user.isPresent()) {
            return user.get().getUserRoles().stream()
                .map(this::convertToUserRoleDTO)
                .collect(Collectors.toList());
        }
        return List.of();
    }
    
    @Override
    public Page<UserDTO> findByRoleId(Long roleId, Pageable pageable) {
        Page<User> userPage = userRepository.findByRoleId(roleId, pageable);
        List<UserDTO> dtoList = userPage.getContent().stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
        return new PageImpl<>(dtoList, pageable, userPage.getTotalElements());
    }
    
    @Override
    public Page<UserDTO> findEnabledUsers(Pageable pageable) {
        Page<User> userPage = userRepository.findByEnabledTrue(pageable);
        List<UserDTO> dtoList = userPage.getContent().stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
        return new PageImpl<>(dtoList, pageable, userPage.getTotalElements());
    }
    
    /**
     * 转换为UserDTO
     */
    private UserDTO convertToDTO(User user) {
        UserDTO dto = new UserDTO();
        dto.setId(user.getId());
        dto.setUsername(user.getUsername());
        dto.setRealName(user.getRealName());
        dto.setEmail(user.getEmail());
        dto.setPhone(user.getPhone());
        dto.setAvatar(user.getAvatar());
        dto.setEnabled(user.getEnabled());
        // 注意：User领域对象可能没有description字段，需要根据实际情况调整
        // dto.setDescription(user.getDescription());
        dto.setCreateTime(user.getCreateTime());
        dto.setUpdateTime(user.getUpdateTime());
        
        // 转换用户角色
        if (user.getUserRoles() != null) {
            List<UserRoleDTO> userRoleDTOs = user.getUserRoles().stream()
                .map(this::convertToUserRoleDTO)
                .collect(Collectors.toList());
            dto.setUserRoles(userRoleDTOs);
        }
        
        return dto;
    }
    
    /**
     * 转换为UserRoleDTO
     */
    private UserRoleDTO convertToUserRoleDTO(UserRole userRole) {
        UserRoleDTO dto = new UserRoleDTO();
        dto.setRoleId(userRole.getRoleId());
        dto.setStartTime(userRole.getStartTime());
        dto.setEndTime(userRole.getEndTime());
        dto.setCreateTime(userRole.getCreateTime());
        // 注意：这里需要根据roleId查询角色信息来设置roleName和roleCode
        // 为了简化，这里暂时不设置，实际项目中可以通过JOIN查询或者额外查询获取
        return dto;
    }

    @Override
    public Page<UserDTO> findByKeyword(String keyword, Pageable pageable) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findByKeyword'");
    }
}