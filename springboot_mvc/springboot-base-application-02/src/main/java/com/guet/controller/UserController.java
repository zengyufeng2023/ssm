package com.guet.controller;

import com.guet.pojo.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Author zengyufeng
 * Date 2023/9/11 11:30
 * Description TODO
 */
@RestController
@RequestMapping("user")
public class UserController {

    @Autowired
    private User user;

    @GetMapping("show")
    public User show(){
        return user;
    }

}
