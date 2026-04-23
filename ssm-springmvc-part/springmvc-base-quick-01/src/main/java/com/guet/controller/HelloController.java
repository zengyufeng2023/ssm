package com.guet.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

/**
 * @Author zengyufeng
 * @Date 2023/8/23 21:16
 * @Description:
 */
@Controller
public class HelloController {

    @RequestMapping("springmvc/hello")//对外访问的地址到handLerMapping注册的注触
    @ResponseBody //直接返回字符串给前端，不找视图解析器
    public String hello(){
        System.out.println("HelloController.hello");
       //返回给前端
        return "hello springmvc!";
    }

}
