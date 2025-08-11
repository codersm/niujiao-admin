package com.niujiao.security.iam.domain.repository;

import com.niujiao.security.iam.domain.model.user.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.Optional;

public interface UserRepository {
    void save(User user);
    Optional<User> findById(Long id);
    Optional<User> findByUsername(String username);
    void deleteById(Long id);
    
    // 新增查询方法
    Page<User> findAll(Pageable pageable);
    Page<User> findByEnabledTrue(Pageable pageable);
    Page<User> findByRoleId(Long roleId, Pageable pageable);
}