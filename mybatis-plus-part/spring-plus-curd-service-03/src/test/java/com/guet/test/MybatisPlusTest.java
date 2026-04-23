package com.guet.test;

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
    private UserService userService;

    @Test
    public void test_save() {
        ArrayList<User> list = new ArrayList<>();
        User user = new User();
        user.setAge(11);
        user.setEmail("1234@outlook.com");
        user.setName("撸撸");
        list.add(user);

        User user1 = new User();
        user1.setAge(14);
        user1.setEmail("7234@outlook.com");
        user1.setName("aa");
        list.add(user1);
        boolean b = userService.saveBatch(list);
        System.out.println("b = " + b);
    }

    @Test
    public void test_savaOrUpdate() {
        User user = new User();
        user.setAge(11);
        user.setEmail("1234@outlook.com");
        user.setName("撸撸11");
        userService.saveOrUpdate(user);
    }

    @Test
    public void test_remove() {
        boolean b = userService.removeById(1702137266826231809L);
        System.out.println("b = " + b);
    }

    @Test
    public void test_update() {
        User user = new User();
        user.setId(1L);
        user.setAge(11);
        user.setEmail("1234@outlook.com");
        user.setName("撸撸11");
        userService.saveOrUpdate(user);
    }

    @Test
    public void test_getOrList() {
        User byId = userService.getById(1L);
        List<User> list = userService.list(null);
    }

}
