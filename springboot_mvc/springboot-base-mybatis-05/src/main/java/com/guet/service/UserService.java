package com.guet.service;

import com.guet.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Author zengyufeng
 * Date 2023/9/11 21:15
 * Description TODO
 */
@Service
public class UserService {

    @Autowired
    private UserMapper userMapper;

    @Transactional
    public void delete() {
        int rows = userMapper.delete(1);
        System.out.println("rows: " + rows);
        //int i = 1 / 0;
    }

}
