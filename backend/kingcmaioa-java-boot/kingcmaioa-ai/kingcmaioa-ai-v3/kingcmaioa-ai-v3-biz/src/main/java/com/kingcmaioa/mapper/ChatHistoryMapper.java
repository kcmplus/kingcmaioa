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
package com.kingcmaioa.mapper;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.base.mapper.SuperMapper;
import com.kingcmaioa.entity.ChatHistoryEntity;
import com.kingcmaioa.model.chat.ChatPage;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.UserProvider;
import org.apache.commons.lang3.StringUtils;
import org.apache.ibatis.annotations.Mapper;

import java.util.Date;
import java.util.List;

/**
 * 会话记录
 *
 */
@Mapper
public interface ChatHistoryMapper extends SuperMapper<ChatHistoryEntity> {
    
    default List<ChatHistoryEntity> getList(ChatPage page) {
        return getList(page, true);
    }
    
    default List<ChatHistoryEntity> getList(ChatPage page, boolean isDesc) {
        QueryWrapper<ChatHistoryEntity> queryWrapper = new QueryWrapper<>();
        String chatId = page.getChatId();
        if (StringUtils.isNotEmpty(chatId)) {
            queryWrapper.lambda().eq(ChatHistoryEntity::getChatId, chatId);
        }
        if (!isDesc) {
            queryWrapper.lambda().orderByAsc(ChatHistoryEntity::getCreatorTime);
        } else {
            queryWrapper.lambda().orderByDesc(ChatHistoryEntity::getCreatorTime);
        }
        return this.selectList(queryWrapper);
    }
    
    default void create(ChatHistoryEntity entity) {
        UserInfo userInfo = UserProvider.getUser();
        if (StringUtils.isEmpty(entity.getId())) {
            entity.setId(RandomUtil.uuId());
        }
        entity.setCreatorUserId(userInfo.getUserId());
        entity.setCreatorTime(new Date());
        this.insert(entity);
    }
    
    default void delete(String chatId) {
        if (StringUtils.isNotEmpty(chatId)) {
            ChatPage chatPage = new ChatPage();
            chatPage.setChatId(chatId);
            List<ChatHistoryEntity> list = getList(chatPage);
            if (CollUtil.isNotEmpty(list)) {
                this.deleteByIds(list);
            }
        }
    }
    
}
