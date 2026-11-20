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
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import com.kingcmaioa.base.mapper.SuperMapper;
import com.kingcmaioa.message.entity.MessageMonitorEntity;
import com.kingcmaioa.message.entity.MessageRecordEntity;
import com.kingcmaioa.message.model.messagemonitor.MsgRecordVo;
import com.kingcmaioa.message.model.messagemonitor.RecordPagination;
import org.apache.ibatis.annotations.Mapper;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.Date;
import java.util.List;

@Mapper
public interface MessageRecordMapper extends SuperMapper<MessageRecordEntity> {
    
    default List<MessageRecordEntity> getRecordListByMonitorId(String id, RecordPagination pagination) {
        LambdaQueryWrapper<MessageRecordEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(MessageRecordEntity::getMonitorId, id);
        
        if (null != pagination.getStatus()) {
            wrapper.eq(MessageRecordEntity::getStatus, pagination.getStatus());
        }
        
        if (null != pagination.getStartTime() && null != pagination.getEndTime()) {
            wrapper.between(MessageRecordEntity::getSendTime, new Date(pagination.getStartTime()),
                    new Date(pagination.getEndTime()));
        }
        wrapper.orderByDesc(MessageRecordEntity::getSendTime);
        Page<MessageRecordEntity> page = new Page<>(pagination.getCurrentPage(), pagination.getPageSize());
        IPage<MessageRecordEntity> userIPage = this.selectPage(page, wrapper);
        return pagination.setData(userIPage.getRecords(), page.getTotal());
    }
    
    default List<MessageRecordEntity> getListByTime(Integer day) {
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime oldTime = now.minusDays(day);
        LambdaQueryWrapper<MessageRecordEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.between(MessageRecordEntity::getSendTime, oldTime, now);
        return this.selectList(wrapper);
    }
    
    default List<MsgRecordVo> getListByInterval(LocalDateTime start, LocalDateTime end) {
        MPJLambdaWrapper<MessageRecordEntity> wrapper = new MPJLambdaWrapper<>();
        wrapper.leftJoin(MessageMonitorEntity.class, MessageMonitorEntity::getId, MessageRecordEntity::getMonitorId);
        wrapper.between(MessageRecordEntity::getSendTime, start, end);
        wrapper.selectAll(MessageMonitorEntity.class);
        wrapper.selectAs(MessageMonitorEntity::getMessageType, MsgRecordVo::getMonitorId);
        return this.selectJoinList(MsgRecordVo.class, wrapper);
    }
    
    default List<MessageRecordEntity> getListByMonitorIds(List<String> monitorIds) {
        if (CollUtil.isEmpty(monitorIds)) {
            return Collections.emptyList();
        }
        LambdaQueryWrapper<MessageRecordEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.in(MessageRecordEntity::getMonitorId, monitorIds);
        return this.selectList(wrapper);
    }
}
