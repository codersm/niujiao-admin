package com.niujiao.security.authentication.infrastructure.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.Random;
import java.util.concurrent.TimeUnit;

/**
 * 短信基础设施服务
 * 提供短信验证码的技术实现
 */
@Service
public class SmsInfrastructureService {
    
    private final RedisInfrastructureService redisService;
    private final Random random = new Random();
    
    @Value("${sms.code.length:6}")
    private int codeLength;
    
    @Value("${sms.code.expiration:300}") // 5分钟
    private long codeExpiration;
    
    @Value("${sms.send.interval:60}") // 1分钟发送间隔
    private long sendInterval;
    
    public SmsInfrastructureService(RedisInfrastructureService redisService) {
        this.redisService = redisService;
    }
    
    /**
     * 发送短信验证码
     */
    public boolean sendVerificationCode(String phone) {
        // 检查发送频率限制
        String sendKey = "sms_send:" + phone;
        if (redisService.hasKey(sendKey)) {
            return false; // 发送太频繁
        }
        
        // 生成验证码
        String code = generateVerificationCode();
        
        // 存储验证码
        String codeKey = "sms_code:" + phone;
        redisService.setWithExpiration(codeKey, code, codeExpiration, TimeUnit.SECONDS);
        
        // 设置发送间隔限制
        redisService.setWithExpiration(sendKey, "1", sendInterval, TimeUnit.SECONDS);
        
        // TODO: 集成实际的短信服务提供商 (阿里云/腾讯云)
        // 这里应该调用实际的短信API
        System.out.println("发送短信验证码到 " + phone + ": " + code);
        
        return true;
    }
    
    /**
     * 验证短信验证码
     */
    public boolean verifyCode(String phone, String code) {
        if (phone == null || code == null) {
            return false;
        }
        
        String key = "sms_code:" + phone;
        Object storedCode = redisService.get(key);
        
        if (storedCode == null) {
            return false;
        }
        
        boolean isValid = storedCode.toString().equals(code);
        
        // 验证成功后删除验证码
        if (isValid) {
            redisService.delete(key);
        }
        
        return isValid;
    }
    
    private String generateVerificationCode() {
        StringBuilder code = new StringBuilder();
        for (int i = 0; i < codeLength; i++) {
            code.append(random.nextInt(10));
        }
        return code.toString();
    }
}