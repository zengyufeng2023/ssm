package com.guet.spring.factory;

import com.guet.spring.pojo.User;
import org.springframework.beans.factory.FactoryBean;

/**
 * @Author: zengyufeng
 * @DateTime: 2023/8/15 17:16
 * @Description: FactoryBean时一个接口，需要创建一个类来实现该接口
 * 其中有三个方法
 * getObject()：通过一个对象交给ioc容器管理
 * getObjectType()：设置所提供对象的类型
 * isSingleton()：所提供的对象是否单例
 * 当FactoryBean的实现配置为bean时，会将当前类中getObject()所返回的对象交给ioc容器管理
 **/
public class UserFactoryBean implements FactoryBean<User> {
    @Override
    public User getObject() throws Exception {
        return new User();
    }

    @Override
    public Class<?> getObjectType() {
        return User.class;
    }
}
