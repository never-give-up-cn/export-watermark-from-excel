package com.xudongbase.component;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface Loggable {
    // 可以在这里添加一些属性来进一步定制日志记录，比如日志级别等
    String level() default "INFO";

    String name();
}