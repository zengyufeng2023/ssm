package com.guet.mybatis.mapper;

import com.guet.mybatis.pojo.User;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * @Author: zengyufeng
 * @Description: Mybatis获取参数的两种方式：#{}和${}
 * #{}的本质是占位符赋值，${}的本质是字符串拼接
 * 1、若mapper接口方法的参数为单个的字面量类型
 * 此时可以通过#{}和秘{}子以任意的内容获取参数值，一定要注意${(}的单引号问题
 * 2、若mapper接口方法的参数为多个的字面量类型
 * 此时办yBatis会将参数放在map集合中，以两种方式存储数据a>以arge , arg1...为键，以参数为值
 * a->以arge , arg1...为键，以参数为值
 * b->param1,param2...为键，以参数为值
 * 因此，只需要通过#{}和{}访问map集合的键，就可以获取相对应的值,一定要注意${}的单引号问题
 * 3、若mapper接口中的方法参数为单个的字面量类型
 * 此时可以使用${}和#{}以任意的名称获取参数的值，注意${}需要手动加单引号
 * 4、若mapper接口中的方法参数为实体类对象时
 * 此时可以使用${}和#{}，通过访问实体类对象中的属性名获取属性值，注意${}需要手动加单引号
 * 5，可以在mapper接口方法的参数上设置@Param注解
 * 此ByBatis会将这些参数放在map中，以两种方式进行存储
 * a->以@Param注解的value属性值为键，以参数为值
 * b->以param1 , param2...为键，以参数为值
 * 只需要通过#{}和${}访问map集合的键，就可以获取相对应的值，一定要注意{}的单引号问题
 * @DateTime: 2023/8/2 21:44
 **/
public interface UserMapper {
    /**
     * 根据用户名查询用户信息
     * @param username
     * @return
     */
    List<User> getUserByUsername(String username);

    /**
     * 验证登录
     * @param username
     * @param password
     * @return
     */
    List<User> checkLogin(String username ,String password);

    /**
     *验证登录，map
     * @param map
     * @return
     */
   User checkLoginByMap(Map<String,Object>map);

    /**
     * 添加用户信息
     * @param user
     */
   void insertUser(User user);

    /**
     * 验证登录，使用@param
     * @param username
     * @param password
     * @return
     */
   User checkLoginByParam(@Param("username") String username, @Param("password") String password);

}
