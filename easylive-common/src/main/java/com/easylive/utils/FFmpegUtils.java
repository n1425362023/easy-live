package com.easylive.utils;

import com.easylive.entity.config.AppConfig;
import com.easylive.entity.constants.Constants;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

/**
 * @Author: yudaxian
 * @Description: TODO
 * @DateTime: 2024/11/5 22:13
 **/
@Component
public class FFmpegUtils {

    @Resource
    private AppConfig appConfig;

    public void createImageThumbnail(String filePath) {
        /**
         * 生成缩略图命令：
         * ffmpeg -i input.jpg -vf scale=200:-1 output.jpg
         */
        String CMD = "ffmpeg -i \"%s\" -vf scale=200:-1 \"%s\"";
        /**
         * %s 代表输入文件路径，%s 代表输出文件路径
         */
        CMD = String.format(CMD, filePath, filePath + Constants.IMAGE_THUMBNAIL_SUFFIX);
        /**
         * 用这个工具类执行命令，显示执行日志
         */
        ProcessUtils.executeCommand(CMD, appConfig.getShowFfmpegLog());
    }

}
