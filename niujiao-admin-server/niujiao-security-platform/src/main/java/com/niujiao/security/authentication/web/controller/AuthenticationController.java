package com.niujiao.security.authentication.web.controller;

import com.niujiao.security.authentication.application.command.*;
import com.niujiao.security.authentication.application.command.handler.AuthenticationCommandHandler;
import com.niujiao.security.authentication.application.dto.LoginResponseDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * 认证控制器
 * 提供用户认证相关的REST API接口
 * 符合CQRS架构，专注于认证命令操作
 */
@RestController
@RequestMapping("/api/v1/auth")
@CrossOrigin(origins = "*")
public class AuthenticationController {
    
    private final AuthenticationCommandHandler commandHandler;
    
    public AuthenticationController(AuthenticationCommandHandler commandHandler) {
        this.commandHandler = commandHandler;
    }
    
    /**
     * 用户登录
     * 支持多种登录方式：用户名/邮箱/手机号+密码、短信验证码、OAuth
     */
    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@RequestBody LoginCommand command) {
        LoginResponseDTO response = commandHandler.handle(command);
        return ResponseEntity.ok(response);
    }
    
    /**
     * 刷新访问令牌
     */
    @PostMapping("/refresh")
    public ResponseEntity<LoginResponseDTO> refreshToken(@RequestBody RefreshTokenCommand command) {
        LoginResponseDTO response = commandHandler.handle(command);
        return ResponseEntity.ok(response);
    }
    
    /**
     * 用户登出
     */
    @PostMapping("/logout")
    public ResponseEntity<Void> logout(@RequestBody LogoutCommand command) {
        commandHandler.handle(command);
        return ResponseEntity.ok().build();
    }
    
    /**
     * 绑定OAuth账号
     */
    @PostMapping("/oauth/bind")
    public ResponseEntity<Void> bindOAuth(@RequestBody BindOAuthCommand command) {
        commandHandler.handle(command);
        return ResponseEntity.ok().build();
    }
}