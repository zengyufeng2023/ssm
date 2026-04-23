package com.guet.test;

import com.guet.mapper.UserMapper;
import com.guet.pojo.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

/**
 * Author zengyufeng
 * Date 2023/9/12 20:32
 * Description TODO
 */
@SpringBootTest
public class SpringBootMybatisPlusTest {

    @Autowired
    private UserMapper userMapper;

    @Test
    public void test(){
        List<User> users = userMapper.selectList(null);
        System.out.println("users = " + users);
    }

}
