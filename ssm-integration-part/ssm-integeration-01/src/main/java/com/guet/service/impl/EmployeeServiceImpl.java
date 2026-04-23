package com.guet.service.impl;

import com.guet.mapper.EmployeeMapper;
import com.guet.pojo.Employee;
import com.guet.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Author zengyufeng
 * Date 2023/9/9 20:15
 * Description TODO
 */
@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired(required = false)
    private EmployeeMapper employeeMapper;

    @Override
    public List<Employee> findAll() {
        List<Employee> employees = employeeMapper.queryList();
        return employees;
    }
}
