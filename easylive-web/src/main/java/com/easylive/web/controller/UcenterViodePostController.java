package com.easylive.web.controller;

import com.easylive.entity.request.ucenter.WebUcenterPostVideoReqVO;
import com.easylive.entity.vo.ResponseVO;
import com.easylive.service.VideoInfoFilePostService;
import com.easylive.service.VideoInfoFileService;
import com.easylive.service.VideoInfoPostService;
import com.easylive.service.VideoInfoService;
import org.apache.coyote.Response;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * @Author: yudaxian
 * @DateTime: 2024/11/8 15:58
 **/
@RestController
@RequestMapping("/ucenter")
public class UcenterViodePostController extends ABaseController {

    /**
     * 发布用的
     */
    @Resource
    private VideoInfoPostService videoInfoPostService;

    @Resource
    private VideoInfoFilePostService videoInfoFilePostService;

    /**
     * 查看用的
     */
    @Resource
    private VideoInfoService videoInfoService;

    @Resource
    private VideoInfoFileService videoInfoFileService;

    @PostMapping("/postVideo")
    public ResponseVO postVideo(@Validated WebUcenterPostVideoReqVO reqVO) {

        return getSuccessResponseVO(null);
    }

}
