package com.guet.spring.test;

import com.guet.spring.aop.annotation.Calculator;
import org.junit.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * @Author: zengyufeng
 * @DateTime: 2023/8/17 11:08
 * @Description: TODO
 **/
public class AOPByAnnotationTest {

    @Test
    public void testAOPByAnnotation() {
        ApplicationContext context = new ClassPathXmlApplicationContext("aop-annotation.xml");
        Calculator calculator = context.getBean(Calculator.class);
        calculator.div(4, 2);

    }

}
