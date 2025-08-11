package com.niujiao.common.ddd.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * DDD实体标识注解
 * 标识该类是一个领域实体，具有唯一标识但不是聚合根
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
public @interface DomainEntity {
    /**
     * 实体描述
     */
    String value() default "";
}