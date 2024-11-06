package com.easylive.web.controller;

import com.easylive.entity.component.RedisComponent;
import com.easylive.entity.config.AppConfig;
import com.easylive.entity.constants.Constants;
import com.easylive.entity.dto.SysSettingDto;
import com.easylive.entity.dto.TokenUserInfoDto;
import com.easylive.entity.dto.UploadingFileDto;
import com.easylive.entity.enums.DateTimePatternEnum;
import com.easylive.entity.enums.ResponseCodeEnum;
import com.easylive.entity.request.category.AdminGetSourceReqVO;
import com.easylive.entity.request.category.AdminUploadImageReqVO;
import com.easylive.entity.request.file.WebFilePreUploadVideoReqVO;
import com.easylive.entity.request.file.WebFileUploadVideoReqVO;
import com.easylive.entity.vo.ResponseVO;
import com.easylive.exception.BusinessException;
import com.easylive.utils.DateUtil;
import com.easylive.utils.FFmpegUtils;
import com.easylive.utils.StringTools;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.ObjectUtils;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.io.*;
import java.util.Date;

/**
 * @Author: yudaxian
 * @Description: TODO
 * @DateTime: 2024/11/5 21:38
 **/
@RestController
@RequestMapping("/file")
@Slf4j
public class FileController extends ABaseController {

    @Resource
    private AppConfig appConfig;

    @Resource
    private RedisComponent redisComponent;

    @GetMapping("/getResource")
    public void getResource(AdminGetSourceReqVO reqVO, HttpServletResponse response) {

        if (!StringTools.pathIsOk(reqVO.getSourceName())) {
            throw new BusinessException(ResponseCodeEnum.CODE_600);
        }
        String fileSuffix = StringTools.getFileSuffix(reqVO.getSourceName());
        /**
         * 判断文件后缀是否合法
         */
        if (fileSuffix == null) {
            throw new BusinessException(ResponseCodeEnum.CODE_600);
        }
        response.setContentType("image/" + fileSuffix.replace(".", ""));
        /**
         * 设置浏览器缓存时间为30天
         */
        response.setHeader("Cache-Control", "max-age=2592000");
        /**
         * 读取文件并输出到浏览器
         * cover/202411/eFyuetVRfzdClgMRFOPqmGFmioMHNs.png
         */
        readFile(response, reqVO.getSourceName());
    }

    /**
     * 分片上传（预处理），返回上传的ID和分片数量，到时候分片上传时需要用到
     * @param reqVO
     * @return
     */
    @PostMapping("/preUploadVideo")
    public ResponseVO preUploadVideo(@Validated WebFilePreUploadVideoReqVO reqVO) {
        // 拿到用户登录ID，生成DTO，存入Redis中，返回唯一ID，uploadId
        TokenUserInfoDto tokenUserInfoDto = getTokenUserInfoDto();
        String uploadId = redisComponent.savePreUploadVideoInfo(tokenUserInfoDto.getUserId(),
                reqVO.getFileName(), reqVO.getChunks());

        return getSuccessResponseVO(uploadId);
    }

    /**
     * 分片上传，根据uploadId和分片序号上传分片
     * 不分片的话，直接上传整个文件，太大了就会很慢，请求超时，所以分片，前端设置的512KB
     * @param reqVO
     * @return
     */
    @PostMapping("/uploadVideo")
    public ResponseVO uploadVideo(@Validated WebFileUploadVideoReqVO reqVO) throws IOException {
        /**
         * 1. 取出fileDto
         * 2. 校验信息，文件大小，文件后缀
         */
        TokenUserInfoDto tokenUserInfoDto = getTokenUserInfoDto();

        UploadingFileDto uploadFileDto = redisComponent.getUploadFileDto(tokenUserInfoDto.getUserId(), reqVO.getUploadId());
        if (ObjectUtils.isEmpty(uploadFileDto)) {
            throw new BusinessException("视频不存在请重新上传");
        }

        SysSettingDto sysSettingDto = redisComponent.getSysSetting();
        if (reqVO.getChunkFile().getSize() > sysSettingDto.getVideoSize() * Constants.SIZE_1MB) {
            throw new BusinessException("视频大小超出限制");
        }

        // 判断分片，因为每次上传后都需要更新redis中的fileDto
        if ((reqVO.getChunkIndex() - 1) > uploadFileDto.getChunkIndex() || reqVO.getChunkIndex() > uploadFileDto.getChunks() - 1) {
            throw new BusinessException(ResponseCodeEnum.CODE_600);
        }

        // 获取文件夹
        String folder = appConfig.getProjectFolder() + Constants.FILE_FOLDER + Constants.FILE_TEMP + uploadFileDto.getFilePath();
        /**
         * 这里直接写入分片文件，按照分片序号命名
         */
        File targetFIle = new File(folder + "/" + reqVO.getChunkIndex());
        reqVO.getChunkFile().transferTo(targetFIle);

        // 最后更新Redis中的fileDto, 更新的属性只有分片序号和文件大小
        uploadFileDto.setChunkIndex(reqVO.getChunkIndex());
        uploadFileDto.setFileSize(uploadFileDto.getFileSize() + reqVO.getChunkFile().getSize());
        redisComponent.updateUploadFileDto(tokenUserInfoDto.getUserId(), uploadFileDto);

        return getSuccessResponseVO(null);
    }


    /**
     * 读取文件，作为流输出到浏览器
     * @param response
     * @param filePath
     */
    protected void readFile(HttpServletResponse response, String filePath) {
        File file = new File(appConfig.getProjectFolder() + Constants.FILE_FOLDER + filePath);
        if (!file.exists()) {
            return;
        }
        try (OutputStream out = response.getOutputStream();
             InputStream in = new FileInputStream(file)) {
            byte[] buffer = new byte[1024];
            int len = 0;
            while ((len = in.read(buffer)) != -1) {
                out.write(buffer, 0, len);
            }
            out.flush();
        } catch (IOException e) {
            log.error("读取文件失败", e);
        }
    }
}
