package com.easylive.service.impl;

import java.util.Date;
import java.util.List;

import javax.annotation.Resource;

import com.easylive.entity.dto.UserMessageCountDTO;
import com.easylive.entity.dto.UserMessageExtendDTO;
import com.easylive.entity.enums.MessageReadTypeEnum;
import com.easylive.entity.enums.MessageTypeEnum;
import com.easylive.entity.enums.ResponseCodeEnum;
import com.easylive.entity.po.VideoComment;
import com.easylive.entity.po.VideoInfo;
import com.easylive.entity.po.VideoInfoPost;
import com.easylive.entity.query.*;
import com.easylive.exception.BusinessException;
import com.easylive.mappers.VideoCommentMapper;
import com.easylive.mappers.VideoInfoMapper;
import com.easylive.mappers.VideoInfoPostMapper;
import com.easylive.utils.JsonUtil;
import org.apache.commons.lang3.ArrayUtils;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import com.easylive.entity.enums.PageSize;
import com.easylive.entity.po.UserMessage;
import com.easylive.entity.vo.PaginationResultVO;
import com.easylive.mappers.UserMessageMapper;
import com.easylive.service.UserMessageService;
import com.easylive.utils.StringTools;


/**
 * 用户消息表 业务接口实现
 */
@Service("userMessageService")
public class UserMessageServiceImpl implements UserMessageService {

	@Resource
	private UserMessageMapper<UserMessage, UserMessageQuery> userMessageMapper;

	@Resource
	private VideoInfoMapper<VideoInfo, VideoInfoQuery> videoInfoMapper;

	@Resource
	private VideoCommentMapper<VideoComment, VideoCommentQuery> videoCommentMapper;

	@Resource
	private VideoInfoPostMapper<VideoInfoPost, VideoInfoPostQuery> videoInfoPostMapper;

	/**
	 * 根据条件查询列表
	 */
	@Override
	public List<UserMessage> findListByParam(UserMessageQuery param) {
		return this.userMessageMapper.selectList(param);
	}

	/**
	 * 根据条件查询列表
	 */
	@Override
	public Integer findCountByParam(UserMessageQuery param) {
		return this.userMessageMapper.selectCount(param);
	}

	/**
	 * 分页查询方法
	 */
	@Override
	public PaginationResultVO<UserMessage> findListByPage(UserMessageQuery param) {
		int count = this.findCountByParam(param);
		int pageSize = param.getPageSize() == null ? PageSize.SIZE15.getSize() : param.getPageSize();

		SimplePage page = new SimplePage(param.getPageNo(), count, pageSize);
		param.setSimplePage(page);
		List<UserMessage> list = this.findListByParam(param);
		PaginationResultVO<UserMessage> result = new PaginationResultVO(count, page.getPageSize(), page.getPageNo(), page.getPageTotal(), list);
		return result;
	}

	/**
	 * 新增
	 */
	@Override
	public Integer add(UserMessage bean) {
		return this.userMessageMapper.insert(bean);
	}

	/**
	 * 批量新增
	 */
	@Override
	public Integer addBatch(List<UserMessage> listBean) {
		if (listBean == null || listBean.isEmpty()) {
			return 0;
		}
		return this.userMessageMapper.insertBatch(listBean);
	}

	/**
	 * 批量新增或者修改
	 */
	@Override
	public Integer addOrUpdateBatch(List<UserMessage> listBean) {
		if (listBean == null || listBean.isEmpty()) {
			return 0;
		}
		return this.userMessageMapper.insertOrUpdateBatch(listBean);
	}

	/**
	 * 多条件更新
	 */
	@Override
	public Integer updateByParam(UserMessage bean, UserMessageQuery param) {
		StringTools.checkParam(param);
		return this.userMessageMapper.updateByParam(bean, param);
	}

	/**
	 * 多条件删除
	 */
	@Override
	public Integer deleteByParam(UserMessageQuery param) {
		StringTools.checkParam(param);
		return this.userMessageMapper.deleteByParam(param);
	}

	/**
	 * 根据MessageId获取对象
	 */
	@Override
	public UserMessage getUserMessageByMessageId(Integer messageId) {
		return this.userMessageMapper.selectByMessageId(messageId);
	}

