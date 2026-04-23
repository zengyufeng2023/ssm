package com.guet.json;

import com.guet.pojo.User;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

/**
 * Author zengyufeng
 * Date 2023/8/26 10:25
 * Description
 *
 * @ResponseBody数据直接放入响应体返回!也不会在走视图解析器快速查找视图，转发和重定向都不生效了!
 */
@RequestMapping("json")
@RestController
public class JsonController {

    @GetMapping("data")
    public User data() {
        User user = new User();
        user.setName("dogs");
        user.setAge(19);
        return user;
    }

    @GetMapping("data1")
    public List<User> data1() {
        User user = new User();
        user.setName("dogs");
        user.setAge(19);
        List<User> users = new ArrayList<>();
        users.add(user);
        return users;

    }

}
