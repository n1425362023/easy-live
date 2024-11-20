package com.easylive.entity.request.file;

import lombok.Data;

import javax.validation.constraints.NotBlank;

/**
 * @Author: yudaxian
 * @Description: 删除上传视频请求参数对象
 * @DateTime: 2024/11/7 23:50
 **/
@Data
public class WebFileDelUploadVideoReqVO {

    @NotBlank
    private String uploadId;

}
