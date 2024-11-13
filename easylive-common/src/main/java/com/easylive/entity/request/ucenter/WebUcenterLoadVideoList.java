package com.easylive.entity.request.ucenter;

import lombok.Data;

/**
 * @Author: yudaxian
 * @DateTime: 2024/11/13 22:01
 **/
@Data
public class WebUcenterLoadVideoList {

    private Integer status;

    private Integer pageNo;

    private String videoNameFuzzy;

}
