package com.guet.mapper;

import com.guet.pojo.User;

import java.util.List;

/**
 * Author zengyufeng
 * Date 2023/9/11 20:44
 * Description TODO
 */
public interface UserMapper {

    List<User> queryAll();

    int delete(int i);
}
