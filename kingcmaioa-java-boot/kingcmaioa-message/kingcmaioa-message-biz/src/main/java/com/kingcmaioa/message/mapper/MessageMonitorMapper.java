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

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.kingcmaioa.base.mapper.SuperMapper;
import com.kingcmaioa.message.entity.MessageMonitorEntity;
import com.kingcmaioa.message.model.messagemonitor.MessageMonitorPagination;
import com.kingcmaioa.util.StringUtil;
import org.apache.ibatis.annotations.Mapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.lang.reflect.Field;
import java.time.LocalDate;
import java.util.Collections;
import java.util.Date;
import java.util.List;

/**
 * 消息监控 版本： V3.2.0 版权： 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>） 作者： KINGCMAIOA开发平台组 日期： 2022-08-22
 */
@Mapper
public interface MessageMonitorMapper extends SuperMapper<MessageMonitorEntity> {
    
    Logger LOG = LoggerFactory.getLogger(MessageMonitorMapper.class);
    
    default List<MessageMonitorEntity> getList(MessageMonitorPagination messageMonitorPagination) {
        return getTypeList(messageMonitorPagination, messageMonitorPagination.getDataType());
    }
    
    default List<MessageMonitorEntity> getTypeList(MessageMonitorPagination messageMonitorPagination, String dataType) {
        QueryWrapper<MessageMonitorEntity> messageMonitorQueryWrapper = new QueryWrapper<>();
        //关键字
        if (ObjectUtil.isNotEmpty(messageMonitorPagination.getKeyword())) {
            messageMonitorQueryWrapper.lambda()
                    .and(t -> t.like(MessageMonitorEntity::getTitle, messageMonitorPagination.getKeyword()));
        }
        //消息类型
        if (ObjectUtil.isNotEmpty(messageMonitorPagination.getMessageType())) {
            messageMonitorQueryWrapper.lambda()
                    .eq(MessageMonitorEntity::getMessageType, messageMonitorPagination.getMessageType());
        }
        //发送时间
        if (ObjectUtil.isNotEmpty(messageMonitorPagination.getStartTime()) && ObjectUtil.isNotEmpty(
                messageMonitorPagination.getEndTime())) {
            messageMonitorQueryWrapper.lambda()
                    .ge(MessageMonitorEntity::getSendTime,
                            new Date(Long.parseLong(messageMonitorPagination.getStartTime())))
                    .le(MessageMonitorEntity::getSendTime,
                            new Date(Long.parseLong(messageMonitorPagination.getEndTime())));
            
        }
        //业务类别
        if (ObjectUtil.isNotEmpty(messageMonitorPagination.getCategory())) {
            messageMonitorQueryWrapper.lambda()
                    .like(MessageMonitorEntity::getCategory, messageMonitorPagination.getCategory());
        }
        //发送方式
        if (ObjectUtil.isNotEmpty(messageMonitorPagination.getSendType())) {
            messageMonitorQueryWrapper.lambda()
                    .eq(MessageMonitorEntity::getSendType, messageMonitorPagination.getSendType());
        }
        
        if (ObjectUtil.isNotEmpty(messageMonitorPagination.getStatus())) {
            messageMonitorQueryWrapper.lambda()
                    .eq(MessageMonitorEntity::getStatus, messageMonitorPagination.getStatus());
        }
        //排序
        if (StringUtil.isEmpty(messageMonitorPagination.getSidx())) {
            messageMonitorQueryWrapper.lambda().orderByDesc(MessageMonitorEntity::getSendTime);
        } else {
            try {
                String sidx = messageMonitorPagination.getSidx();
                String sortOrder = messageMonitorPagination.getSort().toLowerCase();
                Field declaredField = MessageMonitorEntity.class.getDeclaredField(sidx);
                TableField tableField = declaredField.getAnnotation(TableField.class);
                if (tableField != null && !tableField.value().isEmpty()) {
                    String columnName = tableField.value();
                    if ("asc".equals(sortOrder)) {
                        messageMonitorQueryWrapper.orderByAsc(columnName);
                    } else {
                        messageMonitorQueryWrapper.orderByDesc(columnName);
                    }
                }
            } catch (NoSuchFieldException e) {
                LOG.error(e.getMessage(), e);
            }
        }
        if (!"1".equals(dataType)) {
            Page<MessageMonitorEntity> page = new Page<>(messageMonitorPagination.getCurrentPage(),
                    messageMonitorPagination.getPageSize());
            IPage<MessageMonitorEntity> userIPage = this.selectPage(page, messageMonitorQueryWrapper);
            return messageMonitorPagination.setData(userIPage.getRecords(), userIPage.getTotal());
        } else {
            return this.selectList(messageMonitorQueryWrapper);
        }
    }
    
    default void create(MessageMonitorEntity entity) {
        this.insert(entity);
    }
    
    default MessageMonitorEntity getInfo(String id) {
        QueryWrapper<MessageMonitorEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(MessageMonitorEntity::getId, id);
        return this.selectOne(queryWrapper);
    }
    
    default void emptyMonitor() {
        this.deleteByIds(this.selectList(new QueryWrapper<>()));
    }
    
    default void delete(String[] ids) {
        if (ids.length > 0) {
            QueryWrapper<MessageMonitorEntity> queryWrapper = new QueryWrapper<>();
            queryWrapper.lambda().in(MessageMonitorEntity::getId, ids);
            this.deleteByIds(selectList(queryWrapper));
        }
    }
    
    default List<MessageMonitorEntity> getListByTime(Integer day) {
        if (day < 1) {
            return Collections.emptyList();
        }
        LambdaQueryWrapper<MessageMonitorEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.ge(MessageMonitorEntity::getSendTime, LocalDate.now().minusDays(day - 1L).atStartOfDay());
        return this.selectList(wrapper);
    }
    
    default List<MessageMonitorEntity> getListByMonitorIds(List<String> monitorIds) {
        if (CollUtil.isEmpty(monitorIds)) {
            return Collections.emptyList();
        }
        LambdaQueryWrapper<MessageMonitorEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.in(MessageMonitorEntity::getId, monitorIds);
        return this.selectList(wrapper);
    }
}
