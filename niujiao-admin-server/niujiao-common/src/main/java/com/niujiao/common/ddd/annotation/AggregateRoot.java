package com.niujiao.common.ddd.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * DDD聚合根标识注解
 * 标识该类是一个聚合根，负责维护聚合内的一致性边界
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
public @interface AggregateRoot {
    /**
     * 聚合根描述
     */
    String value() default "";
}