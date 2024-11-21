package com.easylive.entity.request.videodanmu;

import lombok.Data;

import javax.validation.constraints.NotBlank;

/**
 * @Author: yudaxian
 * @DateTime: 2024/11/21 21:29
 **/
@Data
public class WebVideoDanmuLoadDanmuReqVO {

    @NotBlank
    private String fileId;

    @NotBlank
    private String videoId;

}
