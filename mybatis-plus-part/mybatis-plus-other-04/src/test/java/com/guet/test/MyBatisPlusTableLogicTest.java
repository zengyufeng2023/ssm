package com.guet.test;

import com.guet.mapper.UserMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * Author zengyufeng
 * Date 2023/9/15 20:34
 * Description TODO
 */
@SpringBootTest
public class MyBatisPlusTableLogicTest {

    @Autowired
    private UserMapper userMapper;

    @Test
    public void test1() {
        userMapper.deleteById(1);

        userMapper.selectList(null);
    }

}
