package com.guet.mapper;
import java.util.List;
import org.apache.ibatis.annotations.Param;
import java.util.Collection;

import com.guet.pojo.User;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
* @author zengyufeng
* @description 针对表【user】的数据库操作Mapper
* @createDate 2023-09-16 20:48:08
* @Entity com.guet.pojo.User
*/
public interface UserMapper extends BaseMapper<User> {

    //批量插入
    int insertBatch(@Param("userCollection") Collection<User> userCollection);

    //查询
    List<User> selectByNameAndAgeOrderById(@Param("name") String name, @Param("age") Integer age);

}




