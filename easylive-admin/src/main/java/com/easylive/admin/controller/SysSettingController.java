package com.easylive.admin.controller;

import com.easylive.entity.component.RedisComponent;
import com.easylive.entity.dto.SysSettingDto;
import com.easylive.entity.vo.ResponseVO;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * @Author: yudaxian
 * @DateTime: 2024/12/31 16:52
 **/
@RestController
@RequestMapping("/setting")
public class SysSettingController extends ABaseController {

    @Resource
    private RedisComponent redisComponent;

    @PostMapping("/getSetting")
    public ResponseVO getSetting() {
        return getSuccessResponseVO(redisComponent.getSysSetting());
    }

    @PostMapping("/saveSetting")
    public ResponseVO saveSetting(@Validated SysSettingDto sysSettingDto) {
        redisComponent.saveSysSetting(sysSettingDto);
        return getSuccessResponseVO(null);
    }
}
