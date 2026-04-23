package com.guet.spring.aop.annotation;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

/**
 * @Author: zengyufeng
 * @DateTime: 2023/8/21 11:06
 * @Description: TODO
 **/
@Component
@Aspect
@Order(1)
public class ValidateAspect {

    //@Before("execution(* com.guet.spring.aop.annotation.CalculatorImpl.*(..))")
    @Before("com.guet.spring.aop.annotation.LoggerAspect.pointCut()")
    public void beforeMethod(){
        System.out.println("ValidateAspect-->前置通知");
    }

}
