package com.niujiao.security.authentication.web.controller;

import com.niujiao.security.authentication.application.dto.AuthSessionDTO;
import com.niujiao.security.authentication.application.query.GetSessionByIdQuery;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import com.niujiao.security.authentication.application.query.GetUserActiveSessionsQuery;
import com.niujiao.security.authentication.application.query.GetSessionsQuery;
import com.niujiao.security.authentication.application.query.handler.SessionQueryHandler;   

/**
 * 会话管理控制器
 * 提供认证会话查询相关的REST API接口
 * 符合CQRS架构，专注于查询操作
 */
@RestController
@RequestMapping("/api/v1/sessions")
@CrossOrigin(origins = "*")
public class SessionController {
    
    private final SessionQueryHandler queryHandler;
            
    public SessionController(SessionQueryHandler queryHandler) {
        this.queryHandler = queryHandler;
    }
    
    /**
     * 分页查询会话列表
     */
    @GetMapping
    public ResponseEntity<Page<AuthSessionDTO>> getSessions(Pageable pageable,
                                                           @RequestParam(required = false) Long userId,
                                                           @RequestParam(required = false) String loginType) {
        GetSessionsQuery query = new GetSessionsQuery(pageable, userId, loginType);
        Page<AuthSessionDTO> sessions = queryHandler.handle(query);
        return ResponseEntity.ok(sessions);
    }
    
    /**
     * 根据会话ID查询会话
     */
    @GetMapping("/{sessionId}")
    public ResponseEntity<AuthSessionDTO> getSessionById(@PathVariable String sessionId) {
        GetSessionByIdQuery query = new GetSessionByIdQuery(sessionId);
        Optional<AuthSessionDTO> session = queryHandler.handle(query);
        return session.map(ResponseEntity::ok)
                     .orElse(ResponseEntity.notFound().build());
    }
    
    /**
     * 查询用户的活跃会话列表
     */
    @GetMapping("/user/{userId}/active")
    public ResponseEntity<List<AuthSessionDTO>> getUserActiveSessions(@PathVariable Long userId) {
        GetUserActiveSessionsQuery query = new GetUserActiveSessionsQuery(userId);
        List<AuthSessionDTO> sessions = queryHandler.handle(query);
        return ResponseEntity.ok(sessions);
    }
}