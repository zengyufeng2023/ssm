package com.guet;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import org.springframework.web.WebApplicationInitializer;

/**
 * @Author zengyufeng
 * @Date 2023/8/24 11:19
 * @Description
 */
public class Main implements WebApplicationInitializer {

    @Override
    public void onStartup(ServletContext servletContext) throws ServletException {
        //每当web项目启动，就会自动调用该接口的onStatup
        System.out.println("Main.onStartup");

    }
}
