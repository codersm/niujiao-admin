package com.niujiao.common.ddd.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * DDD值对象标识注解
 * 标识该类是一个值对象，没有唯一标识，通过属性值来区分
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
public @interface ValueObject {
    /**
     * 值对象描述
     */
    String value() default "";
}