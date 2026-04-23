package com.guet.spring.dao;

/**
 * @Author: zengyufeng
 * @DateTime: 2023/8/21 23:45
 * @Description: TODO
 */
public interface BookDao {

    /**
     * 根据图书id查询图书价格
     * @param bookId
     * @return
     */
    Integer getPriceByBookId(Integer bookId);

    /**
     * 更新图书的库存
     * @param bookId
     */
    void updateStock(Integer bookId);

    /**
     * 更新用户的余额
     * @param userId
     * @param price
     */
    void updateBalance(Integer userId, Integer price);
}
