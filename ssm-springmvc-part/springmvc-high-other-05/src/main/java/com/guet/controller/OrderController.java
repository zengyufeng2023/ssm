package com.guet.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Author zengyufeng
 * Date 2023/8/30 12:14
 * Description TODO
 */
@RestController
@RequestMapping("order")
public class OrderController {

    @GetMapping("data")
    public String data() {
        String name = null;
        //name.toString();//NullPointerException
        System.out.println("UserController.data");

        return "ok";
    }

    @GetMapping("data1")
    public String data1() {
        System.out.println("UserController.data1");
        return "ok";
    }

}
