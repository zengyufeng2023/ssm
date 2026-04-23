package com.guet.spring.controller;

import com.guet.spring.service.UserService;

/**
 * @Author: zengyufeng
 * @DateTime: 2023/8/15 17:36
 * @Description: TODO
 **/
public class UserController {

    private UserService userService;

    public UserService getUserService() {
        return userService;
    }

    public void setUserService(UserService userService) {
        this.userService = userService;
    }

    public void saveUser() {
        userService.saveUser();
    }
}
