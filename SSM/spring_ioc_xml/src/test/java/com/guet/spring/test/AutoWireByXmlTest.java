package com.guet.spring.test;

import com.guet.spring.controller.UserController;
import org.junit.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * @Author: zengyufeng
 * @DateTime: 2023/8/15 17:49
 * @Description: TODO
 **/
public class AutoWireByXmlTest {

    /**
     * 自动装配:
     * 根据指定的策略，在IoC容器中匹配某个bean，自动为bean中的类类型的属性或接口类型的属性赋值
     *自动装配的策略:
     * no，default:表示不装配，即Dean中的属性不会自动匹配某个bean为属性赋值，此时属性使用默认值
     * byType:根据要赋值的属性的类型，在IOC容器中匹配某个bean，为属性赋值
     *注意:
     * a>若通过类型没有找到任何一个类型匹配的bean，此时不装配，属性使用默认值
     * b>若通过类型找到了多个类型匹配的bean，此时会抛出异常:NoUniqueBeanDefinitionException
     * 总结:当使用byType实现自动装配时，IOC容器中有且只有一个类型匹配的bean能够为属性赋值
     *
     */

    @Test
    public void testAutoWire(){
        ApplicationContext context = new ClassPathXmlApplicationContext("spring-autowire-xml.xml");
        UserController userController = context.getBean(UserController.class);
        userController.saveUser();
    }

}
