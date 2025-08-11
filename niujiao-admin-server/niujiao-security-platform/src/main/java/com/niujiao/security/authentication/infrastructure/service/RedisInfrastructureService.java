package com.niujiao.security.authentication.infrastructure.service;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

/**
 * Redis基础设施服务
 * 提供Redis缓存的技术实现
 */
@Service
public class RedisInfrastructureService {
    
    private final RedisTemplate<String, Object> redisTemplate;
    
    public RedisInfrastructureService(RedisTemplate<String, Object> redisTemplate) {
        this.redisTemplate = redisTemplate;
    }
    
    /**
     * 设置键值对，带过期时间
     */
    public void setWithExpiration(String key, Object value, long timeout, TimeUnit unit) {
        redisTemplate.opsForValue().set(key, value, timeout, unit);
    }
    
    /**
     * 获取值
     */
    public Object get(String key) {
        return redisTemplate.opsForValue().get(key);
    }
    
    /**
     * 检查键是否存在
     */
    public boolean hasKey(String key) {
        return Boolean.TRUE.equals(redisTemplate.hasKey(key));
    }
    
    /**
     * 删除键
     */
    public boolean delete(String key) {
        return Boolean.TRUE.equals(redisTemplate.delete(key));
    }
    
    /**
     * 递增计数器
     */
    public Long increment(String key) {
        return redisTemplate.opsForValue().increment(key);
    }
    
    /**
     * 递增计数器并设置过期时间
     */
    public Long incrementWithExpiration(String key, long timeout, TimeUnit unit) {
        Long count = redisTemplate.opsForValue().increment(key);
        if (count == 1) {
            redisTemplate.expire(key, timeout, unit);
        }
        return count;
    }
    
    /**
     * 获取登录尝试次数
     */
    public int getLoginAttempts(String identifier, String ip) {
        String key = "login_attempts:" + identifier + ":" + ip;
        Object attempts = get(key);
        return attempts != null ? Integer.parseInt(attempts.toString()) : 0;
    }
}