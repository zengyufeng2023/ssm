package com.guet.test;

import com.guet.mapper.UserMapper;
import com.guet.pojo.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * Author zengyufeng
 * Date 2023/9/15 16:23
 * Description TODO
 */
@SpringBootTest
public class MyBatisPlusTableIdTest {

    @Autowired
    private UserMapper userMapper;

    //雪花算法
    @Test
    public void test1(){
        User user = new User();
        user.setName("bella");
        user.setAge(20);
        user.setEmail("12345@qq.com");
        userMapper.insert(user);

    }

}
