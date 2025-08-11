package com.niujiao.security.iam.application.query.handler;

import com.niujiao.security.iam.application.query.*;
import com.niujiao.security.iam.application.dto.UserDTO;
import com.niujiao.security.iam.application.dto.UserRoleDTO;
import com.niujiao.security.iam.application.query.repository.UserQueryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * 用户查询处理器
 * 符合CQRS架构，使用专门的查询仓储
 */
@Component
@Transactional(readOnly = true)
public class UserQueryHandler {
    
    private final UserQueryRepository userQueryRepository;
    
    @Autowired
    public UserQueryHandler(UserQueryRepository userQueryRepository) {
        this.userQueryRepository = userQueryRepository;
    }
    
    /**
     * 处理根据ID查询用户
     */
    public Optional<UserDTO> handle(GetUserByIdQuery query) {
        return userQueryRepository.findById(query.getUserId());
    }
    
    /**
     * 处理根据用户名查询用户
     */
    public Optional<UserDTO> handle(GetUserByUsernameQuery query) {
        return userQueryRepository.findByUsername(query.getUsername());
    }
    
    /**
     * 处理分页查询用户
     */
    public Page<UserDTO> handle(GetUsersPageQuery query) {
        PageRequest pageRequest = PageRequest.of(
            query.getPageNumber(),
            query.getPageSize()
        );
        return userQueryRepository.findAll(pageRequest);
    }
    
    /**
     * 处理分页查询用户（带关键字搜索）
     */
    public Page<UserDTO> handle(GetUsersQuery query) {
        if (query.getKeyword() != null && !query.getKeyword().trim().isEmpty()) {
            return userQueryRepository.findByKeyword(query.getKeyword(), query.getPageable());
        } else {
            return userQueryRepository.findAll(query.getPageable());
        }
    }
    
    /**
     * 处理查询用户角色（返回角色名称列表）
     */
    public List<String> handle(GetUserRolesQuery query) {
        List<UserRoleDTO> userRoles = userQueryRepository.findUserRolesByUserId(query.getUserId());
        return userRoles.stream()
            .map(UserRoleDTO::getRoleName)
            .filter(Objects::nonNull)
            .collect(Collectors.toList());
    }
    
    /**
     * 处理查询用户角色（返回角色名称列表）
     * @deprecated 使用 handle(GetUserRolesQuery query) 替代
     */
    public List<String> handleUserRoles(GetUserRolesQuery query) {
        return handle(query);
    }
}