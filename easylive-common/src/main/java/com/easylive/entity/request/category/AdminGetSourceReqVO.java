package com.easylive.entity.request.category;

import lombok.Data;

import javax.validation.constraints.NotBlank;

/**
 * @Author: yudaxian
 * @Description: TODO
 * @DateTime: 2024/11/5 23:03
 **/
@Data
public class AdminGetSourceReqVO {
    @NotBlank
    private String sourceName;
}
