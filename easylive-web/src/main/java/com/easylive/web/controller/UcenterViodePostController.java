package com.easylive.web.controller;

import com.easylive.entity.dto.TokenUserInfoDto;
import com.easylive.entity.enums.VideoStatusEnum;
import com.easylive.entity.po.VideoInfo;
import com.easylive.entity.po.VideoInfoFilePost;
import com.easylive.entity.po.VideoInfoPost;
import com.easylive.entity.query.VideoInfoPostQuery;
import com.easylive.entity.request.ucenter.WebUcenterLoadVideoList;
import com.easylive.entity.request.ucenter.WebUcenterPostVideoReqVO;
import com.easylive.entity.vo.PaginationResultVO;
import com.easylive.entity.vo.ResponseVO;
import com.easylive.entity.vo.VideoStatusCountInfoVO;
import com.easylive.service.VideoInfoFilePostService;
import com.easylive.service.VideoInfoFileService;
import com.easylive.service.VideoInfoPostService;
import com.easylive.service.VideoInfoService;
import com.easylive.utils.JsonUtil;
import com.easylive.utils.StringTools;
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

    @PostMapping("/loadVideoList")
    public ResponseVO loadVideoList(WebUcenterLoadVideoList reqVO) {

        TokenUserInfoDto tokenUserInfoDto = getTokenUserInfoDto();

        VideoInfoPostQuery query = new VideoInfoPostQuery();
        query.setUserId(tokenUserInfoDto.getUserId());
        query.setPageNo(reqVO.getPageNo());
        query.setOrderBy("v.create_time desc");
        if (!StringTools.isEmpty(reqVO.getVideoNameFuzzy())) {
            query.setVideoNameFuzzy(reqVO.getVideoNameFuzzy());
        }
        if (reqVO.getStatus() != null) {
            /**
             * -1: 前端传过来的，表示进行中，需要排除已通过的和不通过的
             */
            if (reqVO.getStatus() == -1) {
                query.setExcludeStatusArray(new Integer[]{VideoStatusEnum.STATUS3.getStatus(), VideoStatusEnum.STATUS4.getStatus()});
            } else {
                /**
                 * 否则查什么就是什么，前端另外两个状态：已通过和不通过
                 */
                query.setStatus(reqVO.getStatus());
            }
        }
        /**
         * 是否查询video_info表中的播放数量，弹幕数量，评论数量等信息
         */
        query.setQueryCountInfo(true);

        PaginationResultVO<VideoInfoPost> listByPage = videoInfoPostService.findListByPage(query);

        return getSuccessResponseVO(listByPage);
    }

    @PostMapping("/getVideoCountInfo")
    public ResponseVO getVideoCountInfo() {

        TokenUserInfoDto tokenUserInfoDto = getTokenUserInfoDto();

        VideoInfoPostQuery query = new VideoInfoPostQuery();
        query.setUserId(tokenUserInfoDto.getUserId());
        query.setStatus(VideoStatusEnum.STATUS3.getStatus());
        Integer auditPassCount = videoInfoPostService.findCountByParam(query);

        query.setStatus(VideoStatusEnum.STATUS4.getStatus());
        Integer auditFailCount = videoInfoPostService.findCountByParam(query);

        query.setStatus(null);
        query.setExcludeStatusArray(new Integer[]{VideoStatusEnum.STATUS3.getStatus(), VideoStatusEnum.STATUS4.getStatus()});
        Integer inProgress = videoInfoPostService.findCountByParam(query);

        VideoStatusCountInfoVO rspVO = new VideoStatusCountInfoVO();
        rspVO.setAuditPassCount(auditPassCount);
        rspVO.setAuditFailCount(auditFailCount);
        rspVO.setInProgress(inProgress);

        return getSuccessResponseVO(rspVO);
    }

}
