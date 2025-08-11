package com.niujiao.security.authentication.domain.repository;

import com.niujiao.security.authentication.domain.model.OAuthBinding;
import java.util.List;
import java.util.Optional;

/**
 * OAuth绑定仓储接口
 * 定义OAuth绑定的数据访问操作
 */
public interface OAuthBindingRepository {
    
    /**
     * 保存OAuth绑定
     * @param oauthBinding OAuth绑定
     * @return 保存后的OAuth绑定
     */
    OAuthBinding save(OAuthBinding oauthBinding);
    
    /**
     * 根据ID查找OAuth绑定
     * @param id 绑定ID
     * @return OAuth绑定
     */
    Optional<OAuthBinding> findById(Long id);
    
    /**
     * 根据提供商和提供商用户ID查找绑定
     * @param provider 提供商
     * @param providerUserId 提供商用户ID
     * @return OAuth绑定
     */
    Optional<OAuthBinding> findByProviderAndProviderUserId(String provider, String providerUserId);
    
    /**
     * 根据用户ID和提供商查找绑定
     * @param userId 用户ID
     * @param provider 提供商
     * @return OAuth绑定
     */
    Optional<OAuthBinding> findByUserIdAndProvider(Long userId, String provider);
    
    /**
     * 根据用户ID查找所有绑定
     * @param userId 用户ID
     * @return OAuth绑定列表
     */
    List<OAuthBinding> findByUserId(Long userId);
    
    /**
     * 根据用户ID查找活跃的绑定
     * @param userId 用户ID
     * @return 活跃的OAuth绑定列表
     */
    List<OAuthBinding> findActiveBindingsByUserId(Long userId);
    
    /**
     * 根据提供商查找所有绑定
     * @param provider 提供商
     * @return OAuth绑定列表
     */
    List<OAuthBinding> findByProvider(String provider);
    
    /**
     * 检查绑定是否存在
     * @param provider 提供商
     * @param providerUserId 提供商用户ID
     * @return true: 存在, false: 不存在
     */
    boolean existsByProviderAndProviderUserId(String provider, String providerUserId);
    
    /**
     * 检查用户是否已绑定指定提供商
     * @param userId 用户ID
     * @param provider 提供商
     * @return true: 已绑定, false: 未绑定
     */
    boolean existsByUserIdAndProvider(Long userId, String provider);
    
    /**
     * 删除OAuth绑定
     * @param id 绑定ID
     */
    void deleteById(Long id);
    
    /**
     * 删除用户的指定提供商绑定
     * @param userId 用户ID
     * @param provider 提供商
     * @return 删除的绑定数量
     */
    int deleteByUserIdAndProvider(Long userId, String provider);
    
    /**
     * 统计用户的绑定数量
     * @param userId 用户ID
     * @return 绑定数量
     */
    long countByUserId(Long userId);
    
    /**
     * 统计提供商的绑定数量
     * @param provider 提供商
     * @return 绑定数量
     */
    long countByProvider(String provider);
}