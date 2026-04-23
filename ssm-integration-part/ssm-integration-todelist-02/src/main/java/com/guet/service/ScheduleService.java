package com.guet.service;

import com.guet.pojo.Schedule;
import com.guet.utils.R;

/**
 * Author zengyufeng
 * Date 2023/9/17 11:43
 * Description TODO
 */
public interface ScheduleService {
    R page(int pageSize, int currentPage);

    R remove(Integer id);

    R save(Schedule schedule);

    R update(Schedule schedule);
}
