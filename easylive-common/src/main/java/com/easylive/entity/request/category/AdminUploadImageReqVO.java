package com.easylive.entity.request.category;

import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

import javax.validation.constraints.NotNull;

/**
 * @Author: yudaxian
 * @Description: TODO
 * @DateTime: 2024/11/5 21:40
 **/
@Data
public class AdminUploadImageReqVO {

    @NotNull
    private MultipartFile file;

    /**
     * 是否需要生成缩略图
     */
    @NotNull
    private Boolean createThumbnail;
}
