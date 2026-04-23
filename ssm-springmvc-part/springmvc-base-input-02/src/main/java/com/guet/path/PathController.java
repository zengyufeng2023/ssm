package com.guet.path;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

/**
 * Author zengyufeng
 * Date 2023/8/24 22:08
 * Description 路径参数演示
 */

@Controller
@RequestMapping("path")
@ResponseBody
public class PathController {

    /**
     * path /账号/密码
     * <p>
     * 动态路径设计{key}=*{ key}在形参列表获取传入的参数
     * 接受路径参数String account, String password ->接受param格式参数必须使用@PathVariable
     *
     * @param username
     * @param password
     * @return
     */
    @RequestMapping("{account}/{password}")
    public String login(@PathVariable(value = "account") String username, @PathVariable String password) {
        System.out.println("username = " + username + ", password = " + password);
        return "username = " + username + ", password = " + password;
    }

}
