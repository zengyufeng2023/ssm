package com.guet.config;

import com.guet.interceptor.MyInterceptor;
import com.guet.interceptor.MyInterceptor1;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.*;

/**
 * Author zengyufeng
 * Date 2023/8/25 20:00
 * Description mvc组件的配置类
 */
@Configuration
@ComponentScan(basePackages = {"com.guet.controller", "com.guet.error"})
@EnableWebMvc
public class MvcConfig implements WebMvcConfigurer {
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

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        //方案一：拦截全部请求
        //registry.addInterceptor(new MyInterceptor());
        //方案二：指定地址拦截
        //registry.addInterceptor(new MyInterceptor()).addPathPatterns("/user/**");
        //方案三:排除拦截排除的地址应该在拦截地址内部
        //registry.addInterceptor(new MyInterceptor()).addPathPatterns("/user/**").excludePathPatterns("user/data1");
        registry.addInterceptor(new MyInterceptor());
        registry.addInterceptor(new MyInterceptor1());
    }
}
