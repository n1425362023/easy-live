package com.easylive.entity.request.category;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * @Author: yudaxian
 * @Description: TODO
 * @DateTime: 2024/11/4 21:42
 **/
@Data
public class AdminChangeSortReqVO {

    @NotNull
    private Integer pCategoryId;

    @NotBlank
    private String categoryIds;
}
