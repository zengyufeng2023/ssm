package com.guet.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.mvc.method.annotation.RequestMappingHandlerAdapter;
import org.springframework.web.servlet.mvc.method.annotation.RequestMappingHandlerMapping;

/**
 * Author zengyufeng
 * Date 2023/8/24 16:14
 * Description 项目的配置类, controller handLerMapping handlerAdapater加入ioc容器
 */

@EnableWebMvc //handlerAdapater配置了json转换器
@Configuration
@ComponentScan("com.guet.header")
public class MvcConfig {

    /*@Bean
    public RequestMappingHandlerMapping handlerMapping(){
        return new RequestMappingHandlerMapping();
    }

    @Bean
    public RequestMappingHandlerAdapter handlerAdapter(){
        return new RequestMappingHandlerAdapter();
    }*/

}
