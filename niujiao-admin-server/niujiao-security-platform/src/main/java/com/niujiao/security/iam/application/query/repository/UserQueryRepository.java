package com.niujiao.security.iam.application.query.repository;

import com.niujiao.security.iam.application.dto.UserDTO;
import com.niujiao.security.iam.application.dto.UserRoleDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

/**
 * 用户查询仓储接口
 * 专门用于查询场景，返回DTO对象
 */
public interface UserQueryRepository {
    
    /**
     * 根据ID查询用户
     */
    Optional<UserDTO> findById(Long id);
    
    /**
     * 根据用户名查询用户
     */
    Optional<UserDTO> findByUsername(String username);
    
    /**
     * 分页查询用户
     */
    /**
     * 根据关键字分页查询用户
     */
    Page<UserDTO> findByKeyword(String keyword, Pageable pageable);
    
    /**
     * 分页查询所有用户
     */
    Page<UserDTO> findAll(Pageable pageable);
    
    /**
     * 根据用户ID查询用户角色
     */
    List<UserRoleDTO> findUserRolesByUserId(Long userId);
    
    /**
     * 根据角色ID分页查询用户
     */
    Page<UserDTO> findByRoleId(Long roleId, Pageable pageable);
    
    /**
     * 查询启用的用户
     */
    Page<UserDTO> findEnabledUsers(Pageable pageable);
}