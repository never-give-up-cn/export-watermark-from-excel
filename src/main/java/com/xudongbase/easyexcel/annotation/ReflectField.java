package com.xudongbase.easyexcel.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * 反射字段注解
 *
 * @author Eden
 */
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface ReflectField {
    /**
     * 调用方法名
     *
     * @return 调用方法名
     */
    String invokeMethodName();

}
