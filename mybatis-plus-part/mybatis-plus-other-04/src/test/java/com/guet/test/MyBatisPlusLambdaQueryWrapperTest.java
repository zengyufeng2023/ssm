package com.guet.test;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.guet.mapper.UserMapper;
import com.guet.pojo.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

/**
 * Author zengyufeng
 * Date 2023/9/14 20:50
 * Description TODO
 */
@SpringBootTest
public class MyBatisPlusLambdaQueryWrapperTest {

    @Autowired
    private UserMapper userMapper;

    @Test
    public void test01() {
        QueryWrapper<User> querywrapper = new QueryWrapper<>();
        //链式调用
        querywrapper.like("name", "a").between("age", 20, 30).
            isNotNull("email");

        LambdaQueryWrapper<User> lambdaQueryWrapper = new LambdaQueryWrapper<>();
        lambdaQueryWrapper.like(User::getName, "a")
            .between(User::getAge, 20, 30)
            .isNotNull(User::getEmail);
        List<User> users = userMapper.selectList(lambdaQueryWrapper);
    }

    @Test
    public void test05() {

        UpdateWrapper<User> userUpdateWrapper = new UpdateWrapper<>();
        userUpdateWrapper.gt("age", 20).like("name", "a")
            .or().isNotNull("email").isNull("email")
            .set("email", null).set("age", 99);

        LambdaUpdateWrapper<User> lambdaUpdateWrapper = new LambdaUpdateWrapper<>();
        lambdaUpdateWrapper.gt(User::getAge,20)
            .like(User::getName, "a")
            .or().isNull(User::getEmail)
            .set(User::getEmail, null)
            .set(User::getAge, 99);
        userMapper.update(null, userUpdateWrapper);

    }
}
