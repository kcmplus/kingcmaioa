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

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.kingcmaioa.base.PageModel;
import com.kingcmaioa.base.mapper.SuperMapper;
import com.kingcmaioa.message.entity.ImContentEntity;
import com.kingcmaioa.message.model.ImUnreadNumModel;
import com.kingcmaioa.util.StringUtil;
import org.apache.commons.lang3.StringUtils;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * 聊天内容
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2023/09/27
 */
@Mapper
public interface ImContentMapper extends SuperMapper<ImContentEntity> {
    
    List<ImUnreadNumModel> getUnreadList(@Param("receiveUserId") String receiveUserId);
    
    List<ImUnreadNumModel> getUnreadLists(@Param("receiveUserId") String receiveUserId);
    
    int readMessage(@Param("map") Map<String, String> map);
    
    default List<ImContentEntity> readMessage(String sendUserId, String receiveUserId) {
        QueryWrapper<ImContentEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ImContentEntity::getSendUserId, sendUserId);
        queryWrapper.lambda().eq(ImContentEntity::getReceiveUserId, receiveUserId);
        queryWrapper.lambda().eq(ImContentEntity::getEnabledMark, 0);
        List<ImContentEntity> list = this.selectList(queryWrapper);
        for (ImContentEntity entity : list) {
            entity.setEnabledMark(1);
            entity.setReceiveTime(new Date());
            this.updateById(entity);
        }
        return list;
    }
    
    default List<ImContentEntity> getMessageList(String sendUserId, String receiveUserId, PageModel pageModel) {
        if (pageModel == null) {
            return Collections.emptyList();
        }
        QueryWrapper<ImContentEntity> queryWrapper = new QueryWrapper<>();
        //发件人、收件人
        if (!StringUtil.isEmpty(sendUserId) && !StringUtil.isEmpty(receiveUserId)) {
            
            queryWrapper.lambda().and(wrapper -> {
                wrapper.eq(ImContentEntity::getSendUserId, sendUserId);
                wrapper.eq(ImContentEntity::getReceiveUserId, receiveUserId);
                wrapper.or().eq(ImContentEntity::getSendUserId, receiveUserId);
                wrapper.eq(ImContentEntity::getReceiveUserId, sendUserId);
            });
            queryWrapper.lambda().and(wrapper -> {
                wrapper.isNull(ImContentEntity::getDeleteUserId);
                wrapper.or().ne(ImContentEntity::getDeleteUserId, receiveUserId);
            });
            
        }
        
        //关键字查询
        if (pageModel.getKeyword() != null) {
            queryWrapper.lambda().like(ImContentEntity::getContent, pageModel.getKeyword());
            //排序
            pageModel.setSidx("f_send_time");
        }
        
        if (StringUtils.isEmpty(pageModel.getSidx())) {
            queryWrapper.lambda().orderByDesc(ImContentEntity::getSendTime);
        } else {
            queryWrapper = "asc".equalsIgnoreCase(pageModel.getSord()) ? queryWrapper.orderByAsc(pageModel.getSidx())
                    : queryWrapper.orderByDesc(pageModel.getSidx());
        }
        Page<ImContentEntity> page = new Page<>(pageModel.getPage(), pageModel.getRows());
        IPage<ImContentEntity> iPage = this.selectPage(page, queryWrapper);
        return pageModel.setData(iPage.getRecords(), page.getTotal());
    }
    
    default int getUnreadCount(String sendUserId, String receiveUserId) {
        QueryWrapper<ImContentEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .eq(ImContentEntity::getSendUserId, sendUserId)
                .eq(ImContentEntity::getReceiveUserId, receiveUserId)
                .eq(ImContentEntity::getEnabledMark, 0);
        return this.selectCount(queryWrapper).intValue();
    }
    
    default boolean deleteChatRecord(String sendUserId, String receiveUserId) {
        QueryWrapper<ImContentEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().and(t -> {
            t.eq(ImContentEntity::getSendUserId, receiveUserId).eq(ImContentEntity::getReceiveUserId, sendUserId).or();
            t.eq(ImContentEntity::getReceiveUserId, receiveUserId).eq(ImContentEntity::getSendUserId, sendUserId);
        });
        List<ImContentEntity> list = this.selectList(queryWrapper);
        for (ImContentEntity entity : list) {
            if (entity.getDeleteUserId() != null && !entity.getDeleteUserId().equals(sendUserId)) {
                entity.setDeleteMark(1);
                this.updateById(entity);
            }
            entity.setDeleteUserId(sendUserId);
            this.updateById(entity);
        }
        QueryWrapper<ImContentEntity> wrapper = new QueryWrapper<>();
        wrapper.lambda().eq(ImContentEntity::getDeleteMark, 1);
        this.delete(wrapper);
        return false;
    }
}

