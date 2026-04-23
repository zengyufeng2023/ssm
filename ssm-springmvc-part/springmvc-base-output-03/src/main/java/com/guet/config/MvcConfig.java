package com.guet.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.DefaultServletHandlerConfigurer;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.config.annotation.ViewResolverRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Author zengyufeng
 * Date 2023/8/25 20:00
 * Description mvc组件的配置类
 */
@Configuration
@ComponentScan("com.guet.json")
@EnableWebMvc
public class MvcConfig implements WebMvcConfigurer {

    /**
     * handLerMapping handLerAdapter json转化器
     * 试图解析器，指定前后锥
     *
     * @param registry
     */
    @Override
    public void configureViewResolvers(ViewResolverRegistry registry) {
        // registry可以快速添加前后缀
        registry.jsp("/WEB-INF/views/", ".jsp");
    }

    /**
     * 开启静态资源查找
     * dispatcherServLet -> handLerMapping找有没有对应的handLer ->【没有->找有没有静态资源】
     *
     * @param configurer
     */
    @Override
    public void configureDefaultServletHandling(DefaultServletHandlerConfigurer configurer) {
        configurer.enable();

    }
}
