package com.guet.spring.test;

import com.guet.spring.pojo.Student;
import org.junit.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * @Author: zengyufeng
 * @DateTime: 2023/8/14 22:10
 * @Description: TODO
 **/
public class ScopeTest {

    @Test
    public void testScope() {
        ApplicationContext context = new ClassPathXmlApplicationContext("spring-scope.xml");
        Student student1 = context.getBean(Student.class);
        Student student2 = context.getBean(Student.class);
        System.out.println(student1 == student2);
    }
}
