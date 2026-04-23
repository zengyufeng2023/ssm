package com.guet.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Author zengyufeng
 * Date 2023/9/11 16:26
 * Description TODO
 */
@RestController
public class HelloController {

    @GetMapping("hello")
    public String ret(){
        return "hello";
    }

}
