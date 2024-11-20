package com.easylive.entity.request.file;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * @Author: yudaxian
 * @DateTime: 2024/11/6 21:18
 **/
@Data
public class WebFilePreUploadVideoReqVO {

    /**
     * 文件名
     */
    @NotBlank
    private String fileName;

    /**
     * 分片数量
     */
    @NotNull
    private Integer chunks;
}
