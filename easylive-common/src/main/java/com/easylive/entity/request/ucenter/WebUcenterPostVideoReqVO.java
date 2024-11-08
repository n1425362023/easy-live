package com.easylive.entity.request.ucenter;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.List;

/**
 * @Author: yudaxian
 * @DateTime: 2024/11/8 16:01
 **/
@Data
public class WebUcenterPostVideoReqVO {

    @NotNull
    private List<String> uploadFileList;

    @NotBlank
    private String tags;

    @NotBlank
    private String videoName;

    @NotBlank
    private String videoCover;

    @NotNull
    private Integer postType;

    private String introduction;

    @NotNull
    private Integer pCategoryId;

    private Integer interaction;

}
