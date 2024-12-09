package com.easylive.entity.vo;

import com.easylive.entity.po.UserVideoSeries;
import com.easylive.entity.po.UserVideoSeriesVideo;
import lombok.Data;

import java.util.List;

/**
 * @Author: yudaxian
 * @DateTime: 2024/12/7 13:38
 **/
@Data
public class UserVideoSeriesDetailVO {

    private UserVideoSeries videoSeries;

    private List<UserVideoSeriesVideo> seriesVideoList;

}
