package com.guet.error;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * Author zengyufeng
 * Date 2023/8/30 10:41
 * Description 全局异常处理器
 */

//全局异常发生，会走此类写的handler
@RestControllerAdvice
public class GlobalExceptionHandler {
    
    /**
     * 发生异常->ControllerAdvice 注解的类型->@ExceptionHandLer(指定的异常) -> handLer
     * 指定的异常可以精准查找，或者查找父异常!
     * @param e 返回handler处理结果!
     * @return
     */
    @ExceptionHandler(ArithmeticException.class)
    public Object ArithmeticExceptionHandler(ArithmeticException e) {
        //自定义处理异常
        String message = e.getMessage();
        System.out.println("message = " + message);
        return message;
    }
    
    @ExceptionHandler(Exception.class)
    public Object ExceptionHandler(Exception e) {
        //自定义处理异常
        String message = e.getMessage();
        System.out.println("message = " + message);
        return message;
    }
    
}
