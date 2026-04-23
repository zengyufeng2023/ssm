package com.guet.spring.test;

import com.guet.spring.aop.xml.Calculator;
import org.junit.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * @Author: zengyufeng
 * @DateTime: 2023/8/21 11:44
 * @Description: TODO
 **/
public class AOPByXmlTest {

    @Test
    public void testAOPByXml() {
        ApplicationContext context = new ClassPathXmlApplicationContext("aop-xml.xml");
        Calculator calculator = context.getBean(Calculator.class);
        calculator.add(1, 1);
    }
}
