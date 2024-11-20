package com.easylive.entity.request.video;

import lombok.Data;

import javax.validation.constraints.NotBlank;

/**
 * @Author: yudaxian
 * @DateTime: 2024/11/19 21:59
 **/
@Data
public class WebVideoReportVideoPlayOnlineReqVO {

    @NotBlank
    private String fileId;

    /**
     * 设备ID: 通过浏览器生成的一个唯一的标识
     */
    @NotBlank
    private String deviceId;

}
