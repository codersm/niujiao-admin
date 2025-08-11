package com.niujiao.security.authentication.application.query.handler;

import com.niujiao.security.authentication.application.dto.AuthSessionDTO;
import com.niujiao.security.authentication.application.query.*;
import com.niujiao.security.authentication.application.query.repository.SessionQueryRepository;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * 会话查询处理器
 */
@Component
@Transactional(readOnly = true)
public class SessionQueryHandler {
    
    private final SessionQueryRepository sessionQueryRepository;
    
    public SessionQueryHandler(SessionQueryRepository sessionQueryRepository) {
        this.sessionQueryRepository = sessionQueryRepository;
    }
    
    /**
     * 处理分页查询会话
     */
    public Page<AuthSessionDTO> handle(GetSessionsQuery query) {
        return sessionQueryRepository.findSessions(
            query.getPageable(), 
            query.getUserId(), 
            query.getLoginType()
        );
    }
    
    /**
     * 处理根据ID查询会话
     */
    public Optional<AuthSessionDTO> handle(GetSessionByIdQuery query) {
        return sessionQueryRepository.findById(query.getSessionId());
    }
    
    /**
     * 处理查询用户活跃会话
     */
    public List<AuthSessionDTO> handle(GetUserActiveSessionsQuery query) {
        return sessionQueryRepository.findActiveSessionsByUserId(query.getUserId());
    }
}