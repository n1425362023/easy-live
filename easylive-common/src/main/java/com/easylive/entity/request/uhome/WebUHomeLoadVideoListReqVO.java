package com.easylive.entity.request.uhome;

import lombok.Data;

import javax.validation.constraints.Max;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

/**
 * @Author: yudaxian
 * @DateTime: 2024/12/5 10:11
 **/
@Data
public class WebUHomeLoadVideoListReqVO {

    /**
     * tyoe != null ：首页，默认展示前10个
     * type == null ：投稿，分页查询，按照orderType来排序
     */
    private Integer type;

    @NotBlank
    private String userId;

    private Integer pageNo;

    @Size(max = 100)
    private String videoName;

    private Integer orderType;

}
