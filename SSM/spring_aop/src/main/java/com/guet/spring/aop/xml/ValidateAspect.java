package com.guet.spring.aop.xml;

import org.springframework.stereotype.Component;

/**
 * @Author: zengyufeng
 * @DateTime: 2023/8/21 11:06
 * @Description: TODO
 **/
@Component
public class ValidateAspect {

    public void beforeMethod(){
        System.out.println("ValidateAspect-->前置通知");
    }

}
