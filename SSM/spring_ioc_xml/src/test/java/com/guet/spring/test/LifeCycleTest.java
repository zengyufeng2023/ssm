package com.guet.spring.test;

import com.guet.spring.pojo.User;
import org.junit.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * @Author: zengyufeng
 * @DateTime: 2023/8/15 16:47
 * @Description: TODO
 **/
public class LifeCycleTest {

    /**
     * 1，实例化
     * 2、依赖注入
     * 3，初始化，需要通过bean的init-method属性指定初始化的方法
     * 4、IOC容器关闭时销毁，需要通过bean的destroy-method属悄指定销毁的方法
     *
     * bean的后置处理器会在生命周期的初始化前后添加额外的操作需要实现BeanPostProcessor接口且配置到Toc容器中
     * 需要注意的是，bean后置处理器不是单独针对某一个bean生效，而是针对IOC容器中所有bean都会执行
     *
     * 注意:
     * 若bean 的作用域为单例时，生命周期的前三个步骤会在获取IoC容器时执行
     * 若bean的作用域为多例时，生命周期的前三个步骤会在获取bean时执行
     */
    @Test
    public void test(){
        //ConfigurableApplicationContext是ApplicationContext的子接口，其中扩展了刷新和关闭容器的方法
        ConfigurableApplicationContext context = new ClassPathXmlApplicationContext("spring-lifecycle.xml");
        User user = context.getBean(User.class);
        System.out.println(user);
        context.close();
    }

}
