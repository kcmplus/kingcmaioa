/**
 *  Kingcmaioa License Agreement
 * Copyright (c) 2018-2099, http://www.kcm123.com. All rights reserved.
 * <p>
 * Use of this software is governed by the Kingcmaioa License Agreement
 * obtained after purchasing a license from Kingcmaioa.
 * <p>
 * 1. This software is for development use only under a valid license
 * from Kingcmaioa.
 * <p>
 * 2. Redistribution of this software's source code to any third party
 * without a commercial license is strictly prohibited.
 * <p>
 * 3. Licensees may copyright their own code but cannot use segments
 * from this software for such purposes. Copyright of this software
 * remains with Kingcmaioa.
 * <p>
 * Using this software signifies agreement to this License, and the software
 * must not be used for illegal purposes.
 * <p>
 * THIS KingcmaioaSofttware IS PROVIDED "AS IS", WITHOUT WARRANTY. The author is
 * not liable for any claims arising from Kingcmaioa or illegal development.
 * <p>
 * Author: 高玥贸易有限公司
 */
package com.kingcmaioa.message.service;

import com.kingcmaioa.base.Pagination;
import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.base.service.SuperService;
import com.kingcmaioa.message.entity.MessageEntity;
import com.kingcmaioa.message.entity.NoticeEntity;
import com.kingcmaioa.message.model.NoticePagination;
import com.kingcmaioa.message.model.message.MessageInfoVO;
import com.kingcmaioa.message.model.message.NoticeVO;
import com.kingcmaioa.message.model.message.PaginationMessage;
import com.kingcmaioa.message.model.message.ReplyUserVo;

import java.util.List;

/**
 * 消息实例
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2023/09/27
 */
public interface NoticeService extends SuperService<NoticeEntity> {
    
    /**
     * 列表（通知公告）
     */
    List<NoticeEntity> getNoticeList(NoticePagination pagination);
    
    List<NoticeVO> getNoticeList(List<String> list);
    
    /**
     * 列表（通知公告） 门户专用
     */
    List<NoticeEntity> getDashboardNoticeList(List<String> typeList);
    
    /**
     * 获取全部数据
     */
    List<MessageEntity> getMessageList3(PaginationMessage pagination);
    
    /**
     * 列表（通知公告/系统消息/私信消息）
     */
    List<MessageEntity> getMessageList(Pagination pagination);
    
    /**
     * 信息
     *
     * @param id 主键值
     */
    NoticeEntity getInfo(String id);
    
    /**
     * 默认消息
     *
     * @param type 类别:1-通知公告/2-系统消息
     */
    NoticeEntity getInfoDefault(int type);
    
    /**
     * 删除
     *
     * @param entity 实体对象
     */
    void delete(NoticeEntity entity);
    
    /**
     * 创建
     *
     * @param entity 实体对象
     */
    void create(NoticeEntity entity);
    
    /**
     * 更新
     *
     * @param entity 实体对象
     */
    boolean update(String id, NoticeEntity entity);
    
    /**
     * 消息已读（单条）
     *
     * @param messageId 消息主键
     */
    MessageEntity messageRead(String messageId);
    
    /**
     * 消息已读（全部）
     */
    void messageRead(List<String> idList);
    
    /**
     * 删除记录
     *
     * @param messageIds 消息Id
     */
    void deleteRecord(List<String> messageIds);
    
    /**
     * 获取消息未读数量
     *
     * @param userId 用户主键
     */
    int getUnreadCount(String userId, String enCode);
    
    /**
     * 发送消息
     *
     * @param toUserIds 发送用户
     * @param title     标题
     * @param bodyText  内容
     */
    void sentMessage(List<String> toUserIds, String title, String bodyText);
    
    /**
     * 发送消息
     *
     * @param toUserIds 发送用户
     * @param title     标题
     * @param bodyText  内容
     */
    void sentMessage(List<String> toUserIds, String title, String bodyText, UserInfo userInfo, String messageType,
            Integer type, String category);
    
    /**
     * 退出在线的WebSocket 可选参数
     *
     * @param token  Token 精准退出用户
     * @param userId 退出用户的全部会话
     */
    void logoutWebsocketByToken(String token, String userId);
    
    /**
     * 通过过期时间刷新状态
     */
    Boolean updateEnabledMark();
    
    /**
     * 首页获取当前用户信息列表
     */
    List<MessageInfoVO> getUserMessageList();
    
    void reply(String id);
    
    List<ReplyUserVo> getReplyUserList(String id, String keyword);
    
    /**
     * 根据发送配置获取数据（用于判断是否被使用）
     */
    List<NoticeEntity> getBySendId(String sendId);
}
