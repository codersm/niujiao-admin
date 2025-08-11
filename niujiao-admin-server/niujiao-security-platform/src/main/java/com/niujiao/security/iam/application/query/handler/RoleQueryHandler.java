package com.niujiao.security.iam.application.query.handler;

import com.niujiao.security.iam.application.query.GetRolesQuery;
import com.niujiao.security.iam.application.query.GetRoleByIdQuery;
import com.niujiao.security.iam.application.query.GetRoleByCodeQuery;
import com.niujiao.security.iam.application.dto.RoleDTO;
import com.niujiao.security.iam.application.query.repository.RoleQueryRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

/**
 * 角色查询处理器
 * 负责处理角色相关的读操作
 */
@Component
public class RoleQueryHandler {
    
    private final RoleQueryRepository roleQueryRepository;
    
    public RoleQueryHandler(RoleQueryRepository roleQueryRepository) {
        this.roleQueryRepository = roleQueryRepository;
    }
    
    /**
     * 处理查询所有角色
     */
    public List<RoleDTO> handle(GetRolesQuery query) {
        return roleQueryRepository.findAll();
    }
    
    /**
     * 处理根据ID查询角色
     */
    public Optional<RoleDTO> handle(GetRoleByIdQuery query) {
        return roleQueryRepository.findById(query.getRoleId());
    }
    
    /**
     * 处理根据编码查询角色
     */
    public Optional<RoleDTO> handle(GetRoleByCodeQuery query) {
        return roleQueryRepository.findByCode(query.getCode());
    }
}