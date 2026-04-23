package com.guet.mybatis.mapper;

import com.guet.mybatis.pojo.User;
import org.apache.ibatis.annotations.MapKey;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * @Author: zengyufeng
 * @DateTime: 2023/8/5 16:33
 * @Description: TODO
 **/
public interface SelectMapper {

    /**
     * 若sql语句查询结果为多条时，一定不能以实体类类型做为方法的返回值
     * 否则会抛出TooManyResultsException
     * 若sql语句查询的的结果为一条时，此时可以以实体类类型和list集合作为方法的返回值
     */

    /**
     * 根据id查询用户信息
     * @param id
     * @return
     */
    User getUserById(@Param("id") Integer id);

    /**
     * 查询所有用户信息
     * @return
     */
    List<User> getAllUser();

    /**
     *查询用户总数量
     * @return
     */
    Integer getCount();

    /**
     * 根据id查询用户信息，放到map
     * @return
     */
    Map<String,Object> getUserByIdToMap(@Param("id") Integer id);

    /**
     * 查询所有的用户信息为map集合
     * 若查询的数据多条时，并且将每条数据装换为map集合
     * 1、将mapper接口的方法返回值设置为泛型的map的list集合
     * 2、将每条数据装换位map集合放在一个damap中，但必须通过@MapKey注解
     * 将查询的某个字段值作为大的map值
     * @return
     */
//    List<Map<String,Object>> getAllUserToMap();
    @MapKey("id")
    Map<String,Object> getAllUserToMap();


}
