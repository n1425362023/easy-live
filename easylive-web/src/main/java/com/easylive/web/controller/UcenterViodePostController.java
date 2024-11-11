package com.easylive.web.controller;

import com.easylive.entity.dto.TokenUserInfoDto;
import com.easylive.entity.po.VideoInfo;
import com.easylive.entity.po.VideoInfoFilePost;
import com.easylive.entity.po.VideoInfoPost;
import com.easylive.entity.request.ucenter.WebUcenterPostVideoReqVO;
import com.easylive.entity.vo.ResponseVO;
import com.easylive.service.VideoInfoFilePostService;
import com.easylive.service.VideoInfoFileService;
import com.easylive.service.VideoInfoPostService;
import com.easylive.service.VideoInfoService;
import com.easylive.utils.JsonUtil;
import org.apache.coyote.Response;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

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

    /**
     * 发布和修改视频
     * @param reqVO
     * @return
     */
    @PostMapping("/postVideo")
    public ResponseVO postVideo(@Validated WebUcenterPostVideoReqVO reqVO) {

        TokenUserInfoDto tokenUserInfoDto = getTokenUserInfoDto();
        
        List<VideoInfoFilePost> filePostList = JsonUtil.convertJsonArray2List(reqVO.getUploadFileList(), VideoInfoFilePost.class);

        VideoInfoPost videoInfoPost = new VideoInfoPost();
        videoInfoPost.setVideoId(reqVO.getVideoId());
        videoInfoPost.setVideoCover(reqVO.getVideoCover());
        videoInfoPost.setVideoName(reqVO.getVideoName());
        videoInfoPost.setpCategoryId(reqVO.getPCategoryId());
        videoInfoPost.setCategoryId(reqVO.getCategoryId());
        videoInfoPost.setPostType(reqVO.getPostType());
        videoInfoPost.setTags(reqVO.getTags());
        videoInfoPost.setIntroduction(reqVO.getIntroduction());
        videoInfoPost.setInteraction(reqVO.getInteraction());

        videoInfoPost.setUserId(tokenUserInfoDto.getUserId());

        videoInfoPostService.saveVideoInfoPost(videoInfoPost, filePostList);

        return getSuccessResponseVO(null);
    }

}
