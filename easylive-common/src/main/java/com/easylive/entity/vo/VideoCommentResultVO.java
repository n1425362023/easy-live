package com.easylive.entity.vo;

import com.easylive.entity.po.UserAction;
import com.easylive.entity.po.VideoComment;
import lombok.Data;

import java.util.List;

/**
 * @Author: yudaxian
 * @DateTime: 2024/11/25 22:26
 **/
@Data
public class VideoCommentResultVO {
    private PaginationResultVO<VideoComment> commentData;

    private List<UserAction> userActionList;
}
