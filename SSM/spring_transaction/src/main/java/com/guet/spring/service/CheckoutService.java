package com.guet.spring.service;

/**
 * @Author: zengyufeng
 * @DateTime: 2023/8/23 10:47
 * @Description: TODO
 */
public interface CheckoutService {


    void checkout(Integer userId, Integer[] bookIds);
}
