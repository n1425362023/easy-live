package com.easylive.entity.response.account;

/**
 * @Author: yudaxian
 * @Description: 获取验证码返回值对象
 * @DateTime: 2024/10/16 23:08
 **/
public class CheckCodeRspVO {
    /**
     * 验证码 base64
     */
    private String checkCode;

    /**
     * 验证码 key UUID
     */
    private String checkCodeKey;

    public String getCheckCode() {
        return checkCode;
    }

    public void setCheckCode(String checkCode) {
        this.checkCode = checkCode;
    }

    public String getCheckCodeKey() {
        return checkCodeKey;
    }

    public void setCheckCodeKey(String checkCodeKey) {
        this.checkCodeKey = checkCodeKey;
    }
}
