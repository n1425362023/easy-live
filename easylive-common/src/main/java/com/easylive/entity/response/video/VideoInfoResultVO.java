package com.easylive.entity.response.video;

import com.easylive.entity.po.VideoInfo;
import lombok.Data;

import java.util.List;

/**
 * @Author: yudaxian
 * @DateTime: 2024/11/19 21:25
 **/
@Data
public class VideoInfoResultVO {
    private VideoInfo videoInfo;

    private List userActionList;

}
