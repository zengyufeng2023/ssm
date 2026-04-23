package com.guet;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Author zengyufeng
 * Date ${DATE} ${TIME}
 * Description TODO
 */
@SpringBootApplication
@MapperScan("com.guet.mapper")
public class Main {
    public static void main(String[] args) {
        SpringApplication.run(Main.class,args);
    }
}