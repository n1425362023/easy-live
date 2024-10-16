package com.easylive.entity.constants;

/**
 * @Author: yudaxian
 * @Description: 常量类
 * @DateTime: 2024/10/16 22:57
 **/
public class Constants {
    /**
     * 项目 Redis key前缀
     */
    private static final String REDIS_KEY_PREFIX = "easylive:";
    /**
     * 验证码key
     */
    public static final String REDIS_KEY_CHECK_CODE = REDIS_KEY_PREFIX + "checkcode:";
    /**
     * 时间单位：60秒 （毫秒）
     */
    public static final Integer REDIS_KEY_EXPIRES_ONE_MINUTE = 1000 * 60;
}
