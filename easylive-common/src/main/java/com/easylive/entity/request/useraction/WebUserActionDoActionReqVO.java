package com.easylive.entity.request.useraction;

import lombok.Data;

import javax.validation.constraints.*;

/**
 * @Author: yudaxian
 * @DateTime: 2024/11/23 11:50
 **/
@Data
public class WebUserActionDoActionReqVO {

    @NotBlank
    private String videoId;

    /**
     * 0:评论喜欢点赞,1:讨厌评论,2:视频点赞,3:视频收藏,4:视频投币
     */
    @NotNull
    private Integer actionType;

    /**
     * 评论ID  点赞或踩赞类型
     */
    private Integer commentId;

    /**
     * 投币数量  投币类型
     */
    @Max(2)
    @Min(1)
    private Integer actionCount;

}
