package com.easylive.entity.vo;

import lombok.Data;

/**
 * @Author: yudaxian
 * @DateTime: 2024/11/13 22:45
 **/
@Data
public class VideoStatusCountInfoVO {
    private Integer auditPassCount;
    private Integer auditFailCount;
    private Integer inProgress;
}
