package com.easylive.entity.request.uhome;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

/**
 * @Author: yudaxian
 * @DateTime: 2024/12/5 15:46
 **/
@Data
public class WebUHomeSaveVideoSeriesReqVO {

    private Integer seriesId;

    @NotBlank
    @Size(max = 100)
    private String seriesName;

    private String seriesDescription;

    private String videoIds;

}
