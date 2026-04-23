package com.guet.service;

import com.guet.pojo.Employee;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Author zengyufeng
 * Date 2023/9/9 20:13
 * Description TODO
 */
public interface EmployeeService {

    List<Employee> findAll();

}
