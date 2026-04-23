package com.guet.spring.service.impl;

import com.guet.spring.dao.UserDao;
import com.guet.spring.service.UserService;

/**
 * @Author: zengyufeng
 * @DateTime: 2023/8/15 17:37
 * @Description: TODO
 **/
public class UserServiceImpl implements UserService {

    private UserDao userDao;

    public UserDao getUserDao() {
        return userDao;
    }

    public void setUserDao(UserDao userDao) {
        this.userDao = userDao;
    }

    @Override
    public void saveUser() {
        userDao.saveUser();
    }
}
