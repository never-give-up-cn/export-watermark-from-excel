package com.xudongbase.component;

import java.lang.annotation.*;

@Documented
@Inherited
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface LogAnnotation {
    String operationType();

    //操作内容(content)
    String operationContent();
}
