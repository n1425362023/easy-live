package com.easylive.entity.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * @Author: yudaxian
 * @DateTime: 2024/12/4 17:05
 **/
@Getter
@AllArgsConstructor
public enum QueryUserFocusEnum {
    QUERY_FOCUS(0, "查询关注"),
    QUERY_FANS(1, "查询粉丝"),
    ;

    private Integer code;

    private String desc;
}
