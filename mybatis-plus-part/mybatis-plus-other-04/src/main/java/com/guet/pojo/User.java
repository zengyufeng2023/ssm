package com.guet.pojo;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

/**
 * Author zengyufeng
 * Date 2023/9/12 20:29
 * Description TODO
 */
//@TableName("t_user")//可以不加，使用实体类的名字作为表名!忽略大小写
        //BaseMapper -> User实体类-》实体类的名 ->表名数据库操作
        // 当数据库的表名和实体类命名不同〈（忽略大小写)，使用@TableName注解指定表名

@Data
public class User {

        /**
         * 默认:雪花算法1．数据库主键bigint / varchar(64)
         * 2.实体类Long类型
         * 3．随机生成一个数字，给与主键值（不重复）
         *
         * auto
         * 1. mysqL数据库表主键的时候类型数字auto_increment
         * 2．插入数据自增长了
         */

        //@TableId(type = IdType.AUTO)//主键自增长，mysqL数据库必须主键设置自增长
        private Long id;
        @TableField(value = "name",exist = true)
        private String name;
        private Integer age;
        private String email;
        @TableLogic//当前属性对应的列就是逻辑删除的状态字段
                   //当你删除数据的时候，自动变成修改此列的属性值默认未删除1删除

        private Integer deleted;

        @Version
        private Integer version;//版本号字段
}
