package com.guet.interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

/**
 * Author zengyufeng
 * Date 2023/8/30 11:24
 * Description TODO
 */
public class MyInterceptor1 implements HandlerInterceptor {

    /**
     * 执行handler之前!调用的拦截方法!
     * 编码格式设置。登录保护，权限处理!!
     *
     * @param request
     * @param response
     * @param handler 调用方法的对象
     * @return true放行
     * @throws Exception
     */
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        System.out.println("MyInterceptor1.preHandle");
        return true;
    }

    /**
     * 当handler执行完毕后，触发的方法！没有拦截机制
     * 此方法只有preHandler return true
     *
     * @param request      请求
     * @param response     响应
     * @param handler      handler方法
     * @param modelAndView 返回的视图和共享域数据对象
     * @throws Exception
     */
    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler,
                           ModelAndView modelAndView) throws Exception {
        System.out.println("MyInterceptor.postHandle");
    }

    /**
     * 整体处理完毕
     *
     * @param request
     * @param response
     * @param handler
     * @param ex 异常对象
     * @throws Exception
     */
    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler,
                                Exception ex) throws Exception {
        System.out.println("MyInterceptor.afterCompletion");
    }
}
