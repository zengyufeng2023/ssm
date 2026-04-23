package com.guet.spring.test;

import com.guet.spring.pojo.Helloworld;
import org.junit.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * @Author: zengyufeng
 * @DateTime: 2023/8/10 21:06
 * @Description: TODO
 **/
public class HelloWorldTest {

    @Test
    public void test(){
        //获取IoC容器
       ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
       //获取ioc容器中的bean
        Helloworld helloworld = (Helloworld) context.getBean("helloworld");
        helloworld.sayHello();
    }

}
