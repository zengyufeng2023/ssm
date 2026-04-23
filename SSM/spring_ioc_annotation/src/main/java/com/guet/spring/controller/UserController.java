package com.guet.spring.controller;

import com.guet.spring.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Controller;

/**
 * @Author: zengyufeng
 * @DateTime: 2023/8/15 21:24
 * @Description: TODO
 **/

@Controller("controller")
public class UserController {

    @Autowired
    //@Qualifier("userServiceImpl")
    private UserService userService;

    /*public UserController(UserService userService) {
        this.userService = userService;
    }*/

    public void saveUser(){
        userService.saveUser();
    }

   /* public void setUserService(UserService userService) {
        this.userService = userService;
    }*/
}
