package com.easylive.entity.dto;

import lombok.Data;

/**
 * @Author: yudaxian
 * @DateTime: 2024/12/25 9:27
 **/
@Data
public class UserMessageCountDTO {
    private Integer messageType;

    private Integer messageCount;
}
