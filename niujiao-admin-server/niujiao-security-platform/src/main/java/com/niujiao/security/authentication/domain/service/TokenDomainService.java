package com.niujiao.security.authentication.domain.service;

import com.niujiao.security.authentication.domain.model.LoginType;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;
import java.util.UUID;

/**
 * Token领域服务
 * 负责JWT Token的生成、验证和管理的核心业务逻辑
 * 纯粹的领域服务，不依赖Repository和应用层DTO
 */
@Service
public class TokenDomainService {
    
    private final SecretKey secretKey;
    
    @Value("${jwt.access-token.expiration:1800}") // 30分钟
    private long accessTokenExpiration;
    
    @Value("${jwt.refresh-token.expiration:604800}") // 7天
    private long refreshTokenExpiration;
    
    public TokenDomainService(@Value("${jwt.secret:defaultSecretKeyForDevelopment}") String jwtSecret) {
        this.secretKey = Keys.hmacShaKeyFor(jwtSecret.getBytes());
    }
    
    /**
     * 生成访问令牌
     */
    public String generateAccessToken(Long userId, String sessionId, LoginType loginType) {
        Date now = new Date();
        Date expiration = new Date(now.getTime() + accessTokenExpiration * 1000);
        
        return Jwts.builder()
                .setSubject(userId.toString())
                .setIssuedAt(now)
                .setExpiration(expiration)
                .setId(sessionId)
                .claim("loginType", loginType.name())
                .claim("tokenType", "ACCESS")
                .signWith(secretKey, SignatureAlgorithm.HS256)
                .compact();
    }
    
    /**
     * 生成刷新令牌
     */
    public String generateRefreshToken(Long userId, String sessionId) {
        Date now = new Date();
        Date expiration = new Date(now.getTime() + refreshTokenExpiration * 1000);
        
        return Jwts.builder()
                .setSubject(userId.toString())
                .setIssuedAt(now)
                .setExpiration(expiration)
                .setId(sessionId)
                .claim("tokenType", "REFRESH")
                .signWith(secretKey, SignatureAlgorithm.HS256)
                .compact();
    }
    
    /**
     * 验证Token
     */
    public Claims validateToken(String token) {
        try {
            return Jwts.parserBuilder()
                    .setSigningKey(secretKey)
                    .build()
                    .parseClaimsJws(token)
                    .getBody();
        } catch (JwtException e) {
            throw new IllegalArgumentException("Invalid token", e);
        }
    }
    
    /**
     * 从Token中获取用户ID
     */
    public Long getUserIdFromToken(String token) {
        Claims claims = validateToken(token);
        return Long.valueOf(claims.getSubject());
    }
    
    /**
     * 从Token中获取会话ID
     */
    public String getSessionIdFromToken(String token) {
        Claims claims = validateToken(token);
        return claims.getId();
    }
    
    /**
     * 检查Token是否为刷新令牌
     */
    public boolean isRefreshToken(String token) {
        Claims claims = validateToken(token);
        return "REFRESH".equals(claims.get("tokenType"));
    }
    
    /**
     * 检查Token是否为访问令牌
     */
    public boolean isAccessToken(String token) {
        Claims claims = validateToken(token);
        return "ACCESS".equals(claims.get("tokenType"));
    }
    
    /**
     * 获取Token的过期时间
     */
    public LocalDateTime getTokenExpiration(String token) {
        Claims claims = validateToken(token);
        return claims.getExpiration().toInstant()
                .atZone(ZoneId.systemDefault())
                .toLocalDateTime();
    }
    
    /**
     * 检查Token是否已过期
     */
    public boolean isTokenExpired(String token) {
        try {
            Claims claims = validateToken(token);
            return claims.getExpiration().before(new Date());
        } catch (JwtException e) {
            return true;
        }
    }
    
    /**
     * 获取访问令牌过期时间（秒）
     */
    public long getAccessTokenExpiration() {
        return accessTokenExpiration;
    }
    
    /**
     * 获取刷新令牌过期时间（秒）
     */
    public long getRefreshTokenExpiration() {
        return refreshTokenExpiration;
    }
    
    /**
     * 生成新的会话ID
     */
    public String generateSessionId() {
        return UUID.randomUUID().toString();
    }
}