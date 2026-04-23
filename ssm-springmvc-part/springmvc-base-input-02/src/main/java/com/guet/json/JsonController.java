package com.guet.json;

import com.guet.pojo.Person;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

/**
 * Author zengyufeng
 * Date 2023/8/24 22:25
 * Description TODO
 */

@RequestMapping("json")
@Controller
@ResponseBody
public class JsonController {

    /**
     * data ->请求体 post {name , age , gender}前端-》json ->415不支持数据类型呢??
     * 原因: Java原生的api,只支持路径参数和param参数 request.getParameter( "key" ); param不支持json
     * json就是前端的格式
     * @param person
     * @return
     */
    @PostMapping("data")
    public String data(@RequestBody Person person) {
        System.out.println("person = " + person);
        return person.toString();
    }

}
