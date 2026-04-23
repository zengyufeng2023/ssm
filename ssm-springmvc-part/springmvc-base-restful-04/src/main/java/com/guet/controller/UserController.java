package com.guet.controller;

import com.guet.pojo.User;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Author zengyufeng
 * Date 2023/8/29 16:33
 * Description TODO
 */
@RestController
@RequestMapping("user")
public class UserController {
    
    @GetMapping
    public List<User> page(@RequestParam(required = false, defaultValue = "1") int page,
                           @RequestParam(required = false, defaultValue = "10") int size) {
        System.out.println("page = " + page + ", size = " + size);
        return null;
    }
    
    @PostMapping
    public User save(@RequestBody User user){
        return user;
    }
    
    @GetMapping("{id")
    public User datail(@PathVariable Integer id){
        return null;
    }
    
    @PostMapping
    public User update(@RequestBody User user){
        return user;
    }
    
    @DeleteMapping("{id")
    public User delete(@PathVariable Integer id){
        
        return null;
    }
    
    @GetMapping("search")
    public List<User> search(String keyword,@RequestParam(required = false,defaultValue = "1") int page,
                             @RequestParam(required = false,defaultValue = "10") int size){
        return null;
    }
    
}
