package com.easylive.entity.vo;

import com.easylive.entity.po.VideoInfoFilePost;
import com.easylive.entity.po.VideoInfoPost;
import lombok.Data;

import java.util.List;

/**
 * @Author: yudaxian
 * @DateTime: 2024/12/9 16:34
 * 创作中心，点击视频修改，返回的对象
 **/
@Data
public class VideoPostEditInfoVO {
    /**
     * 视频信息
     */
    private VideoInfoPost videoInfo;

    /**
     * 分P信息
     */
    private List<VideoInfoFilePost> videoInfoFileList;
}
