package com.easylive.entity.request.videocomment;

import lombok.Data;

import javax.validation.constraints.Max;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

/**
 * @Author: yudaxian
 * @DateTime: 2024/11/25 21:18
 **/
@Data
public class WebVideoCommentPostCommentReqVO {

    @NotBlank
    private String videoId;

    @NotBlank
    @Size(max = 500)
    private String content;

    @Size(max = 50)
    private String imgPath;

    private Integer replyCommentId;
}
