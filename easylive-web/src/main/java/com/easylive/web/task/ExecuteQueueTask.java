package com.easylive.web.task;

import com.easylive.entity.component.RedisComponent;
import com.easylive.entity.constants.Constants;
import com.easylive.entity.enums.DateTimePatternEnum;
import com.easylive.entity.po.VideoInfoFilePost;
import com.easylive.service.VideoInfoPostService;
import com.easylive.utils.DateUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.util.ObjectUtils;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import java.util.Date;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * @Author: yudaxian
 * @DateTime: 2024/11/9 21:41
 **/
@Component
@Slf4j
public class ExecuteQueueTask {

    private ExecutorService executorService = Executors.newFixedThreadPool(Constants.LENGTH_2);

    @Resource
    private RedisComponent redisComponent;

    @Resource
    private VideoInfoPostService videoInfoPostService;

    /**
     * postConstruct 表示启动项目后就执行该方法
     */
    @PostConstruct
    public void consumeTransferFileQueue() {
        /**
         * 需要启动一个线程，不然就阻塞了主线程，会卡住
         */
        executorService.execute(() -> {
            while (true) {
                try {
                    VideoInfoFilePost videoInfoFilePost = redisComponent.getFileTransferQueue();
                    if (ObjectUtils.isEmpty(videoInfoFilePost)) {
//                        log.info("{} ---- 没有消息需要处理，sleep 5秒", DateUtil.format(new Date(), DateTimePatternEnum.YYYY_MM_DD_HH_MM_SS.getPattern()));
                        /**
                         * 线程休眠5秒，防止无限循环
                         */
                        Thread.sleep(5000);
                        continue;
                    }
                    videoInfoPostService.transferVideoFile(videoInfoFilePost);
                } catch (Exception e) {
                    log.error("处理文件转码异常");
                    e.printStackTrace();
                }

            }
        });
    }

}
