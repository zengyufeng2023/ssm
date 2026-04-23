package com.guet.spring.test;

import com.alibaba.druid.pool.DruidDataSource;
import org.junit.Test;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.sql.SQLException;

/**
 * @Author: zengyufeng
 * @DateTime: 2023/8/12 13:18
 * @Description: TODO
 **/
public class DataSourceTest {

    @Test
    public void testDataSource() throws SQLException {
       ApplicationContext context = new ClassPathXmlApplicationContext("spring-datasource.xml");
        DruidDataSource dataSource = context.getBean(DruidDataSource.class);
        System.out.println(dataSource.getConnection());
    }

}
