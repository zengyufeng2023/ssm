package com.guet.mapper;

import com.guet.pojo.Employee;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * Author zengyufeng
 * Date 2023/9/9 20:03
 * Description TODO
 */
@Mapper
public interface EmployeeMapper {

    //查询全部员工信息
    List<Employee> queryList();
}
