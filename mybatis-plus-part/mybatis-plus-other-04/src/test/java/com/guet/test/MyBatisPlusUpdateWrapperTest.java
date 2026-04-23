package com.guet.test;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.guet.mapper.UserMapper;
import com.guet.pojo.User;
import org.junit.jupiter.api.Test;
import org.junit.platform.commons.util.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

/**
 * Author zengyufeng
 * Date 2023/9/14 16:14
 * Description TODO
 */
@SpringBootTest
public class MyBatisPlusUpdateWrapperTest {

    @Autowired
    private UserMapper userMapper;

    @Test
    public void test04() {

        QueryWrapper<User> querywrapper = new QueryWrapper<>();
        querywrapper.gt("age", 20).like("name", "a")
            .or().isNotNull("email").isNull("email");
        User user = new User();
        user.setAge(88);
        user.setEmail(null);
        userMapper.update(user, querywrapper);

    }

    /**
     * Queryllrapper修改【条件】
     * 1.准备要修改的实体类数据
     * 2.不能改为nulll
     * <p>
     * Updatewrapper修改【条件，修改】
     * 1.直接携带修改数据set("列名","值")
     * 2.指定任意修改值set("列明" , nuLL)
     */
    @Test
    public void test05() {

        UpdateWrapper<User> userUpdateWrapper = new UpdateWrapper<>();
        userUpdateWrapper.gt("age", 20).like("name", "a")
            .or().isNotNull("email").isNull("email")
            .set("email", null).set("age", 99);
        userMapper.update(null, userUpdateWrapper);

    }

}
