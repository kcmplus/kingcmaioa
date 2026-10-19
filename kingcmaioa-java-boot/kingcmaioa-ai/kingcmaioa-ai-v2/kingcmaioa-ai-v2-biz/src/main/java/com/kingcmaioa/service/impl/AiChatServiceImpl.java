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
package com.kingcmaioa.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.kingcmaioa.base.Page;
import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.constants.AiConstants;
import com.kingcmaioa.entity.AiChatEntity;
import com.kingcmaioa.entity.AiHistoryEntity;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.mapper.AiChatMapper;
import com.kingcmaioa.model.AiChatVo;
import com.kingcmaioa.model.AiForm;
import com.kingcmaioa.model.AiHisVo;
import com.kingcmaioa.model.ai.AiModel;
import com.kingcmaioa.model.ai.Message;
import com.kingcmaioa.model.ai.SendAiMessage;
import com.kingcmaioa.model.chat.MsgEnum;
import com.kingcmaioa.model.chat.SseModel;
import com.kingcmaioa.model.chat.SseUtil;
import com.kingcmaioa.service.AiChatService;
import com.kingcmaioa.service.AiHistoryService;
import com.kingcmaioa.util.AiLimitUtil;
import com.kingcmaioa.util.AiUtil;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.UserProvider;
import lombok.RequiredArgsConstructor;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * ai会话服务
 *
 * @author KINGCMAIOA开发平台组
 * @version v5.2.0 @copyright 高玥贸易有限公司 @date 2024/12/2 10:05:25
 */
@Service
@RequiredArgsConstructor
public class AiChatServiceImpl extends SuperServiceImpl<AiChatMapper, AiChatEntity> implements AiChatService {
    
    private final AiHistoryService aiHistoryService;
    
    @Override
    public String send(String keyword) {
        if ("KINGCMAIOA是什么".equals(keyword)) {
            return AiConstants.KINGCMAIOA_NAME;
        }
        if ("KINGCMAIOA的性能特点".equals(keyword)) {
            return AiConstants.KINGCMAIOA_CHARACTER;
        }
        if ("KINGCMAIOA支持哪些数据库".equals(keyword)) {
            return AiConstants.KINGCMAIOA_DATABASE;
        }
        if (!AiLimitUtil.tryAcquire(UserProvider.getLoginId())) {
            throw new DataException(MsgCode.SYS182.get());
        }
        AiModel aiModel = AiUtil.getAiModel();
        
        List<Message> messageList = new ArrayList<>();
        Message message = new Message();
        message.setRole(AiConstants.USER);
        message.setContent(keyword);
        messageList.add(message);
        return SendAiMessage.sendMessage(messageList, aiModel);
    }
    
    @Override
    public void send(SseModel sseModel) {
        try {
            String keyword = sseModel.getKeyword();
            String count = "";
            if ("KINGCMAIOA是什么".equals(keyword)) {
                count = AiConstants.KINGCMAIOA_NAME;
            } else if ("KINGCMAIOA的性能特点".equals(keyword)) {
                count = AiConstants.KINGCMAIOA_CHARACTER;
            } else if ("KINGCMAIOA支持哪些数据库".equals(keyword)) {
                count = AiConstants.KINGCMAIOA_DATABASE;
            }
            if (StringUtil.isEmpty(count)) {
                if (!AiLimitUtil.tryAcquire(UserProvider.getLoginId())) {
                    throw new DataException(MsgCode.SYS182.get());
                }
                AiModel aiModel = AiUtil.getAiModel();
                List<Message> messageList = new ArrayList<>();
                Message message = new Message();
                message.setRole(AiConstants.USER);
                message.setContent(keyword);
                messageList.add(message);
                count = SendAiMessage.sendMessage(messageList, aiModel);
            }
            List<SseModel> sseMsgList = new ArrayList<>();
            for (int i = 0; i < count.length(); i += 2) {
                SseModel msg = new SseModel();
                msg.setMsgType(MsgEnum.TEXT.getType());
                int end = Math.min(i + 2, count.length());
                msg.setContent(count.substring(i, end));
                sseMsgList.add(msg);
            }
            SseUtil.sendMessage(sseModel, sseMsgList);
        } catch (Exception e) {
            sseModel.setIsEnd(false);
            SseModel msg = new SseModel();
            msg.setContent(MsgEnum.ERROR.getMessage());
            msg.setMsgType(MsgEnum.ERROR.getType());
            List<SseModel> sseMsgList = new ArrayList<>();
            sseMsgList.add(msg);
            SseUtil.sendMessage(sseModel, sseMsgList);
        }
        
    }
    
