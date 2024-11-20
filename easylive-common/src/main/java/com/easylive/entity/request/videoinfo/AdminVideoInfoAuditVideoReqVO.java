package com.easylive.entity.request.videoinfo;

import lombok.Data;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * @Author: yudaxian
 * @DateTime: 2024/11/14 16:01
 **/
@Data
public class AdminVideoInfoAuditVideoReqVO {

    @NotBlank
    private String videoId;

    /**
     * 3:审核通过 4:审核不通过
     */
    @NotNull
    @Min(value = 3)
    @Max(value = 4)
    private Integer status;

    private String reason;
}
