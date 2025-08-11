package com.niujiao.security.iam.infrastructure.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

/**
 * Configuration class for IAM bounded context
 * Enables JPA repositories and component scanning
 */
@Configuration
@ComponentScan(basePackages = {
    "com.niujiao.security.iam.application",
    "com.niujiao.security.iam.domain.service",
    "com.niujiao.security.iam.infrastructure"
})
@EnableJpaRepositories(basePackages = {
    "com.niujiao.security.iam.infrastructure.persistence"
})
public class IamConfig {
    
    // Additional configuration can be added here
    // Such as security configuration, caching configuration, etc.
}