    @Override
    public List<AiChatVo> historyList(Page page) {
        //当前用户信息
        UserInfo userInfo = UserProvider.getUser();
        QueryWrapper<AiChatEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(AiChatEntity::getCreatorUserId, userInfo.getUserId());
        queryWrapper.lambda().orderByDesc(AiChatEntity::getCreatorTime);
        if (StringUtil.isNotEmpty(page.getKeyword())) {
            queryWrapper.lambda().like(AiChatEntity::getFullName, page.getKeyword());
        }
        List<AiChatEntity> list = this.list(queryWrapper);
        return JsonUtil.getJsonToList(list, AiChatVo.class);
    }
    
    @Override
    public List<AiHisVo> historyGet(String id) {
        QueryWrapper<AiHistoryEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(AiHistoryEntity::getChatId, id);
        List<AiHistoryEntity> list = aiHistoryService.list(queryWrapper);
        return JsonUtil.getJsonToList(list, AiHisVo.class);
    }
    
    @Override
    public String historySave(AiForm form) {
        String chatId = form.getId();
        AiChatEntity chatEntity;
        if (StringUtil.isNotEmpty(chatId)) {
            chatEntity = this.getById(chatId);
        } else {
            chatEntity = new AiChatEntity();
            chatId = RandomUtil.uuId();
            chatEntity.setId(chatId);
        }
        if (StringUtil.isNotEmpty(form.getFullName())) {
            chatEntity.setFullName(form.getFullName());
        }
        this.saveOrUpdate(chatEntity);
        List<AiHisVo> data = form.getData();
        if (CollectionUtils.isNotEmpty(data)) {
            AiHisVo last = data.get(data.size() - 1);
            if (StringUtil.isEmpty(last.getId())) {
                AiHistoryEntity entity = JsonUtil.getJsonToBean(last, AiHistoryEntity.class);
                entity.setId(RandomUtil.uuId());
                entity.setChatId(chatId);
                aiHistoryService.save(entity);
            }
        }
        return chatId;
    }
    
    @Override
    public void update(String id, AiChatEntity entity) {
        if (entity != null) {
            entity.setId(id);
            this.saveOrUpdate(entity);
        }
    }
    
    @Override
    public void delete(String id) {
        
        this.removeById(id);
        QueryWrapper<AiHistoryEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(AiHistoryEntity::getChatId, id);
        aiHistoryService.remove(queryWrapper);
    }
    
    @Override
    public void deleteAll() {
        UserInfo userInfo = UserProvider.getUser();
        QueryWrapper<AiChatEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().select(AiChatEntity::getId);
        queryWrapper.lambda().eq(AiChatEntity::getCreatorUserId, userInfo.getUserId());
        queryWrapper.lambda().orderByDesc(AiChatEntity::getCreatorTime);
        List<AiChatEntity> list = this.list(queryWrapper);
        this.removeBatchByIds(list);
        List<String> idList = list.stream().map(AiChatEntity::getId).collect(Collectors.toList());
        if (!idList.isEmpty()) {
            QueryWrapper<AiHistoryEntity> wrapper = new QueryWrapper<>();
            wrapper.lambda().in(AiHistoryEntity::getChatId, idList);
            aiHistoryService.remove(wrapper);
        }
    }
}
