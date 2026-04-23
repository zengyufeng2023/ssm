package com.guet.pojo;

import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Author zengyufeng
 * Date 2023/9/11 11:23
 * Description
 * 卖取配置的方式i:@Vaiue
 * 直接可以在属性上添加即可@Value( key必须写全了)@vaLue只能读取单个值化量配置读取:
 * @ConfiqurationProperties(prefix = "zwf.user")通用前缀
 * 实体类
 *   属性名 = 最后一个key的值
 *   优势一：不用逐一读取
 *   优势二：可以给集合类型赋值
 */

@Data
@Component
@ConfigurationProperties(prefix = "zyf.user")
public class User {

    //@Value("${zyf.user.username}")
    private String username;
    //@Value("${zyf.user.password}")
    private String password;
    //@Value("${zyf.user.gfs}")
    private List<String> gfs;

}
