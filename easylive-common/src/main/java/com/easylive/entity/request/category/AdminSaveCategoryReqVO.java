package com.easylive.entity.request.category;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * @Author: yudaxian
 * @Description: TODO
 * @DateTime: 2024/11/3 21:44
 **/
@Data
public class AdminSaveCategoryReqVO {

    /**
     * 分类ID: 修改时才有
     */
    private Integer categoryId;

    /**
     * 父级分类ID: 0表示顶级分类
     */
    @NotNull
    private Integer pCategoryId;

    /**
     * 分类编号
     */
    @NotBlank
    private String categoryCode;

    /**
     * 分类名称
     */
    @NotBlank
    private String categoryName;

    private String icon;

    private String background;

}