	/**
	 * 根据MessageId修改
	 */
	@Override
	public Integer updateUserMessageByMessageId(UserMessage bean, Integer messageId) {
		return this.userMessageMapper.updateByMessageId(bean, messageId);
	}

	/**
	 * 根据MessageId删除
	 */
	@Override
	public Integer deleteUserMessageByMessageId(Integer messageId) {
		return this.userMessageMapper.deleteByMessageId(messageId);
	}

	@Override
	@Async
	public void saveUserMessage(String videoId, String sendUserId, MessageTypeEnum messageTypeEnum, String content, Integer replyCommentId) {
		VideoInfo videoInfo = videoInfoMapper.selectByVideoId(videoId);
		if (videoInfo == null) {
			return;
		}
		UserMessageExtendDTO userMessageExtendDTO = new UserMessageExtendDTO();
		userMessageExtendDTO.setMessageContent(content);

		// 收到人ID
		String receiverUserId = videoInfo.getUserId();

		// 收藏，点赞，已经记录的不再记录，只发送一次消息
		if (ArrayUtils.contains(new Integer[]{MessageTypeEnum.LIKE.getType(), MessageTypeEnum.COLLECTION.getType()}, messageTypeEnum.getType())) {
			UserMessageQuery userMessageQuery = new UserMessageQuery();
			userMessageQuery.setUserId(receiverUserId);
			userMessageQuery.setVideoId(videoId);
			userMessageQuery.setMessageType(messageTypeEnum.getType());
			Integer count = userMessageMapper.selectCount(userMessageQuery);
			if (count > 0) {
				return;
			}
		}

		UserMessage userMessage = new UserMessage();
		userMessage.setUserId(receiverUserId);
		userMessage.setVideoId(videoId);
		userMessage.setMessageType(messageTypeEnum.getType());
		userMessage.setSendUserId(sendUserId);
		userMessage.setReadType(MessageReadTypeEnum.UNREAD.getType());
		userMessage.setCreateTime(new Date());

		// 评论特殊处理
		if (replyCommentId != null) {
			VideoComment videoComment = videoCommentMapper.selectByCommentId(replyCommentId);
			if (null != videoComment) {
				receiverUserId = videoComment.getUserId();
				userMessageExtendDTO.setMessageContentReply(videoComment.getContent());
			}
		}
		// 自己给自己点赞，不发消息
		if (receiverUserId.equals(sendUserId)) {
			return;
		}
		// 系统消息
		if (messageTypeEnum == MessageTypeEnum.SYS) {
			VideoInfoPost videoInfoPost = videoInfoPostMapper.selectByVideoId(videoId);
			Integer status = videoInfoPost.getStatus();
			userMessageExtendDTO.setAuditStatus(status);
		}
		userMessage.setExtendJson(JsonUtil.convertObjToStr(userMessageExtendDTO));
		userMessageMapper.insert(userMessage);
	}

	@Override
	public List<UserMessageCountDTO> findNoReadCountGroup(String userId) {
		return userMessageMapper.selectNoReadCountGroup(userId);
	}

	@Override
	public void readAllMessages(String userId, Integer messageType) {
		MessageTypeEnum messageTypeEnum = MessageTypeEnum.getByType(messageType);
		if (messageTypeEnum == null) {
			throw new BusinessException(ResponseCodeEnum.CODE_600);
		}
		UserMessageQuery userMessageQuery = new UserMessageQuery();
		userMessageQuery.setUserId(userId);
		userMessageQuery.setReadType(MessageReadTypeEnum.UNREAD.getType());
		userMessageQuery.setMessageType(messageType);

		UserMessage updateBean = new UserMessage();
		updateBean.setReadType(MessageReadTypeEnum.READ.getType());
		userMessageMapper.updateByParam(updateBean, userMessageQuery);
	}

	@Override
	public void deleteMessage(String userId, Integer messageId) {
		UserMessageQuery userMessageQuery = new UserMessageQuery();
		userMessageQuery.setUserId(userId);
		userMessageQuery.setMessageId(messageId);
		userMessageQuery.setReadType(MessageReadTypeEnum.READ.getType());
		userMessageMapper.deleteByParam(userMessageQuery);
	}
}