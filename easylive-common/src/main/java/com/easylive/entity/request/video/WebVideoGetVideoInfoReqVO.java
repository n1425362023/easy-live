package com.easylive.entity.request.video;

import lombok.Data;

import javax.validation.constraints.NotBlank;

/**
 * @Author: yudaxian
 * @DateTime: 2024/11/19 21:20
 **/
@Data
public class WebVideoGetVideoInfoReqVO {
    @NotBlank
    private String videoId;
}
