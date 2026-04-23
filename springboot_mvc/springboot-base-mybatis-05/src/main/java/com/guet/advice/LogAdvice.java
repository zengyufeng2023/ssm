package com.guet.advice;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

/**
 * Author zengyufeng
 * Date 2023/9/12 16:12
 * Description TODO
 */
@Component
@Aspect
@Order(5)
public class LogAdvice {

    @Before("execution(* com..service .*.*(..))")
    public void before(JoinPoint joinPoint) {
        String className = joinPoint.getTarget().getClass().getSimpleName();
        String methodName = joinPoint.getSignature().getName();
        System.out.println(className + "::" + methodName + "开始执行了");

    }

}
