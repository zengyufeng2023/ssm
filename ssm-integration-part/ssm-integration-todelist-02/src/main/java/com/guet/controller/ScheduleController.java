package com.guet.controller;

import com.guet.pojo.Schedule;
import com.guet.service.ScheduleService;
import com.guet.utils.R;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * Author zengyufeng
 * Date 2023/9/17 11:22
 * Description TODO
 */
@CrossOrigin //允许其他源访问
@RestController
@RequestMapping("schedule")
@Slf4j
public class ScheduleController {

    @Autowired
    private ScheduleService scheduleService;

    /**
     * 接受参数响应结果
     *
     * @param pageSize
     * @param currentPage
     * @return
     */
    @GetMapping("/{pageSize}/{currentPage}")
    public R page(@PathVariable int pageSize, @PathVariable int currentPage) {
        R r = scheduleService.page(pageSize, currentPage);
        log.info("查询的数据为{}", r);
        return r;
    }

    @DeleteMapping("/{id}")
    public R remove(@PathVariable Integer id) {
        R r = scheduleService.remove(id);
        return r;
    }

    @PostMapping
    public R save(@Validated @RequestBody Schedule schedule, BindingResult result){
        if (result.hasErrors()){
            return R.fail("参数为null，不能保存");
        }
        R r =scheduleService.save(schedule);
        return r;
    }

    @PutMapping
    public R update(@Validated @RequestBody Schedule schedule, BindingResult result){
        if (result.hasErrors()){
            return R.fail("参数为null，不能修改");
        }
        R r =scheduleService.update(schedule);
        return r;
    }

}
