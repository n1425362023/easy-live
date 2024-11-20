package com.easylive.entity.request.file;

import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

import javax.validation.constraints.NotNull;

/**
 * @Author: yudaxian
 * @DateTime: 2024/11/8 15:22
 **/
@Data
public class WebFileUploadImageReqVO {

    @NotNull
    private MultipartFile file;

    /**
     * 是否需要生成缩略图
     */
    @NotNull
    private Boolean createThumbnail;
}
