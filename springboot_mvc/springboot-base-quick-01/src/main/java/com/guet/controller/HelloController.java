package com.guet.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Author zengyufeng
 * Date 2023/9/11 10:30
 * Description TODO
 */
@RestController
@RequestMapping("hello")
public class HelloController {

    @Value("${zyf.name}")
    private String name;

    @GetMapping("boot")
    public String hello(){
        System.out.println(name);
        return "hello springboot3";
    }

}
