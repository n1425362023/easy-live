package com.easylive.entity.dto;

import lombok.Data;

/**
 * @Author: yudaxian
 * @DateTime: 2024/12/24 16:26
 **/
@Data
public class UserMessageExtendDTO {
    private String messageContent;

    private String messageContentReply;

    private Integer auditStatus;
}
