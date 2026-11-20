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
package com.kingcmaioa.message.service.impl;

import com.baomidou.dynamic.datasource.annotation.DSTransactional;
import com.kingcmaioa.base.PageModel;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.message.entity.ImContentEntity;
import com.kingcmaioa.message.entity.ImReplyEntity;
import com.kingcmaioa.message.mapper.ImContentMapper;
import com.kingcmaioa.message.model.ImReplySavaModel;
import com.kingcmaioa.message.model.ImUnreadNumModel;
import com.kingcmaioa.message.service.ImContentService;
import com.kingcmaioa.message.service.ImReplyService;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.StringUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Optional;

/**
 * 聊天内容
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2023/09/27
 */
@Service
@RequiredArgsConstructor
public class ImContentServiceImpl extends SuperServiceImpl<ImContentMapper, ImContentEntity>
        implements ImContentService {
    
    private final ImReplyService imReplyService;
    
    @Override
    public List<ImContentEntity> getMessageList(String sendUserId, String receiveUserId, PageModel pageModel) {
        return this.baseMapper.getMessageList(sendUserId, receiveUserId, pageModel);
    }
    
    @Override
    public List<ImUnreadNumModel> getUnreadList(String receiveUserId) {
        List<ImUnreadNumModel> list = this.baseMapper.getUnreadList(receiveUserId);
        List<ImUnreadNumModel> list1 = this.baseMapper.getUnreadLists(receiveUserId);
        for (ImUnreadNumModel item : list) {
            Optional<ImUnreadNumModel> first = list1.stream()
                    .filter(q -> q.getSendUserId().equals(item.getSendUserId()))
                    .findFirst();
            if (first.isPresent()) {
                ImUnreadNumModel defaultItem = first.get();
                item.setDefaultMessage(defaultItem.getDefaultMessage());
                item.setDefaultMessageType(defaultItem.getDefaultMessageType());
                item.setDefaultMessageTime(defaultItem.getDefaultMessageTime());
            }
        }
        return list;
    }
    
    @Override
    public int getUnreadCount(String sendUserId, String receiveUserId) {
        return this.baseMapper.getUnreadCount(sendUserId, receiveUserId);
    }
    
    @Override
    @DSTransactional
    public String sendMessage(String sendUserId, String receiveUserId, String message, String messageType) {
        if (StringUtil.isEmpty(sendUserId)) {
            return "";
        }
        ImContentEntity entity = new ImContentEntity();
        entity.setId(RandomUtil.uuId());
        entity.setSendUserId(sendUserId);
        entity.setSendTime(new Date());
        entity.setReceiveUserId(receiveUserId);
        entity.setEnabledMark(0);
        entity.setContent(message);
        entity.setContentType(messageType);
        this.save(entity);
        
        //写入到会话表中
        ImReplySavaModel imReplySavaModel = new ImReplySavaModel(sendUserId, receiveUserId, entity.getSendTime());
        ImReplyEntity imReplyEntity = JsonUtil.getJsonToBean(imReplySavaModel, ImReplyEntity.class);
        imReplyService.saveImReply(imReplyEntity);
        return entity.getId();
    }
    
    @Override
    public List<ImContentEntity> readMessage(String sendUserId, String receiveUserId) {
        return this.baseMapper.readMessage(sendUserId, receiveUserId);
    }
    
    @Override
    public boolean deleteChatRecord(String sendUserId, String receiveUserId) {
        return this.baseMapper.deleteChatRecord(sendUserId, receiveUserId);
    }
}
