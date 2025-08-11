package com.niujiao.security.authorization.infrastructure.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

/**
 * Configuration class for Authorization bounded context
 * Enables JPA repositories and component scanning
 */
@Configuration
@ComponentScan(basePackages = {
    "com.niujiao.security.authorization.application",
    "com.niujiao.security.authorization.domain.service",
    "com.niujiao.security.authorization.infrastructure"
})
@EnableJpaRepositories(basePackages = {
    "com.niujiao.security.authorization.infrastructure.persistence"
})
public class AuthorizationConfig {
    
    // Additional configuration can be added here
    // Such as security configuration, caching configuration, etc.
}
