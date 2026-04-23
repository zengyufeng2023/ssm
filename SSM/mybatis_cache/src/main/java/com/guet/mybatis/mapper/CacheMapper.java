package com.guet.mybatis.mapper;

import com.guet.mybatis.pojo.Emp;
import org.apache.ibatis.annotations.Param;

/**
 * @Author: zengyufeng
 * @DateTime: 2023/8/9 21:41
 * @Description: TODO
 **/
public interface CacheMapper {

    /**
     * 根据员工id查询员工信息
     * @param empId
     * @return
     */
    Emp getEmpById(@Param("empId") Integer empId);

    /**
     * 添加员工信息
     * @param emp
     */
    void insertEmp(Emp emp);

}
