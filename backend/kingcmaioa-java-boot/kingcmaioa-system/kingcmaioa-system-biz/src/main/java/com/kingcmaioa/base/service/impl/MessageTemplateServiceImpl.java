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
package com.kingcmaioa.base.service.impl;

import com.baomidou.dynamic.datasource.annotation.DSTransactional;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.kingcmaioa.base.Pagination;
import com.kingcmaioa.base.entity.MessageTemplateEntity;
import com.kingcmaioa.base.mapper.MessageTemplateMapper;
import com.kingcmaioa.base.service.MessageTemplateService;
import com.kingcmaioa.base.service.SuperServiceImpl;
import org.jetbrains.annotations.NotNull;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 消息模板
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024年12月8日17:40:37
 */
@Service
public class MessageTemplateServiceImpl extends SuperServiceImpl<MessageTemplateMapper, MessageTemplateEntity>
        implements MessageTemplateService {
    
    @Override
    public List<MessageTemplateEntity> getList() {
        return this.baseMapper.getList();
    }
    
    @Override
    public List<MessageTemplateEntity> getList(Pagination pagination, Boolean filter) {
        return this.baseMapper.getList(pagination, filter);
    }
    
    @Override
    public MessageTemplateEntity getInfo(String id) {
        return this.baseMapper.getInfo(id);
    }
    
    @Override
    @DSTransactional
    public void create(MessageTemplateEntity entity) {
        this.baseMapper.create(entity);
    }
    
    @Override
    @DSTransactional
    public boolean update(String id, MessageTemplateEntity entity) {
        return this.baseMapper.update(id, entity);
    }
    
    @Override
    public void delete(MessageTemplateEntity entity) {
        this.baseMapper.deleteById(entity.getId());
    }
    
    @Override
    public boolean isExistByFullName(String fullName, String id) {
        return this.baseMapper.isExistByFullName(fullName, id);
    }
    
    @Override
    public boolean isExistByEnCode(String enCode, String id) {
        return this.baseMapper.isExistByEnCode(enCode, id);
    }
    
    @Override
    public List<MessageTemplateEntity> getListByTemplateIds(@NotNull List<String> collect, String messageType) {
        LambdaQueryWrapper<MessageTemplateEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.in(MessageTemplateEntity::getTemplateId, collect);
        wrapper.eq(MessageTemplateEntity::getMessageType, messageType);
        return baseMapper.selectList(wrapper);
    }
    
}




