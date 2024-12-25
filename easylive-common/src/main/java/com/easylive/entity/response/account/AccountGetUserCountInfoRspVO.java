package com.easylive.entity.response.account;

import lombok.Data;

/**
 * @Author: yudaxian
 * @DateTime: 2024/12/25 14:04
 **/
@Data
public class AccountGetUserCountInfoRspVO {
    private Integer focusCount;

    private Integer fansCount;

    private Integer currentCoinCount;
}
