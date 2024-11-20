package com.easylive.entity.request.videoinfo;

import lombok.Data;

/**
 * @Author: yudaxian
 * @DateTime: 2024/11/14 14:43
 **/
@Data
public class AdminVideoInfoLoadVideoListReqVO {

    private Integer pageNo;

    private Integer pageSize;

    /**
     * 1： 已推荐
     * 0： 未推荐
     */
    private Integer recommendType;

    /**
     * 视频名称模糊查询
     */
    private String videoNameFuzzy;

    /**
     * 只有一个父级分类
     */
    private Integer pCategoryId;

    /**
     * 选中的子分类ID
     */
    private Integer categoryId;

}
