package com.guet.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.guet.pojo.User;
import com.guet.service.UserService;
import com.guet.mapper.UserMapper;
import org.springframework.stereotype.Service;

/**
 * @author zengyufeng
 * @description 针对表【user】的数据库操作Service实现
 * @createDate 2023-09-16 20:48:08
 */
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User>
    implements UserService {

}




