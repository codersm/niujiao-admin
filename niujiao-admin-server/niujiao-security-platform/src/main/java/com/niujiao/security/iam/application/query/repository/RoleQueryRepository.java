package com.niujiao.security.iam.application.query.repository;

import com.niujiao.security.iam.application.dto.RoleDTO;

import java.util.List;
import java.util.Optional;

/**
 * 角色查询仓储接口
 * 专门用于角色查询操作，返回DTO对象
 */
public interface RoleQueryRepository {
    
    /**
     * 查询所有角色
     */
    List<RoleDTO> findAll();
    
    /**
     * 根据ID查询角色
     */
    Optional<RoleDTO> findById(Long id);
    
    /**
     * 根据编码查询角色
     */
    Optional<RoleDTO> findByCode(String code);
}