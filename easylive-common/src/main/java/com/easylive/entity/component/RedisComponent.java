package com.easylive.entity.component;

import com.easylive.entity.constants.Constants;
import com.easylive.redis.RedisUtils;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.UUID;

/**
 * @Author: yudaxian
 * @Description: 操作redis的方法
 * @DateTime: 2024/10/16 22:55
 **/
@Component
public class RedisComponent {
    @Resource
    private RedisUtils redisUtils;

    public String saveCheckCode(String code) {
        String checkCodeKey = UUID.randomUUID().toString();
        redisUtils.setex(Constants.REDIS_KEY_CHECK_CODE + checkCodeKey, code, Constants.REDIS_KEY_EXPIRES_ONE_MINUTE);
        return checkCodeKey;
    }
}
