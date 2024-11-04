package com.easylive.entity.request.category;

import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * @Author: yudaxian
 * @Description: TODO
 * @DateTime: 2024/11/4 20:59
 **/
@Data
public class AdminDelCategoryReqVO {
    @NotNull
    private Integer categoryId;
}
