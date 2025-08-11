package com.niujiao.security.iam.infrastructure.persistence.repository;

import com.niujiao.security.iam.domain.model.role.Role;
import com.niujiao.security.iam.domain.repository.RoleRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * 角色仓储实现
 * 直接继承JpaRepository，无需转换器
 */
@Repository
public interface RoleRepositoryImpl extends RoleRepository, JpaRepository<Role, Long> {
    
    /**
     * 根据角色编码查找角色
     */
    Optional<Role> findByCode(String code);
    
    /**
     * 检查角色编码是否存在
     */
    boolean existsByCode(String code);
}