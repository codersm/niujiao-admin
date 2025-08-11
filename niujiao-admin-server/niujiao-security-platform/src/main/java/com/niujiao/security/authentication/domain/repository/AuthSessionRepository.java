package com.niujiao.security.authentication.domain.repository;

import com.niujiao.security.authentication.domain.model.AuthSession;
import com.niujiao.security.authentication.domain.model.LoginType;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * 认证会话仓储接口
 * 定义认证会话的数据访问操作
 */
public interface AuthSessionRepository {
    
    /**
     * 保存认证会话
     * @param authSession 认证会话
     * @return 保存后的认证会话
     */
    AuthSession save(AuthSession authSession);
    
    /**
     * 根据ID查找认证会话
     * @param id 会话ID
     * @return 认证会话
     */
    Optional<AuthSession> findById(Long id);
    
    /**
     * 根据会话ID查找认证会话
     * @param sessionId 会话ID
     * @return 认证会话
     */
    Optional<AuthSession> findBySessionId(String sessionId);
    
    /**
     * 根据访问令牌查找认证会话
     * @param accessToken 访问令牌
     * @return 认证会话
     */
    Optional<AuthSession> findByAccessToken(String accessToken);
    
    /**
     * 根据刷新令牌查找认证会话
     * @param refreshToken 刷新令牌
     * @return 认证会话
     */
    Optional<AuthSession> findByRefreshToken(String refreshToken);
    
    /**
     * 根据用户ID查找活跃的认证会话
     * @param userId 用户ID
     * @return 活跃的认证会话列表
     */
    List<AuthSession> findActiveSessionsByUserId(Long userId);
    
    /**
     * 根据用户ID和登录类型查找活跃的认证会话
     * @param userId 用户ID
     * @param loginType 登录类型
     * @return 活跃的认证会话列表
     */
    List<AuthSession> findActiveSessionsByUserIdAndLoginType(Long userId, LoginType loginType);
    
    /**
     * 查找过期的认证会话
     * @param expiredBefore 过期时间点
     * @return 过期的认证会话列表
     */
    List<AuthSession> findExpiredSessions(LocalDateTime expiredBefore);
    
    /**
     * 使用户的所有会话失效
     * @param userId 用户ID
     * @return 失效的会话数量
     */
    int invalidateAllSessionsByUserId(Long userId);
    
    /**
     * 使用户指定登录类型的会话失效
     * @param userId 用户ID
     * @param loginType 登录类型
     * @return 失效的会话数量
     */
    int invalidateSessionsByUserIdAndLoginType(Long userId, LoginType loginType);
    
    /**
     * 删除过期的会话
     * @param expiredBefore 过期时间点
     * @return 删除的会话数量
     */
    int deleteExpiredSessions(LocalDateTime expiredBefore);
    
    /**
     * 根据IP地址查找活跃会话
     * @param loginIp 登录IP
     * @param limit 限制数量
     * @return 活跃会话列表
     */
    List<AuthSession> findActiveSessionsByLoginIp(String loginIp, int limit);
    
    /**
     * 统计用户的活跃会话数量
     * @param userId 用户ID
     * @return 活跃会话数量
     */
    long countActiveSessionsByUserId(Long userId);
}