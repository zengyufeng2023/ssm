package com.guet.service.impl;

import com.github.pagehelper.PageInfo;

import com.github.pagehelper.PageHelper;
import com.guet.mapper.ScheduleMapper;
import com.guet.pojo.Schedule;
import com.guet.service.ScheduleService;
import com.guet.utils.PageBean;
import com.guet.utils.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.util.List;

/**
 * Author zengyufeng
 * Date 2023/9/17 11:43
 * Description TODO
 */
@Service
public class ScheduleServiceImpl implements ScheduleService {

    @Autowired
    private ScheduleMapper scheduleMapper;

    @Override
    public R page(int pageSize, int currentPage) {
        //分页
        PageHelper.startPage(currentPage, pageSize);
        //查询
        List<Schedule> scheduleList = scheduleMapper.queryList();
        //分页数据装配
        PageInfo<Schedule> info = new PageInfo<>(scheduleList);

        //装配PageBean
        PageBean<Schedule> pageBean = new PageBean<>(currentPage, pageSize, info.getTotal(), info.getList());
        R ok = R.ok(pageBean);
        return ok;
    }

    @Override
    public R remove(Integer id) {
        int rows = scheduleMapper.deleteById(id);
        if (rows > 0) {
            return R.ok(null);
        }
        return R.fail(null);
    }

    @Override
    public R save(Schedule schedule) {
        int rows = scheduleMapper.insert(schedule);
        if (rows > 0) {
            return R.ok(null);
        }
        return R.fail(null);
    }

    @Override
    public R update(Schedule schedule) {
        if (schedule.getId() == null) {
            return R.fail("核心参数为null，无法修改");
        }
        int rows = scheduleMapper.update(schedule);
        if (rows > 0) {
            return R.ok(null);
        }
        return R.fail(null);
    }
}
