package com.guet.spring.dao.impl;

import com.guet.spring.dao.UserDao;
import org.springframework.stereotype.Repository;

/**
 * @Author: zengyufeng
 * @DateTime: 2023/8/15 21:27
 * @Description: TODO
 **/

@Repository
public class UserDaoImpl implements UserDao {
    @Override
    public void saveUser() {
        System.out.println("保存成功");
    }
}
