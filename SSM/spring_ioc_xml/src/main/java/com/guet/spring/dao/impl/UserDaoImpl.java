package com.guet.spring.dao.impl;

import com.guet.spring.dao.UserDao;

/**
 * @Author: zengyufeng
 * @DateTime: 2023/8/15 17:38
 * @Description: TODO
 **/
public class UserDaoImpl implements UserDao {

    @Override
    public void saveUser() {
        System.out.println("保存成功");
    }
}
