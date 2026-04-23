package com.guet.test;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.guet.mapper.UserMapper;
import com.guet.pojo.User;
import org.junit.jupiter.api.Test;
import org.junit.platform.commons.util.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

/**
 * Author zengyufeng
 * Date 2023/9/14 16:14
 * Description TODO
 */
@SpringBootTest
public class MyBatisPlusQueryWrapperTest {

    @Autowired
    private UserMapper userMapper;

    @Test
    public void test01() {
        QueryWrapper<User> querywrapper = new QueryWrapper<>();
        //动态调用wrapper的方法完成凭借
        querywrapper.like("name", "a");
        querywrapper.between("age", 20, 30);
        querywrapper.isNotNull("email");
        //链式调用
        querywrapper.like("name", "a").between("age", 20, 30).isNotNull("email");
        List<User> users = userMapper.selectList(querywrapper);
    }

    @Test
    public void test02() {

        QueryWrapper<User> querywrapper = new QueryWrapper<>();
        querywrapper.orderByDesc("age").orderByAsc("id");
        List<User> users = userMapper.selectList(querywrapper);
    }

    @Test
    public void test03() {

        QueryWrapper<User> querywrapper = new QueryWrapper<>();
        querywrapper.isNotNull("email");
        userMapper.delete(querywrapper);
    }

    @Test
    public void test04() {

        QueryWrapper<User> querywrapper = new QueryWrapper<>();
        querywrapper.gt("age", 20).like("name", "a")
            .or().isNotNull("email").isNull("email");
        User user = new User();
        user.setAge(88);
        user.setEmail("heahe");
        userMapper.update(user, querywrapper);
    }

    @Test
    public void test05() {

        QueryWrapper<User> querywrapper = new QueryWrapper<>();
        querywrapper.gt("id", 1L);
        querywrapper.select("name", "age");
        userMapper.selectList(querywrapper);
    }

    @Test
    public void test06() {

        QueryWrapper<User> querywrapper = new QueryWrapper<>();
        String name = "bella";
        Integer age = 19;
       /* if (StringUtils.isNotBlank(name)) {
            querywrapper.eq("name", name);
        }
        if (age != null && age > 18) {
            querywrapper.eq("age", age);
        }*/
        //每个方法都会有一个boolean condition,允许我们第一位放一个比较表达式true整个条件生效false 不生效
        querywrapper.eq(StringUtils.isNotBlank(name),"name", name);
        querywrapper.eq(age != null && age > 18,"age", age);
        userMapper.selectList(querywrapper);
    }

}
