package com.guet.requestmapping;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

/**
 * @Author zengyufeng
 * @Date 2023/8/24 11:40
 * @Description
 */
@Controller
@RequestMapping("user")
public class UserController {

    /**
     * @return
     * @lwebServLet("必须使用/开头")
     * @RequestMappinq(不要必须使用/开头) user/Login/user/Login
     * 1．精准地址「一个!多个]/user/Login {"地址l","地址2"}
     * 2．支持模糊* 任意一层字符串│**任意层任意字符串
     * /user/* -> user/auser/ aaaaa可以/user/a/b 不行/user/** -> user user/auser/a/a/a/ a/a/ a
     * 3．类上和方法上添加@RequestMapping的区别
     * 类上提取通用的访问地址
     * 方法上是具体的handLer地址访问:类地址＋方法地址即可
     * 4．请求方式指定
     * 客户端->http (get / post / put / delete ) -> ds ->handLer
     * 默认情况:@RequestNapping(" login")主要地址正确,任何请求方式都可以访问指定请求方式:
     * method = {RequestNethod.GET,RequestMethod.POST}
     * 不符合请求方式:会出现405异常
     */

    @RequestMapping
    @GetMapping//get请求地址
    public String index() {
        return null;
    }

    @RequestMapping(value = "login", method = RequestMethod.POST)
    @PostMapping("login")
    public String login() {
        return null;
    }

    @RequestMapping(value = "register", method = {RequestMethod.GET, RequestMethod.POST})
    public String register() {
        return null;
    }

}
