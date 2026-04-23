package com.guet.pojo;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * Author zengyufeng
 * Date 2023/9/8 20:55
 * Description TODO
 */
@Data
public class Schedule {

    private Integer id;
    @NotBlank
    private String title;
    @NotNull
    private Boolean completed;

}
