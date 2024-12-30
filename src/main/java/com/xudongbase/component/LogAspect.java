package com.never_give_up.test01.Component;

import com.xudongbase.component.Loggable;
import lombok.extern.java.Log;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;

import java.lang.annotation.Annotation;
import java.util.Arrays;

@Aspect
@Component
@Slf4j
public class LogAspect {
//    private static final Logger logger = LoggerFactory.getLogger(LoggingAspect.class);

    // 定义在方法执行前的操作
//    @Before("execution(* com.example.service..*.*(..))")
    //使用自定义注解(Loggable)的方式实现日志记录
    @Before("@annotation(com.xudongbase.component.Loggable) && within(com.xudongbase.controller..*)")
    public void beforeMethodExecution(JoinPoint joinPoint) {
        // 获取被拦截方法的签名
        MethodSignature methodSignature = (MethodSignature) joinPoint.getSignature();

        // 获取方法上的Loggable注解实例
        Annotation[] annotations = methodSignature.getMethod().getAnnotations();
        Loggable loggableAnnotation = null;
        for (Annotation annotation : annotations) {
            if (annotation instanceof Loggable) {
                loggableAnnotation = (Loggable) annotation;
                break;
            }
        }

        if (loggableAnnotation!= null) {
            // 获取Loggable注解中的参数，这里以获取level参数为例
            String level = loggableAnnotation.level();
            log.info("即将执行的方法，其Loggable注解指定的日志级别为: {}", level);
        }
        String methodName = joinPoint.getSignature().getName();
        log.info("即将执行方法: {}", methodName);

        // 获取方法参数值
        Object[] args = joinPoint.getArgs();
        log.info("方法 {} 的参数为: {}", methodName, Arrays.toString(args));

        // 获取方法参数类型
        Class<?>[] parameterTypes = methodSignature.getParameterTypes();
        log.info("方法 {} 的参数类型为: {}", methodName, Arrays.toString(parameterTypes));
    }

    // 定义在方法正常返回后的操作
//    @AfterReturning(pointcut = "execution(* com.example.service..*.*(..))", returning = "result")
    // 使用自定义注解(Loggable)的方式实现日志记录
    @AfterReturning(pointcut = "@annotation(com.xudongbase.component.Loggable)", returning = "result")
    public void afterMethodExecution(JoinPoint joinPoint, Object result) {
        String methodName = joinPoint.getSignature().getName();
        log.info("方法 {} 执行完毕，结果为: {}", methodName, result);
//        logger.info("方法 {} 执行完毕，结果为: {}", methodName, result);
    }
}