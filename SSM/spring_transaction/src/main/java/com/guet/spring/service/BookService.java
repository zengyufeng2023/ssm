package com.guet.spring.service;

/**
 * @Author: zengyufeng
 * @DateTime: 2023/8/21 23:43
 * @Description: TODO
 */

public interface BookService {

    /**
     * 买书
     * @param userId
     * @param bookId
     */
    void buyBook(Integer userId, Integer bookId);
}
