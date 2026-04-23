package com.guet.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.guet.mapper.UserMapper;
import com.guet.pojo.User;
import com.guet.service.UserService;
import org.springframework.stereotype.Service;

/**
 * Author zengyufeng
 * Date 2023/9/13 21:20
 * Description TODO
 */
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {
}
