package com.guet.controller;

import com.guet.pojo.User;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.rmi.registry.Registry;
import java.util.HashMap;
import java.util.Map;

/**
 * Author zengyufeng
 * Date 2023/8/30 10:31
 * Description TODO
 */
@ResponseBody
@Controller
@RequestMapping("user")
public class UserController {

    /**
     * 接收用户数据。用户有校验注解
     * 步骤1:实体类属性添加校验注解
     * 步骤2:handler(@Validated实体类对象)
     * 细节:
     * param / json校验注解都有效果json参数-@RequestBody
     *
     * 如果，不符合校验规则，直接向前端抛出异常!
     * 接收错误绑定信息!自定义返回结果!约定:参数错误->{code:400} ->前端捕捉错误绑定错误信息:
     * 1. handLer(校验对象,BindingResult result)要求: bindingResult必须紧挨着校验对象
     * 2.bindingresult获取绑定错误
     *
     * @param user
     * @return
     */
    @PostMapping("register")
    public Object register(@Validated @RequestBody User user, BindingResult result) {
        if (result.hasErrors()) {
            Map data = new HashMap();
            data.put("code",400);
            data.put("msg","参数校验异常！");
            return data;
        }
        System.out.println("user = " + user);
        return user;
    }

    @GetMapping("data")
    public String data() {
        //空指针异常
        String name = null;
        //name.toString();//NullPointerException
        System.out.println("UserController.data");
        return "ok";
    }

    @GetMapping("data1")
    public String data1() {
        //算数异常
        //int i = 1 / 0;//ArithmeticException
        System.out.println("UserController.data1");
        return "ok";
    }

}
