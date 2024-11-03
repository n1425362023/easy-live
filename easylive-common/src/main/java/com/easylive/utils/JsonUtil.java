package com.easylive.utils;

import com.fasterxml.jackson.databind.ObjectMapper;

/**
 * @Author: yudaxian
 * @Description: TODO
 * @DateTime: 2024/11/3 15:44
 **/
public class JsonUtil {
    private static final ObjectMapper jsonMapper = new ObjectMapper();

    public static  <T> T toObj(String str, Class<T> clz) {
        try {
            return jsonMapper.readValue(str, clz);
        } catch (Exception e) {
            throw new UnsupportedOperationException(e);
        }
    }

    public static <T> String toStr(T t) {
        try {
            return jsonMapper.writeValueAsString(t);
        } catch (Exception e) {
            throw new UnsupportedOperationException(e);
        }
    }
}
