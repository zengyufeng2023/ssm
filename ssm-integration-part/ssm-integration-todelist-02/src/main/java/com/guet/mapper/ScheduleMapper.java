package com.guet.mapper;

import com.guet.pojo.Schedule;

import java.util.List;

/**
 * Author zengyufeng
 * Date 2023/9/17 11:44
 * Description TODO
 */
public interface ScheduleMapper {

    List<Schedule> queryList();

    int deleteById(Integer id);

    int insert(Schedule schedule);

    int update(Schedule schedule);
}
