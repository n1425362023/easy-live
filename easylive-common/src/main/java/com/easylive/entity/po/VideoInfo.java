package com.easylive.entity.po;

import java.util.Date;
import com.easylive.entity.enums.DateTimePatternEnum;
import com.easylive.utils.DateUtil;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;


/**
 * 视频信息（正式）
 */
public class VideoInfo implements Serializable {


	/**
	 * 视频ID
	 */
	private String videoId;

	/**
	 * 视频封面
	 */
	private String videoCover;

	/**
	 * 视频名称
	 */
	private String videoName;

	/**
	 * 用户ID
	 */
	private String userId;

	/**
	 * 创建时间
	 */
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
	@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private Date createTime;

	/**
	 * 最后更新时间
	 */
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
	@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private Date lastUpdateTime;

	/**
	 * 父级分类ID
	 */
	private Integer pCategoryId;

	/**
	 * 分类ID
	 */
	private Integer categoryId;

	/**
	 * 0：转码中，1：转码失败，2：待审核，3：审核成功，4：审核失败
	 */
	private Integer status;

	/**
	 * 0：自制，1：转载
	 */
	private Integer postType;

	/**
	 * 原资源说明
	 */
	private String originInfo;

	/**
	 * 标签
	 */
	private String tags;

	/**
	 * 简介
	 */
	private String introduction;

	/**
	 * 互动设置  0,1 : 0：关闭弹幕，1：关闭评论
	 */
	private String interaction;

	/**
	 * 持续时间（秒）
	 */
	private Integer duration;

	/**
	 * 播放数量
	 */
	private String playCount;

	/**
	 * 点赞数量
	 */
	private String likeCount;

	/**
	 * 弹幕数量
	 */
	private String danmuCount;

	/**
	 * 评论数量
	 */
	private String commentCount;

	/**
	 * 投币数量
	 */
	private String coinCount;

	/**
	 * 收藏数量
	 */
	private String collectCount;

	/**
	 * 是否推荐0：未推荐，1：已推荐
	 */
	private String recommendType;

	/**
	 * 最后播放时间
	 */
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
	@DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
	private Date lastPlayTime;

	private String nickName;

	private String avatar;

	public String getAvatar() {
		return avatar;
	}

	public void setAvatar(String avatar) {
		this.avatar = avatar;
	}

	public String getNickName() {
		return nickName;
	}

	public void setNickName(String nickName) {
		this.nickName = nickName;
	}

	public void setVideoId(String videoId){
		this.videoId = videoId;
	}

	public String getVideoId(){
		return this.videoId;
	}

	public void setVideoCover(String videoCover){
		this.videoCover = videoCover;
	}

	public String getVideoCover(){
		return this.videoCover;
	}

	public void setVideoName(String videoName){
		this.videoName = videoName;
	}

	public String getVideoName(){
		return this.videoName;
	}

	public void setUserId(String userId){
		this.userId = userId;
	}

	public String getUserId(){
		return this.userId;
	}

	public void setCreateTime(Date createTime){
		this.createTime = createTime;
	}

	public Date getCreateTime(){
		return this.createTime;
	}

	public void setLastUpdateTime(Date lastUpdateTime){
		this.lastUpdateTime = lastUpdateTime;
	}

	public Date getLastUpdateTime(){
		return this.lastUpdateTime;
	}

	public void setpCategoryId(Integer pCategoryId){
		this.pCategoryId = pCategoryId;
	}

	public Integer getpCategoryId(){
		return this.pCategoryId;
	}

	public void setCategoryId(Integer categoryId){
		this.categoryId = categoryId;
	}

	public Integer getCategoryId(){
		return this.categoryId;
	}

	public void setStatus(Integer status){
		this.status = status;
	}

	public Integer getStatus(){
		return this.status;
	}

	public void setPostType(Integer postType){
		this.postType = postType;
	}

	public Integer getPostType(){
		return this.postType;
	}

	public void setOriginInfo(String originInfo){
		this.originInfo = originInfo;
	}

