package com.guet.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.guet.pojo.User;
import org.apache.ibatis.annotations.Param;

/**
 * Author zengyufeng
 * Date 2023/9/12 20:30
 * Description TODO
 */
public interface UserMapper extends BaseMapper<User> {

    //根据年龄参数查询，并且分页
    IPage<User> queryByAge(IPage<User> page, @Param("age") Integer age);
}
