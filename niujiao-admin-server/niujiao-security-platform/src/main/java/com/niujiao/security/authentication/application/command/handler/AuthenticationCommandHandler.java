package com.niujiao.security.authentication.application.command.handler;

import com.niujiao.security.authentication.application.command.*;
import com.niujiao.security.authentication.application.dto.LoginResponseDTO;
import com.niujiao.security.authentication.domain.model.AuthSession;
import com.niujiao.security.authentication.domain.model.LoginType;
import com.niujiao.security.authentication.domain.repository.AuthSessionRepository;
import com.niujiao.security.authentication.domain.repository.OAuthBindingRepository;
import com.niujiao.security.authentication.domain.service.TokenDomainService;
import com.niujiao.security.authentication.infrastructure.service.CaptchaInfrastructureService;
import com.niujiao.security.authentication.infrastructure.service.RedisInfrastructureService;
import com.niujiao.security.authentication.infrastructure.service.SmsInfrastructureService;
import com.niujiao.security.iam.domain.model.user.User;
import com.niujiao.security.iam.domain.repository.UserRepository;

import java.time.LocalDateTime;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

/**
 * 认证命令处理器
 * 负责处理所有认证相关的命令
 */
@Component
@Transactional
public class AuthenticationCommandHandler {
    
    private final UserRepository userRepository;
    private final AuthSessionRepository authSessionRepository;
    private final OAuthBindingRepository oauthBindingRepository;
    private final PasswordEncoder passwordEncoder;
    private final TokenDomainService tokenDomainService;
    private final RedisInfrastructureService redisService;
    private final CaptchaInfrastructureService captchaService;
    private final SmsInfrastructureService smsService;
    
    public AuthenticationCommandHandler(
            UserRepository userRepository,
            AuthSessionRepository authSessionRepository,
            OAuthBindingRepository oauthBindingRepository,
            PasswordEncoder passwordEncoder,
            TokenDomainService tokenDomainService,
            RedisInfrastructureService redisService,
            CaptchaInfrastructureService captchaService,
            SmsInfrastructureService smsService) {
        this.userRepository = userRepository;
        this.authSessionRepository = authSessionRepository;
        this.oauthBindingRepository = oauthBindingRepository;
        this.passwordEncoder = passwordEncoder;
        this.tokenDomainService = tokenDomainService;
        this.redisService = redisService;
        this.captchaService = captchaService;
        this.smsService = smsService;
    }
    
    /**
     * 处理用户登录命令
     */
    public LoginResponseDTO handle(LoginCommand command) {
        // 检查登录尝试次数
        checkLoginAttempts(command.getIdentifier(), command.getLoginIp());
        
        User user;
        try {
            // 根据登录类型进行认证
            switch (command.getLoginType()) {
                case USERNAME_PASSWORD, EMAIL_PASSWORD, PHONE_PASSWORD -> 
                    user = authenticateWithPassword(command.getIdentifier(), command.getCredential(), command.getLoginType());
                case SMS_CODE -> 
                    user = authenticateWithSmsCode(command.getIdentifier(), command.getCredential());
                case GITHUB_OAUTH, GOOGLE_OAUTH, WECHAT_OAUTH -> 
                    user = authenticateWithOAuth(command.getLoginType(), command.getOauthUserInfo());
                default -> throw new IllegalArgumentException("Unsupported login type: " + command.getLoginType());
            }
            
            // 清除登录失败记录
            clearLoginAttempts(command.getIdentifier(), command.getLoginIp());
            
            // 创建认证会话
            AuthSession authSession = createAuthSession(user, command.getLoginType(), command.getLoginIp(), command.getUserAgent());
            
            // 构建登录响应
            return buildLoginResponse(user, authSession);
            
        } catch (Exception e) {
            // 记录登录失败
            recordLoginFailure(command.getIdentifier(), command.getLoginIp());
            throw e;
        }
    }
    
    /**
     * 处理刷新Token命令
     */
    public LoginResponseDTO handle(RefreshTokenCommand command) {
        // 验证刷新令牌
        if (!tokenDomainService.isRefreshToken(command.getRefreshToken())) {
            throw new IllegalArgumentException("Invalid refresh token");
        }
        
        Long userId = tokenDomainService.getUserIdFromToken(command.getRefreshToken());
        String sessionId = tokenDomainService.getSessionIdFromToken(command.getRefreshToken());
        
        // 查找会话
        Optional<AuthSession> sessionOpt = authSessionRepository.findBySessionId(sessionId);
        if (sessionOpt.isEmpty() || !sessionOpt.get().getActive()) {
            throw new IllegalArgumentException("Session not found or inactive");
        }
        
        AuthSession session = sessionOpt.get();
        
        // 生成新Token
        String newAccessToken = tokenDomainService.generateAccessToken(userId, sessionId, session.getLoginType());
        String newRefreshToken = tokenDomainService.generateRefreshToken(userId, sessionId);
        
        // 更新会话 - 使用正确的方法
        session.setAccessToken(newAccessToken);
        session.setRefreshToken(newRefreshToken);
        session.setAccessTokenExpiresAt(LocalDateTime.now().plusSeconds(tokenDomainService.getAccessTokenExpiration()));
        session.setRefreshTokenExpiresAt(LocalDateTime.now().plusSeconds(tokenDomainService.getRefreshTokenExpiration()));
        session.updateLastAccessTime(); // 不需要参数
        
        authSessionRepository.save(session);
        
        // 使用构造函数而不是builder
        return new LoginResponseDTO(
            userId,
            sessionId,
            newAccessToken,
            newRefreshToken,
            session.getAccessTokenExpiresAt(),
            session.getRefreshTokenExpiresAt(),
            session.getLoginType()
        );
    }
    
