package com.easylive.web.controller;

import java.awt.*;
import java.io.IOException;
import java.util.List;

import com.easylive.entity.component.RedisComponent;
import com.easylive.entity.query.UserInfoQuery;
import com.easylive.entity.po.UserInfo;
import com.easylive.entity.response.CheckCodeRspVO;
import com.easylive.entity.vo.ResponseVO;
import com.easylive.redis.RedisUtils;
import com.easylive.service.UserInfoService;
import com.wf.captcha.GifCaptcha;
import com.wf.captcha.base.Captcha;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * 用户信息表 Controller
 */
@RestController("accountController")
@RequestMapping("/account")
@Slf4j
public class AccountController extends ABaseController{

	@Resource
	private UserInfoService userInfoService;

	@Resource
	private RedisComponent redisComponent;

	@PostMapping("/checkCode")
	public ResponseVO checkCode() throws IOException, FontFormatException {
		GifCaptcha gifCaptcha = new GifCaptcha(100, 42);
		gifCaptcha.setFont(Captcha.FONT_1);

		String code = gifCaptcha.text();
		log.info("验证码：" + code);

		String captchaBase64 = gifCaptcha.toBase64();
		String checkCodeKey = redisComponent.saveCheckCode(code);

		CheckCodeRspVO checkCodeRspVO = new CheckCodeRspVO();
		checkCodeRspVO.setCheckCodeKey(checkCodeKey);
		checkCodeRspVO.setCheckCode(captchaBase64);
		return getSuccessResponseVO(checkCodeRspVO);
	}

}