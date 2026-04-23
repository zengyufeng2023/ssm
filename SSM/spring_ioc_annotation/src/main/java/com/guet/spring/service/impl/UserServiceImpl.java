package com.guet.spring.service.impl;

import com.guet.spring.dao.UserDao;
import com.guet.spring.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

/**
 * @Author: zengyufeng
 * @DateTime: 2023/8/15 21:26
 * @Description: TODO
 **/

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    //@Qualifier("userDaoImpl")
    private UserDao userDao;

    @Override
    public void saveUser() {
        userDao.saveUser();
    }
}