	public String getOriginInfo(){
		return this.originInfo;
	}

	public void setTags(String tags){
		this.tags = tags;
	}

	public String getTags(){
		return this.tags;
	}

	public void setIntroduction(String introduction){
		this.introduction = introduction;
	}

	public String getIntroduction(){
		return this.introduction;
	}

	public void setInteraction(String interaction){
		this.interaction = interaction;
	}

	public String getInteraction(){
		return this.interaction;
	}

	public void setDuration(Integer duration){
		this.duration = duration;
	}

	public Integer getDuration(){
		return this.duration;
	}

	public void setPlayCount(String playCount){
		this.playCount = playCount;
	}

	public String getPlayCount(){
		return this.playCount;
	}

	public void setLikeCount(String likeCount){
		this.likeCount = likeCount;
	}

	public String getLikeCount(){
		return this.likeCount;
	}

	public void setDanmuCount(String danmuCount){
		this.danmuCount = danmuCount;
	}

	public String getDanmuCount(){
		return this.danmuCount;
	}

	public void setCommentCount(String commentCount){
		this.commentCount = commentCount;
	}

	public String getCommentCount(){
		return this.commentCount;
	}

	public void setCoinCount(String coinCount){
		this.coinCount = coinCount;
	}

	public String getCoinCount(){
		return this.coinCount;
	}

	public void setCollectCount(String collectCount){
		this.collectCount = collectCount;
	}

	public String getCollectCount(){
		return this.collectCount;
	}

	public void setRecommendType(String recommendType){
		this.recommendType = recommendType;
	}

	public String getRecommendType(){
		return this.recommendType;
	}

	public void setLastPlayTime(Date lastPlayTime){
		this.lastPlayTime = lastPlayTime;
	}

	public Date getLastPlayTime(){
		return this.lastPlayTime;
	}

	@Override
	public String toString (){
		return "视频ID:"+(videoId == null ? "空" : videoId)+"，视频封面:"+(videoCover == null ? "空" : videoCover)+"，视频名称:"+(videoName == null ? "空" : videoName)+"，用户ID:"+(userId == null ? "空" : userId)+"，创建时间:"+(createTime == null ? "空" : DateUtil.format(createTime, DateTimePatternEnum.YYYY_MM_DD_HH_MM_SS.getPattern()))+"，最后更新时间:"+(lastUpdateTime == null ? "空" : DateUtil.format(lastUpdateTime, DateTimePatternEnum.YYYY_MM_DD_HH_MM_SS.getPattern()))+"，父级分类ID:"+(pCategoryId == null ? "空" : pCategoryId)+"，分类ID:"+(categoryId == null ? "空" : categoryId)+"，0：转码中，1：转码失败，2：待审核，3：审核成功，4：审核失败:"+(status == null ? "空" : status)+"，0：自制，1：转载:"+(postType == null ? "空" : postType)+"，原资源说明:"+(originInfo == null ? "空" : originInfo)+"，标签:"+(tags == null ? "空" : tags)+"，简介:"+(introduction == null ? "空" : introduction)+"，互动设置:"+(interaction == null ? "空" : interaction)+"，持续时间（秒）:"+(duration == null ? "空" : duration)+"，播放数量:"+(playCount == null ? "空" : playCount)+"，点赞数量:"+(likeCount == null ? "空" : likeCount)+"，弹幕数量:"+(danmuCount == null ? "空" : danmuCount)+"，评论数量:"+(commentCount == null ? "空" : commentCount)+"，投币数量:"+(coinCount == null ? "空" : coinCount)+"，收藏数量:"+(collectCount == null ? "空" : collectCount)+"，是否推荐0：未推荐，1：已推荐:"+(recommendType == null ? "空" : recommendType)+"，最后播放时间:"+(lastPlayTime == null ? "空" : DateUtil.format(lastPlayTime, DateTimePatternEnum.YYYY_MM_DD_HH_MM_SS.getPattern()));
	}
}
