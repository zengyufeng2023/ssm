package com.guet.test;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.guet.mapper.UserMapper;
import com.guet.pojo.User;
import com.guet.service.UserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.List;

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
    public void testPage() {

        Page<User> page = new Page<>(1, 2);
        userMapper.selectPage(page, null);


        long current = page.getCurrent();
        long size = page.getSize();
        List<User> records = page.getRecords();
        long total = page.getTotal();
    }

    @Test
    public void testMyPage() {

        Page<User> page = new Page<>(1, 2);
        userMapper.queryByAge(page, 1);
        long current = page.getCurrent();//页码
        System.out.println("current = " + current);
        long size = page.getSize();//页面容量
        System.out.println("size = " + size);
        List<User> records = page.getRecords();//当前页面数据
        System.out.println("records = " + records);
        long total = page.getTotal();//总条数
        System.out.println("total = " + total);

    }

    @Test
    public void testDelete() {

        userMapper.delete(null);

    }

}
