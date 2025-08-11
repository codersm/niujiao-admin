package com.niujiao.security.authentication.application.query.repository;

import com.niujiao.security.authentication.application.dto.AuthSessionDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

/**
 * 会话查询仓储接口
 */
public interface SessionQueryRepository {
    
    /**
     * 分页查询会话
     */
    Page<AuthSessionDTO> findSessions(Pageable pageable, Long userId, String loginType);
    
    /**
     * 根据会话ID查询会话
     */
    Optional<AuthSessionDTO> findById(String sessionId);
    
    /**
     * 查询用户的活跃会话
     */
    List<AuthSessionDTO> findActiveSessionsByUserId(Long userId);
}