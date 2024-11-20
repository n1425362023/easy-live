package com.easylive.entity.request.file;

import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * @Author: yudaxian
 * @DateTime: 2024/11/6 22:11
 **/
@Data
public class WebFileUploadVideoReqVO {

    @NotNull
    private MultipartFile chunkFile;

    @NotNull
    private Integer chunkIndex;

    @NotBlank
    private String uploadId;

}
