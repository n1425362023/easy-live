package com.easylive.entity.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;

/**
 * @Author: yudaxian
 * @DateTime: 2024/12/20 15:32
 **/
@JsonIgnoreProperties(ignoreUnknown = true)
@Data
@AllArgsConstructor
@NoArgsConstructor
public class VideoPlayInfoDTO implements Serializable {
    @Serial
    private static final long serialVersionUID = 7715663853849916144L;

    private String videoId;

    private String userId;

    private Integer fileIndex;
}
