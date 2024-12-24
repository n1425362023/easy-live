package com.easylive.web.controller;

import com.easylive.entity.dto.TokenUserInfoDto;
import com.easylive.entity.enums.MessageReadTypeEnum;
import com.easylive.entity.query.UserMessageQuery;
import com.easylive.entity.vo.ResponseVO;
import com.easylive.service.UserMessageService;
import com.easylive.web.annotation.GlobalInterceptor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * @Author: yudaxian
 * @DateTime: 2024/12/24 22:33
 **/
@RequestMapping("/message")
@RestController
public class UserMessageController extends ABaseController {

    @Resource
    private UserMessageService userMessageService;

    @PostMapping("/getNoReadCount")
    @GlobalInterceptor(checkLogin = true)
    public ResponseVO getNoReadCount() {

        TokenUserInfoDto tokenUserInfoDto = getTokenUserInfoDto();

        // 获取未读信息
        UserMessageQuery userMessageQuery = new UserMessageQuery();
        userMessageQuery.setUserId(tokenUserInfoDto.getUserId());
        userMessageQuery.setReadType(MessageReadTypeEnum.UNREAD.getType());

        Integer count = userMessageService.findCountByParam(userMessageQuery);

        return getSuccessResponseVO(count);
    }

}