    /**
     * 处理用户登出命令
     */
    public void handle(LogoutCommand command) {
        if (command.isLogoutAllDevices()) {
            logoutAllDevices(command.getAccessToken(), command.getUserId());
        } else {
            logout(command.getAccessToken());
        }
    }
    
    /**
     * 处理OAuth绑定命令
     */
    public void handle(BindOAuthCommand command) {
        bindOAuthAccount(
            command.getUserId(),
            command.getProvider(),
            command.getProviderUserId(),
            command.getProviderUsername(),
            command.getProviderEmail(),
            command.getProviderAvatar()
        );
    }
    
    // ========== 私有方法：认证逻辑 ==========
    
    private User authenticateWithPassword(String identifier, String credential, LoginType loginType) {
        // 实现密码认证逻辑
        // 从AuthenticationApplicationService迁移过来的逻辑
        return null; // 具体实现需要从原服务迁移
    }
    
    private User authenticateWithSmsCode(String identifier, String credential) {
        // 实现短信验证码认证逻辑
        return null; // 具体实现需要从原服务迁移
    }
    
    private User authenticateWithOAuth(LoginType loginType, LoginCommand.OAuthUserInfo oauthUserInfo) {
        // 实现OAuth认证逻辑
        return null; // 具体实现需要从原服务迁移
    }
    
    private void checkLoginAttempts(String identifier, String loginIp) {
        // 检查登录尝试次数逻辑
    }
    
    private void clearLoginAttempts(String identifier, String loginIp) {
        // 清除登录失败记录逻辑
    }
    
    private void recordLoginFailure(String identifier, String loginIp) {
        // 记录登录失败逻辑
    }
    
    private AuthSession createAuthSession(User user, LoginType loginType, String loginIp, String userAgent) {
        // 创建认证会话逻辑
        return null; // 具体实现需要从原服务迁移
    }
    
    private LoginResponseDTO buildLoginResponse(User user, AuthSession authSession) {
        // 使用构造函数创建LoginResponseDTO
        LoginResponseDTO response = new LoginResponseDTO(
            user.getId(),
            authSession.getSessionId(),
            authSession.getAccessToken(),
            authSession.getRefreshToken(),
            authSession.getAccessTokenExpiresAt(),
            authSession.getRefreshTokenExpiresAt(),
            authSession.getLoginType()
        );
        
        // 设置用户基本信息
        LoginResponseDTO.UserBasicInfo userInfo = new LoginResponseDTO.UserBasicInfo(
            user.getUsername(),
            user.getEmail(),
            user.getRealName(),
            user.getAvatar()
        );
        response.setUserInfo(userInfo);
        
        return response;
    }
    
    // ========== 私有方法：登出逻辑 ==========
    
    private void logout(String accessToken) {
        try {
            Long userId = tokenDomainService.getUserIdFromToken(accessToken);
            String sessionId = tokenDomainService.getSessionIdFromToken(accessToken);
            
            // 使会话失效
            authSessionRepository.findBySessionId(sessionId)
                    .ifPresent(session -> {
                        session.invalidate();
                        authSessionRepository.save(session);
                    });
            
            // 将Token加入黑名单
            addTokenToBlacklist(accessToken);
            
        } catch (Exception e) {
            // 登出失败时也要将Token加入黑名单
            addTokenToBlacklist(accessToken);
        }
    }
    
    private void logoutAllDevices(String accessToken, Long userId) {
        try {
            // 使用户所有会话失效
            authSessionRepository.invalidateAllSessionsByUserId(userId);
            
            // 将用户所有Token加入黑名单
            addUserTokensToBlacklist(userId);
            
        } catch (Exception e) {
            throw new RuntimeException("Failed to logout all devices", e);
        }
    }
    
    // ========== 私有方法：OAuth绑定逻辑 ==========
    
    private void bindOAuthAccount(Long userId, String provider, String providerUserId, 
                                 String providerUsername, String providerEmail, String providerAvatar) {
        // 实现OAuth账号绑定逻辑
        // 从OAuthBindingService迁移过来的逻辑
    }
    
    // ========== 私有方法：辅助方法 ==========
    
    private void addTokenToBlacklist(String token) {
        // 委托给TokenDomainService处理
        // 需要在TokenDomainService中添加相应方法
    }
    
    private void addUserTokensToBlacklist(Long userId) {
        // 委托给TokenDomainService处理
        // 需要在TokenDomainService中添加相应方法
    }
}