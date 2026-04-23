package com.guet.param;

import com.guet.pojo.User;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

/**
 * @Author zengyufeng
 * @Date 2023/8/24 16:06
 * @Description
 */
@Controller
@RequestMapping("param")
public class ParamController {

    /**
     * 直接接收
     * param/data?name=root&age=18
     * 形参列表,填写对应名称的参数即可!请求参数名=形参参数名即可!
     * 1．名称相同 2.可以不传递不报错
     *
     * @param name
     * @param age
     * @return
     */

    @RequestMapping("data")
    @ResponseBody
    public String data(String name, int age) {
        System.out.println("name = " + name + ", age = " + age);
        return "name = " + name + ", age = " + age;
    }


    /**
     * 注解指定
     * 指定任意的请求参数名要求必须传递要求不必须传递给与一个默认值
     * /param/ datal?account=root&page=1
     * account必须传递page可以不必须传递，如果不传递默认值就是1
     *
     * @RequestParam --> 形参列表﹑指定请求参数名或者是否必须传递或者非必须传递设置默认值
     * 用法:
     * @RequestParam(vaLue = "指定请求参数名,如果形参名和请求参数名一致，可以省略!",
     * required = false前端是否必须传递此参数，默认是必须，不传400异常!
     * defaultValue="1”当非必须传递false ,可以设置默认值)
     */
    @GetMapping("data1")
    @ResponseBody
    public String data1(@RequestParam(value = "account") String uaername,
                        @RequestParam(required = false, defaultValue = "1") int page) {
        System.out.println("uaername = " + uaername + ", page = " + page);
        return "uaername = " + uaername + ", page = " + page;
    }

    /**
     * param/data2?hbs=吃&hbs=喝&hbs=学习
     * 不加注解@RequestParam 将 hbs对应的一个字符串直接赋值给集合!类型异常!
     * 加了注解，经理就会将集合add加入对应的字符串
     *
     * @param hbs
     * @return
     */
    @GetMapping("data2")
    @ResponseBody
    public String data2(@RequestParam List<String> hbs) {
        System.out.println("hbs = " + hbs);
        return "ok";
    }

    /**
     * 使用实体对象接值用户注册（用户的信息) ->对应的实体类 ->插入到数据库表
     * param/ data3?name=二狗子&age=18准备一个对应属性和get/set万法的实体类即可! ->形参列表声明对象参数即可 !
     *
     * @param user
     * @return
     */
    @GetMapping("data3")
    @ResponseBody
    public String data3(User user) {
        System.out.println("user = " + user);
        return user.toString();
    }

}
