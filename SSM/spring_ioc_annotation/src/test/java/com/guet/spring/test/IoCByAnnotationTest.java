package com.guet.spring.test;

import com.guet.spring.controller.UserController;
import com.guet.spring.dao.UserDao;
import com.guet.spring.service.UserService;
import org.junit.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * @Author: zengyufeng
 * @DateTime: 2023/8/15 21:28
 * @Description: TODO
 **/

/**
 * @Component：将类标识为普通组件
 * @Controller：将类标识为控制层组件
 * @Service：将类标识为业务层组件
 * @Repository：将类标识为持久层组件
 *
 * 通过注解+扫描所配置的bean的id，默认值为类的小驼峰，即类名的首字母为小写的结果
 * 可以通过标识组件的注解的value属性值bean的自定义的id
 *
 * @Autowired:实现自动装配功能的注解
 * 1、注解能够标识的位置
 * a->标识在成员变量上，此时不需要设置成员变量的set方法
 * b->标识在set方法上
 * c->标识在为当前成员变量赋值的有参构造上
 * 2、@Autowired注解的原理
 * a->默认通过byType的方式，在IOC容器中通过类型匹配某个bean为属性赋值
 * b->若有多个匹配类型的bean，此时会自动转换为byName的方式实现自动装配的效果
 * 即将要赋值的属性的属性名作为bean的id匹配某个bean为属性赋值
 * c->若byType和byName的方式都无法实现自动装配，即IoC容器中有多个类型匹配的bean
 * 且这些bean的id和要赋值的属性的属性名都不一致，此时抛异常:NouniqueBeanDefinitionException
 * d->此时可以在要赋值的属性上，添加一个注解@Qualifier
 * 通过该注解的value属性值，指定某个bean的id，将这个bean为属性
 */
public class IoCByAnnotationTest {

    @Test
    public void test(){
        ApplicationContext context = new ClassPathXmlApplicationContext("spring-ioc-annotation.xml");
        UserController userController = context.getBean("controller",UserController.class);
       /* System.out.println(userController);
        UserService userService = context.getBean("userServiceImpl",UserService.class);
        System.out.println(userService);
        UserDao userDao = context.getBean("userDaoImpl",UserDao.class);
        System.out.println(userDao);*/
        userController.saveUser();
    }

}
