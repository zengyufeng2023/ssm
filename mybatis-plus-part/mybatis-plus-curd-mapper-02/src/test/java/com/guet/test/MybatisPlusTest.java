package com.guet.test;

import com.guet.mapper.UserMapper;
import com.guet.pojo.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Author zengyufeng
 * Date 2023/9/12 20:32
 * Description TODO
 */

@SpringBootTest
public class MybatisPlusTest {

    @Autowired
    private UserMapper userMapper;

    @Test
    public void test_insert() {
        User user = new User();
        user.setAge(44);
        user.setName("qq");
        user.setEmail("qqqqqq");
        int row = userMapper.insert(user);
    }

    @Test
    public void test_delete() {
        int rows = userMapper.deleteById(1701797103042392065L);
        System.out.println("rows = " + rows);
        Map param = new HashMap<>();
        param.put("age", 20);
        int i = userMapper.deleteByMap(param);
        System.out.println("i = " + i);
    }

    @Test
    public void test_select() {
        User user = userMapper.selectById(1);
        System.out.println("user = " + user);
        List<Long> ids = new ArrayList<>();
        ids.add(1L);
        ids.add(2L);
        List<User> users = userMapper.selectBatchIds(ids);
        System.out.println("users = " + users);
    }

}
