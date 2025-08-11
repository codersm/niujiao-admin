package com.niujiao.security.authentication.domain.model;

/**
 * 登录类型枚举
 * 定义系统支持的各种登录方式
 */
public enum LoginType {
    
    /**
     * 用户名密码登录
     * 需要调用IAM BC验证用户信息
     */
    USERNAME_PASSWORD("username_password", "用户名密码登录", true),
    
    /**
     * 邮箱密码登录
     * 需要调用IAM BC验证用户信息
     */
    EMAIL_PASSWORD("email_password", "邮箱密码登录", true),
    
    /**
     * 手机号密码登录
     * 需要调用IAM BC验证用户信息
     */
    PHONE_PASSWORD("phone_password", "手机号密码登录", true),
    
    /**
     * 短信验证码登录
     * 需要调用IAM BC验证用户信息
     */
    SMS_CODE("sms_code", "短信验证码登录", true),
    
    /**
     * 微信OAuth登录
     * 直接通过本地绑定表验证，不调用IAM BC
     */
    WECHAT_OAUTH("wechat_oauth", "微信OAuth登录", false),
    
    /**
     * 支付宝OAuth登录
     * 直接通过本地绑定表验证，不调用IAM BC
     */
    ALIPAY_OAUTH("alipay_oauth", "支付宝OAuth登录", false),
    
    /**
     * GitHub OAuth登录
     * 直接通过本地绑定表验证，不调用IAM BC
     */
    GITHUB_OAUTH("github_oauth", "GitHub OAuth登录", false),
    
    /**
     * Google OAuth登录
     * 直接通过本地绑定表验证，不调用IAM BC
     */
    GOOGLE_OAUTH("google_oauth", "Google OAuth登录", false);
    
    private final String code;
    private final String description;
    private final boolean requiresIamValidation;
    
    LoginType(String code, String description, boolean requiresIamValidation) {
        this.code = code;
        this.description = description;
        this.requiresIamValidation = requiresIamValidation;
    }
    
    public String getCode() {
        return code;
    }
    
    public String getDescription() {
        return description;
    }
    
    /**
     * 是否需要调用IAM BC进行验证
     * @return true: 需要调用IAM BC验证用户信息
     *         false: 直接通过本地绑定表验证
     */
    public boolean requiresIamValidation() {
        return requiresIamValidation;
    }
    
    /**
     * 是否为OAuth登录类型
     * @return true: OAuth登录类型
     *         false: 传统登录类型
     */
    public boolean isOAuthLogin() {
        return !requiresIamValidation;
    }
    
    /**
     * 根据code获取登录类型
     * @param code 登录类型代码
     * @return 对应的登录类型
     * @throws IllegalArgumentException 如果code不存在
     */
    public static LoginType fromCode(String code) {
        for (LoginType type : values()) {
            if (type.code.equals(code)) {
                return type;
            }
        }
        throw new IllegalArgumentException("未知的登录类型: " + code);
    }
}