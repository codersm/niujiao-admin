package com.niujiao.security.iam.infrastructure.persistence.repository;

import com.niujiao.security.iam.application.dto.RoleDTO;
import com.niujiao.security.iam.application.query.repository.RoleQueryRepository;
import com.niujiao.security.iam.domain.model.role.Role;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * 角色查询仓储实现
 */
@Repository
public class RoleQueryRepositoryImpl implements RoleQueryRepository {
    
    private final RoleRepositoryImpl roleRepositoryImpl;
    
    @Autowired
    public RoleQueryRepositoryImpl(RoleRepositoryImpl roleRepositoryImpl) {
        this.roleRepositoryImpl = roleRepositoryImpl;
    }
    
    @Override
    public List<RoleDTO> findAll() {
        return roleRepositoryImpl.findAll().stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }
    
    @Override
    public Optional<RoleDTO> findById(Long id) {
        return roleRepositoryImpl.findById(id)
            .map(this::convertToDTO);
    }
    
    @Override
    public Optional<RoleDTO> findByCode(String code) {
        return roleRepositoryImpl.findByCode(code)
            .map(this::convertToDTO);
    }
    
    /**
     * 转换为RoleDTO
     */
    private RoleDTO convertToDTO(Role role) {
        return new RoleDTO(
            role.getId(),
            role.getCode(),
            role.getName(),
            role.getDescription(),
            role.getEnabled(),
            role.getCreateTime(),
            role.getUpdateTime()
        );
    }
}