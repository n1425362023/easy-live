package com.easylive.entity.request.videodanmu;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

/**
 * @Author: yudaxian
 * @DateTime: 2024/11/20 23:09
 **/
@Data
public class WebVideoDanmuPostDanmuReqVO {

    @NotBlank
    @Size(max = 250)
    private String text;

    /**
     * 展示位置
     */
    @NotNull
    private Integer mode;

    @NotBlank
    private String color;

    @NotNull
    private Integer time;

    @NotBlank
    private String fileId;

    @NotBlank
    private String videoId;
}
