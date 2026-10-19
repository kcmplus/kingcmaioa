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
package com.kingcmaioa.message.mapper;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.support.SFunction;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.kingcmaioa.base.Pagination;
import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.base.mapper.SuperMapper;
import com.kingcmaioa.message.entity.MessageEntity;
import com.kingcmaioa.message.model.message.PaginationMessage;
import com.kingcmaioa.message.util.PushMessageUtil;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.UserProvider;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.beans.BeanUtils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 消息接收
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2023/09/27
 */
@Mapper
public interface MessageMapper extends SuperMapper<MessageEntity> {
    
    default List<MessageEntity> getMessageList(Pagination pagination) {
        PaginationMessage paginationMessage = BeanUtil.copyProperties(pagination, PaginationMessage.class);
        return this.getMessageList3(paginationMessage);
    }
    
    default List<MessageEntity> getMessageList3(PaginationMessage pagination) {
        PaginationMessage paginationMessage = BeanUtil.copyProperties(pagination, PaginationMessage.class);
        List<MessageEntity> messageColumnList = getMessageColumnList(paginationMessage, MessageEntity::getId,
                MessageEntity::getUserId, MessageEntity::getType, MessageEntity::getTitle, MessageEntity::getFlowType,
                MessageEntity::getIsRead, MessageEntity::getSortCode, MessageEntity::getCreatorTime,
                MessageEntity::getCreatorUserId);
        return pagination.setData(messageColumnList, paginationMessage.getTotal());
    }
    
    default List<MessageEntity> getMessageColumnList(PaginationMessage pagination,
            SFunction<MessageEntity, ?>... columns) {
        QueryWrapper<MessageEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().select(MessageEntity::getId);
        if (StringUtil.isNotEmpty(pagination.getUserId())) {
            queryWrapper.lambda().eq(MessageEntity::getUserId, pagination.getUserId());
        } else {
            queryWrapper.lambda().eq(MessageEntity::getUserId, UserProvider.getLoginUserId());
        }
        if (pagination.getType() != null) {
            queryWrapper.lambda().eq(MessageEntity::getType, pagination.getType());
        }
        
        if (pagination.getNotType() != null) {
            queryWrapper.lambda().ne(MessageEntity::getType, pagination.getNotType());
        }
        
        if (pagination.getCategory() != null) {
            queryWrapper.lambda().like(MessageEntity::getCategory, pagination.getCategory());
        }
        
        if (pagination.getIsRead() != null) {
            queryWrapper.lambda().eq(MessageEntity::getIsRead, pagination.getIsRead());
        }
        if (StringUtil.isNotEmpty(pagination.getKeyword())) {
            queryWrapper.lambda().like(MessageEntity::getTitle, pagination.getKeyword());
        }
        queryWrapper.lambda().orderByDesc(MessageEntity::getCreatorTime);
        Page<MessageEntity> page = new Page<>(pagination.getCurrentPage(), pagination.getPageSize());
        IPage<MessageEntity> userIPage = this.selectPage(page, queryWrapper);
        
        List<String> ids = userIPage.getRecords().stream().map(MessageEntity::getId).collect(Collectors.toList());
        List<MessageEntity> list = new ArrayList<>();
        if (CollUtil.isNotEmpty(ids)) {
            QueryWrapper<MessageEntity> wrapper = new QueryWrapper<>();
            if (columns != null && columns.length > 0) {
                wrapper.lambda().select(columns);
            }
            wrapper.lambda().in(MessageEntity::getId, ids);
            wrapper.lambda().orderByDesc(MessageEntity::getCreatorTime);
            list = this.selectList(wrapper);
        }
        return pagination.setData(list, page.getTotal());
    }
    
    default void messageRead(List<String> idList) {
        if (CollUtil.isNotEmpty(idList)) {
            QueryWrapper<MessageEntity> queryWrapper = new QueryWrapper<>();
            queryWrapper.lambda().in(MessageEntity::getId, idList);
            List<MessageEntity> entitys = this.selectList(queryWrapper);
            if (!entitys.isEmpty()) {
                for (MessageEntity entity : entitys) {
                    entity.setIsRead(1);
                    this.updateById(entity);
                }
            }
        }
        
    }
    
    default void deleteRecord(List<String> messageIds) {
        // 删除已读表
        QueryWrapper<MessageEntity> queryWrapper = new QueryWrapper<>();
        if (!messageIds.isEmpty()) {
            queryWrapper.lambda().in(MessageEntity::getId, messageIds);
        }
        // 通过id删除无需判断接收人
        queryWrapper.lambda().eq(MessageEntity::getUserId, UserProvider.getLoginUserId());
        this.deleteByIds(selectList(queryWrapper));
    }
    
    default void sentMessage(List<String> toUserIds, String title) {
        this.sentMessage(toUserIds, title, null);
    }
    
    default void sentMessage(List<String> toUserIds, String title, String bodyText) {
        UserInfo userInfo = UserProvider.getUser();
        
        MessageEntity messageEntity = new MessageEntity();
        messageEntity.setTitle(title);
        messageEntity.setType(2);
        messageEntity.setFlowType(1);
        messageEntity.setIsRead(0);
        Map<String, MessageEntity> map = new HashMap<>();
        for (String item : toUserIds) {
            MessageEntity messageEntitys = new MessageEntity();
            BeanUtils.copyProperties(messageEntity, messageEntitys);
            messageEntitys.setId(RandomUtil.uuId());
            messageEntitys.setUserId(item);
            messageEntitys.setBodyText(bodyText);
            this.insert(messageEntitys);
            map.put(messageEntitys.getUserId(), messageEntitys);
        }
        //消息推送 - PC端
        PushMessageUtil.pushMessage(map, userInfo, 2);
    }
    
    default MessageEntity getInfo(String id) {
        LambdaQueryWrapper<MessageEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(MessageEntity::getId, id);
        return this.selectOne(wrapper);
    }
    
    default int getUnReadNum(String userId, String id) {
        LambdaQueryWrapper<MessageEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(MessageEntity::getUserId, userId);
        wrapper.eq(MessageEntity::getIsRead, 0);
        wrapper.like(MessageEntity::getCategory, id);
        return Math.toIntExact(selectCount(wrapper));
    }
}
