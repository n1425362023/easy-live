package com.easylive.service;

import java.util.List;

import com.easylive.entity.dto.TokenUserInfoDto;
import com.easylive.entity.query.UserInfoQuery;
import com.easylive.entity.po.UserInfo;
import com.easylive.entity.vo.PaginationResultVO;


/**
 * 用户信息表 业务接口
 */
public interface UserInfoService {

	/**
	 * 根据条件查询列表
	 */
	List<UserInfo> findListByParam(UserInfoQuery param);

	/**
	 * 根据条件查询列表
	 */
	Integer findCountByParam(UserInfoQuery param);

	/**
	 * 分页查询
	 */
	PaginationResultVO<UserInfo> findListByPage(UserInfoQuery param);

	/**
	 * 新增
	 */
	Integer add(UserInfo bean);

	/**
	 * 批量新增
	 */
	Integer addBatch(List<UserInfo> listBean);

	/**
	 * 批量新增/修改
	 */
	Integer addOrUpdateBatch(List<UserInfo> listBean);

	/**
	 * 多条件更新
	 */
	Integer updateByParam(UserInfo bean,UserInfoQuery param);

	/**
	 * 多条件删除
	 */
	Integer deleteByParam(UserInfoQuery param);

	/**
	 * 根据UserId查询对象
	 */
	UserInfo getUserInfoByUserId(String userId);


	/**
	 * 根据UserId修改
	 */
	Integer updateUserInfoByUserId(UserInfo bean,String userId);


	/**
	 * 根据UserId删除
	 */
	Integer deleteUserInfoByUserId(String userId);


	/**
	 * 根据Email查询对象
	 */
	UserInfo getUserInfoByEmail(String email);


	/**
	 * 根据Email修改
	 */
	Integer updateUserInfoByEmail(UserInfo bean,String email);


	/**
	 * 根据Email删除
	 */
	Integer deleteUserInfoByEmail(String email);


	/**
	 * 根据NickName查询对象
	 */
	UserInfo getUserInfoByNickName(String nickName);


	/**
	 * 根据NickName修改
	 */
	Integer updateUserInfoByNickName(UserInfo bean,String nickName);


	/**
	 * 根据NickName删除
	 */
	Integer deleteUserInfoByNickName(String nickName);

	/**
	 * 注册
	 * @param email
	 * @param registerPassword
	 * @param nickName
	 */
    void register(String email, String registerPassword, String nickName);

	/**
	 * 登录
	 * @param email
	 * @param password
	 * @param ipAddr
	 * @return
	 */
	TokenUserInfoDto login(String email, String password, String ipAddr);

	/**
	 * 获取用户信息
	 * @param currentUserId 当前登录的用户ID
	 * @param userId  查看的用户ID，如果不一样，需要展示关注按钮
	 * @return
	 */
	UserInfo getUserDetailInfo(String currentUserId, String userId);

	/**
	 * 更新用户信息，需要更新会话信息
	 * @param userInfo
	 * @param tokenUserInfoDto
	 */
	void updateUserInfo(UserInfo userInfo, TokenUserInfoDto tokenUserInfoDto);
}