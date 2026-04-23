package com.guet.spring.controller;

import com.guet.spring.dao.BookDao;
import com.guet.spring.service.BookService;
import com.guet.spring.service.CheckoutService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

/**
 * @Author: zengyufeng
 * @DateTime: 2023/8/21 23:44
 * @Description: TODO
 */
@Controller
public class BookController {

    @Autowired
    private BookService bookService;

    @Autowired
    private CheckoutService checkoutService;

    public void buyBook(Integer userId, Integer bookId) {
        bookService.buyBook(userId, bookId);
    }

    public void checkout(Integer userId, Integer[] bookIds) {
        checkoutService.checkout(userId, bookIds);
    }

}
