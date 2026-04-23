package com.guet.mybatis.mapper;

import com.guet.mybatis.pojo.User;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * @Author: zengyufeng
 * @DateTime: 2023/8/7 15:58
 * @Description: TODO
 **/
public interface SpecialSQLMapper {

    /**
     * 通过用户名模糊查询用户信息
     * @param dim
     * @return
     */
    List<User> getUserByLike(@Param("dim") String dim);

    /**
     * 批量删除
     * @param ids
     */
    void deleteMoreUser(@Param("ids") String ids);

    /**
     * 动态设置表名，查询用户信息
     * @param tableName
     * @return
     */
    List<User> getUserList(@Param("tableName") String tableName);

    /**
     * 添加用户信息，并获取自增的主键
     * @param user
     */
    void insertUser(User user);
}
