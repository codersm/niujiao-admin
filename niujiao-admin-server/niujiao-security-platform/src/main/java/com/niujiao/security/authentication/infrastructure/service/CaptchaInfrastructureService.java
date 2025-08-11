package com.niujiao.security.authentication.infrastructure.service;

import com.google.code.kaptcha.Producer;
import org.springframework.stereotype.Service;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Base64;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

/**
 * 验证码基础设施服务
 * 提供图形验证码的技术实现
 */
@Service
public class CaptchaInfrastructureService {
    
    private final Producer captchaProducer;
    private final RedisInfrastructureService redisService;
    
    public CaptchaInfrastructureService(Producer captchaProducer, 
                                      RedisInfrastructureService redisService) {
        this.captchaProducer = captchaProducer;
        this.redisService = redisService;
    }
    
    /**
     * 生成验证码
     */
    public CaptchaResult generateCaptcha() {
        String captchaText = captchaProducer.createText();
        BufferedImage captchaImage = captchaProducer.createImage(captchaText);
        
        String captchaId = UUID.randomUUID().toString();
        String imageBase64 = convertImageToBase64(captchaImage);
        
        // 存储验证码到Redis，5分钟过期
        redisService.setWithExpiration("captcha:" + captchaId, captchaText.toLowerCase(), 5, TimeUnit.MINUTES);
        
        return new CaptchaResult(captchaId, imageBase64);
    }
    
    /**
     * 验证验证码
     */
    public boolean validateCaptcha(String captchaId, String userInput) {
        if (captchaId == null || userInput == null) {
            return false;
        }
        
        String key = "captcha:" + captchaId;
        Object storedCaptcha = redisService.get(key);
        
        if (storedCaptcha == null) {
            return false;
        }
        
        boolean isValid = storedCaptcha.toString().equals(userInput.toLowerCase());
        
        // 验证后删除验证码
        if (isValid) {
            redisService.delete(key);
        }
        
        return isValid;
    }
    
    private String convertImageToBase64(BufferedImage image) {
        try {
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            ImageIO.write(image, "png", baos);
            byte[] imageBytes = baos.toByteArray();
            return Base64.getEncoder().encodeToString(imageBytes);
        } catch (IOException e) {
            throw new RuntimeException("Failed to convert image to base64", e);
        }
    }
    
    public static class CaptchaResult {
        private final String captchaId;
        private final String imageBase64;
        
        public CaptchaResult(String captchaId, String imageBase64) {
            this.captchaId = captchaId;
            this.imageBase64 = imageBase64;
        }
        
        public String getCaptchaId() { return captchaId; }
        public String getImageBase64() { return imageBase64; }
    }
}