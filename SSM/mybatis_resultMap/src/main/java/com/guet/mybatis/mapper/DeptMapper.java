package com.guet.mybatis.mapper;

import com.guet.mybatis.pojo.Dept;
import org.apache.ibatis.annotations.Param;

/**
 * @Author: zengyufeng
 * @DateTime: 2023/8/9 9:58
 * @Description: TODO
 **/
public interface DeptMapper {

    /**
     * 通过分步查询查询员工以及所对应的部门信息的第二步
     * @return
     */
    Dept getEmpAndDeptByStepTwo(@Param("deptId") Integer deptId);

    /**
     * 查询部门以及部门中员工的信息
     * @param deptId
     * @return
     */
    Dept getDeptAndEmpByDeptId(@Param("deptId") Integer deptId);

    /**
     * 通过分布查询部门以及部门中员工信息的第一步
     * @param deptId
     * @return
     */
    Dept getDeptAndEmpByStepOne(@Param("deptId") Integer deptId);

}
