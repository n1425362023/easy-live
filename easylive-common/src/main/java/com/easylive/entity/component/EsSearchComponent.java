package com.easylive.entity.component;

import com.easylive.entity.config.AppConfig;
import com.easylive.exception.BusinessException;
import lombok.extern.slf4j.Slf4j;
import org.elasticsearch.client.RequestOptions;
import org.elasticsearch.client.RestHighLevelClient;
import org.elasticsearch.client.indices.CreateIndexRequest;
import org.elasticsearch.client.indices.CreateIndexResponse;
import org.elasticsearch.client.indices.GetIndexRequest;
import org.elasticsearch.xcontent.XContentType;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.io.IOException;

/**
 * @Author: yudaxian
 * @DateTime: 2024/12/11 15:41
 **/
@Component("esSearchComponent")
@Slf4j
public class EsSearchComponent {

    @Resource
    private AppConfig appConfig;

    @Resource
    private RestHighLevelClient restHighLevelClient;

    private Boolean isExistsIndex() throws IOException {
        GetIndexRequest getIndexRequest = new GetIndexRequest(appConfig.getEsIndexVideoName());
        return restHighLevelClient.indices().exists(getIndexRequest, RequestOptions.DEFAULT);
    }
    /**
     * 创建索引，在服务启动的时候创建
     */
    public void createIndex() {
        try {
            if (isExistsIndex()) {
                return;
            }

            CreateIndexRequest request = new CreateIndexRequest(appConfig.getEsIndexVideoName());
            /**
             * 自定义的分词器，用于处理逗号分隔的字符串（tags）
             */
            request.settings("""
                    {
                      "analysis": {
                        "analyzer": {
                          "comma": {
                            "type": "pattern",
                            "pattern": ","
                          }
                        }
                      }
                    }
                    """, XContentType.JSON);
            request.mapping("""
                    {
                      "properties": {
                        "videoId": {
                          "type": "text",
                          "index": false
                        },
                        "userId": {
                          "type": "text",
                          "index": false
                        },
                        "videoCover": {
                          "type": "text",
                          "index": false
                        },
                        "videoName": {
                          "type": "text",
                          "analyzer": "ik_max_word"
                        },
                        "tags": {
                          "type": "text",
                          "analyzer": "comma"
                        },
                        "playCount": {
                          "type": "integer",
                          "index": false
                        },
                        "danmuCount": {
                          "type": "integer",
                          "index": false
                        },
                        "collectCount": {
                          "type": "integer",
                          "index": false
                        },
                        "createTime": {
                          "type": "date",
                          "format": "yyyy-MM-dd HH:mm:ss",
                          "index": false
                        }
                      }
                    }
                    """, XContentType.JSON);
            CreateIndexResponse response = restHighLevelClient.indices().create(request, RequestOptions.DEFAULT);
            Boolean acknowledged = response.isAcknowledged();
            if (!acknowledged) {
                throw new BusinessException("初始化ES失败");
            }
        } catch (Exception e) {
            log.error("初始化ES失败", e);
            throw new BusinessException("初始化ES失败");
        }
    }
}
