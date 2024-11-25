package com.easylive.entity.request.videocomment;

import lombok.Data;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * @Author: yudaxian
 * @DateTime: 2024/11/25 22:16
 **/
@Data
public class WebVideoCommentLoadCommentReqVO {

    @NotBlank
    private String videoId;

    private Integer pageNo;

    /**
     * 0: 最热，1：最新
     */
    @NotNull
    @Max(value = 1)
    @Min(value = 0)
    private Integer orderType;

}
