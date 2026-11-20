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

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.kingcmaioa.base.mapper.SuperMapper;
import com.kingcmaioa.message.entity.MessageTemplateConfigEntity;
import com.kingcmaioa.message.model.messagetemplateconfig.MessageTemplateConfigPagination;
import com.kingcmaioa.util.StringUtil;
import org.apache.ibatis.annotations.Mapper;

import java.lang.reflect.Field;
import java.util.List;

import static com.kingcmaioa.base.mapper.BillRuleMapper.LOGGER;

/**
 * 消息模板（新） 版本： V3.2.0 版权： 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>） 作者： KINGCMAIOA开发平台组 日期： 2022-08-18
 */
@Mapper
public interface MessageTemplateConfigMapper extends SuperMapper<MessageTemplateConfigEntity> {
    
    default List<MessageTemplateConfigEntity> getList(MessageTemplateConfigPagination pagination) {
        return getTypeList(pagination, pagination.getDataType());
    }
    
    default List<MessageTemplateConfigEntity> getTypeList(MessageTemplateConfigPagination pagination, String dataType) {
        QueryWrapper<MessageTemplateConfigEntity> messageTemplateNewQueryWrapper = new QueryWrapper<>();
        //关键字
        if (ObjectUtil.isNotEmpty(pagination.getKeyword())) {
            messageTemplateNewQueryWrapper.lambda()
                    .and(t -> t.like(MessageTemplateConfigEntity::getEnCode, pagination.getKeyword())
                            .or()
                            .like(MessageTemplateConfigEntity::getFullName, pagination.getKeyword()));
        }
        //模板类型
        if (ObjectUtil.isNotEmpty(pagination.getTemplateType())) {
            messageTemplateNewQueryWrapper.lambda()
                    .eq(MessageTemplateConfigEntity::getTemplateType, pagination.getTemplateType());
        }
        //消息类型
        if (ObjectUtil.isNotEmpty(pagination.getMessageType())) {
            messageTemplateNewQueryWrapper.lambda()
                    .eq(MessageTemplateConfigEntity::getMessageType, pagination.getMessageType());
        }
        //业务分类
        if (ObjectUtil.isNotEmpty(pagination.getCategory())) {
            messageTemplateNewQueryWrapper.lambda()
                    .like(MessageTemplateConfigEntity::getCategory, pagination.getCategory());
        }
        //状态
        if (ObjectUtil.isNotEmpty(pagination.getEnabledMark())) {
            int enabledMark = Integer.parseInt(pagination.getEnabledMark());
            messageTemplateNewQueryWrapper.lambda().eq(MessageTemplateConfigEntity::getEnabledMark, enabledMark);
        }
        
        //排序
        if (StringUtil.isEmpty(pagination.getSidx())) {
            messageTemplateNewQueryWrapper.lambda()
                    .orderByAsc(MessageTemplateConfigEntity::getSortCode)
                    .orderByDesc(MessageTemplateConfigEntity::getCreatorTime)
                    .orderByDesc(MessageTemplateConfigEntity::getLastModifyTime);
        } else {
            try {
                String sidx = pagination.getSidx();
                String sortOrder = pagination.getSort().toLowerCase();
                Field declaredField = MessageTemplateConfigEntity.class.getDeclaredField(sidx);
                TableField tableField = declaredField.getAnnotation(TableField.class);
                if (tableField != null && !tableField.value().isEmpty()) {
                    String columnName = tableField.value();
                    if ("asc".equals(sortOrder)) {
                        messageTemplateNewQueryWrapper.orderByAsc(columnName);
                    } else {
                        messageTemplateNewQueryWrapper.orderByDesc(columnName);
                    }
                }
            } catch (NoSuchFieldException e) {
                LOGGER.error(e.getMessage());
            }
        }
        if (!"1".equals(dataType)) {
            Page<MessageTemplateConfigEntity> page = new Page<>(pagination.getCurrentPage(), pagination.getPageSize());
            IPage<MessageTemplateConfigEntity> userIPage = this.selectPage(page, messageTemplateNewQueryWrapper);
            return pagination.setData(userIPage.getRecords(), userIPage.getTotal());
        } else {
            return this.selectList(messageTemplateNewQueryWrapper);
        }
    }
    
    default MessageTemplateConfigEntity getInfo(String id) {
        QueryWrapper<MessageTemplateConfigEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(MessageTemplateConfigEntity::getId, id);
        return this.selectOne(queryWrapper);
    }
    
    default MessageTemplateConfigEntity getInfoByEnCode(String enCode, String messageType) {
        QueryWrapper<MessageTemplateConfigEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(MessageTemplateConfigEntity::getEnCode, enCode);
        queryWrapper.lambda().eq(MessageTemplateConfigEntity::getMessageType, messageType);
        return this.selectOne(queryWrapper);
    }
    
    default boolean isExistByFullName(String fullName, String id) {
        QueryWrapper<MessageTemplateConfigEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(MessageTemplateConfigEntity::getFullName, fullName);
        if (!StringUtil.isEmpty(id)) {
            queryWrapper.lambda().ne(MessageTemplateConfigEntity::getId, id);
        }
        return this.selectCount(queryWrapper) > 0;
    }
    
    default boolean isExistByEnCode(String enCode, String id) {
        QueryWrapper<MessageTemplateConfigEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(MessageTemplateConfigEntity::getEnCode, enCode);
        if (!StringUtil.isEmpty(id)) {
            queryWrapper.lambda().ne(MessageTemplateConfigEntity::getId, id);
        }
        return this.selectCount(queryWrapper) > 0;
    }
}
