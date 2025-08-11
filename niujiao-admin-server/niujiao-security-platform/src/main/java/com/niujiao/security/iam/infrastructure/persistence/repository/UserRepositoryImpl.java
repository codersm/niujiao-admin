package com.niujiao.security.iam.infrastructure.persistence.repository;

import com.niujiao.security.iam.domain.model.user.User;
import com.niujiao.security.iam.domain.repository.UserRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

/**
 * 用户仓储实现
 * 直接继承JpaRepository，无需转换器
 */
@Repository
public interface UserRepositoryImpl extends UserRepository, JpaRepository<User, Long> {
    
    /**
     * 根据用户名查找用户
     */
    Optional<User> findByUsername(String username);
    
    /**
     * 根据邮箱查找用户
     */
    Optional<User> findByEmail(String email);
    
    /**
     * 根据手机号查找用户
     */
    Optional<User> findByPhone(String phone);
    
    /**
     * 检查用户名是否存在
     */
    boolean existsByUsername(String username);
    
    /**
     * 检查邮箱是否存在
     */
    boolean existsByEmail(String email);
    
    /**
     * 检查手机号是否存在
     */
    boolean existsByPhone(String phone);
    
    /**
     * 检查邮箱是否存在（排除指定用户ID）
     */
    boolean existsByEmailAndIdNot(String email, Long userId);
    
    /**
     * 检查手机号是否存在（排除指定用户ID）
     */
    boolean existsByPhoneAndIdNot(String phone, Long userId);
    
    /**
     * 分页查询启用的用户
     */
    Page<User> findByEnabledTrue(Pageable pageable);
    
    /**
     * 根据角色ID查询用户
     */
    @Query("SELECT DISTINCT u FROM User u JOIN u.userRoles ur WHERE ur.roleId = :roleId")
    Page<User> findByRoleId(@Param("roleId") Long roleId, Pageable pageable);
}