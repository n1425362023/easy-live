package com.easylive.web.controller;

import com.easylive.entity.dto.TokenUserInfoDto;
import com.easylive.entity.enums.ResponseCodeEnum;
import com.easylive.entity.po.UserInfo;
import com.easylive.entity.request.uhome.WebUHomeUpdateUserInfoReqVO;
import com.easylive.entity.vo.ResponseVO;
import com.easylive.entity.vo.UserInfoVO;
import com.easylive.exception.BusinessException;
import com.easylive.service.UserActionService;
import com.easylive.service.UserFocusService;
import com.easylive.service.UserInfoService;
import com.easylive.service.VideoInfoService;
import com.easylive.utils.CopyTools;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.Objects;

/**
 * @Author: yudaxian
 * @DateTime: 2024/12/2 16:26
 **/
@RestController
@RequestMapping("/uhome")
public class UHomeController extends ABaseController {

    @Resource
    private UserInfoService userInfoService;

    @Resource
    private VideoInfoService videoInfoService;

    @Resource
    private UserFocusService userFocusService;

    @Resource
    private UserActionService userActionService;

    @PostMapping("/getUserInfo")
    public ResponseVO getUserInfo(@Validated @NotBlank String userId) {

        TokenUserInfoDto tokenUserInfoDto = getTokenUserInfoDto();

        UserInfo userDetailInfo = userInfoService.getUserDetailInfo(tokenUserInfoDto.getUserId() == null ? null : tokenUserInfoDto.getUserId(), userId);

        UserInfoVO userInfoVO = CopyTools.copy(userDetailInfo, UserInfoVO.class);

        return getSuccessResponseVO(userInfoVO);
    }

    /**
     * 更新用户信息 不需要userId
     * @param reqVO
     * @return
     */
    @PostMapping("/updateUserInfo")
    public ResponseVO updateUserInfo(@Validated WebUHomeUpdateUserInfoReqVO reqVO) {

        TokenUserInfoDto tokenUserInfoDto = getTokenUserInfoDto();
        if (null == tokenUserInfoDto) {
            throw new BusinessException(ResponseCodeEnum.CODE_600);
        }
        UserInfo userInfo = CopyTools.copy(reqVO, UserInfo.class);
        userInfoService.updateUserInfo(userInfo, tokenUserInfoDto);

        return getSuccessResponseVO(null);
    }

    @PostMapping("/saveTheme")
    public ResponseVO saveTheme(@Validated @NotNull @Min(1) @Max(10) Integer theme) {

        TokenUserInfoDto tokenUserInfoDto = getTokenUserInfoDto();
        String userId = tokenUserInfoDto.getUserId();

        UserInfo updateInfo = new UserInfo();
        updateInfo.setTheme(theme);
        userInfoService.updateUserInfoByUserId(updateInfo, userId);

        return getSuccessResponseVO(null);
    }

}
