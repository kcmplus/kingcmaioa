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
import com.kingcmaioa.base.entity.SuperBaseEntity;
import com.kingcmaioa.base.mapper.SuperMapper;
import com.kingcmaioa.message.entity.SendMessageConfigEntity;
import com.kingcmaioa.message.model.sendmessageconfig.SendMessageConfigPagination;
import com.kingcmaioa.util.StringUtil;
import org.apache.commons.lang3.StringUtils;
import org.apache.ibatis.annotations.Mapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 消息发送配置 版本： V3.2.0 版权： 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>） 作者： KINGCMAIOA开发平台组 日期： 2022-08-19
 */
@Mapper
public interface SendMessageConfigMapper extends SuperMapper<SendMessageConfigEntity> {
    
    Logger LOG = LoggerFactory.getLogger(SendMessageConfigMapper.class);
    
    default List<SendMessageConfigEntity> getList(SendMessageConfigPagination sendMessageConfigPagination,
            String dataType) {
        QueryWrapper<SendMessageConfigEntity> sendMessageConfigQueryWrapper = new QueryWrapper<>();
        //关键字
        if (ObjectUtil.isNotEmpty(sendMessageConfigPagination.getKeyword())) {
            sendMessageConfigQueryWrapper.lambda()
                    .and(t -> t.like(SendMessageConfigEntity::getEnCode, sendMessageConfigPagination.getKeyword())
                            .or()
                            .like(SendMessageConfigEntity::getFullName, sendMessageConfigPagination.getKeyword()));
        }
        //模板类型
        if (ObjectUtil.isNotEmpty(sendMessageConfigPagination.getTemplateType())) {
            sendMessageConfigQueryWrapper.lambda()
                    .eq(SendMessageConfigEntity::getTemplateType, sendMessageConfigPagination.getTemplateType());
        }
        
        //业务类别
        if (StringUtils.isNoneEmpty(sendMessageConfigPagination.getCategory())) {
            if (sendMessageConfigPagination.getCategory().contains(",")) {
                String[] split = sendMessageConfigPagination.getCategory().split(",");
                sendMessageConfigQueryWrapper.lambda().and(t -> {
                    for (String s : split) {
                        t.like(SendMessageConfigEntity::getCategory, s).or();
                    }
                });
            } else {
                sendMessageConfigQueryWrapper.lambda()
                        .like(SendMessageConfigEntity::getCategory, sendMessageConfigPagination.getCategory());
            }
        }
        
        //发送方式
        if (ObjectUtil.isNotEmpty(sendMessageConfigPagination.getSendType())) {
            sendMessageConfigQueryWrapper.lambda()
                    .eq(SendMessageConfigEntity::getSendType, sendMessageConfigPagination.getSendType());
        }
        //状态
        if (ObjectUtil.isNotEmpty(sendMessageConfigPagination.getEnabledMark())) {
            int enabledMark = Integer.parseInt(sendMessageConfigPagination.getEnabledMark());
            sendMessageConfigQueryWrapper.lambda().eq(SendMessageConfigEntity::getEnabledMark, enabledMark);
        }
        
        //排序
        if (StringUtil.isEmpty(sendMessageConfigPagination.getSidx())) {
            sendMessageConfigQueryWrapper.lambda()
                    .orderByAsc(SendMessageConfigEntity::getSortCode)
                    .orderByDesc(SendMessageConfigEntity::getCreatorTime)
                    .orderByDesc(SendMessageConfigEntity::getLastModifyTime);
        } else {
            try {
                String sidx = sendMessageConfigPagination.getSidx();
                String sortOrder = sendMessageConfigPagination.getSort().toLowerCase();
                Field declaredField = SendMessageConfigEntity.class.getDeclaredField(sidx);
                TableField tableField = declaredField.getAnnotation(TableField.class);
                if (tableField != null && !tableField.value().isEmpty()) {
                    String columnName = tableField.value();
                    if ("asc".equals(sortOrder)) {
                        sendMessageConfigQueryWrapper.orderByAsc(columnName);
                    } else {
                        sendMessageConfigQueryWrapper.orderByDesc(columnName);
                    }
                }
            } catch (NoSuchFieldException e) {
                LOG.error(e.getMessage(), e);
            }
        }
        if (!"1".equals(dataType)) {
            Page<SendMessageConfigEntity> page = new Page<>(sendMessageConfigPagination.getCurrentPage(),
                    sendMessageConfigPagination.getPageSize());
            IPage<SendMessageConfigEntity> userIPage = this.selectPage(page, sendMessageConfigQueryWrapper);
            return sendMessageConfigPagination.setData(userIPage.getRecords(), userIPage.getTotal());
        } else {
            return this.selectList(sendMessageConfigQueryWrapper);
        }
    }
    
    default List<SendMessageConfigEntity> getList(List<String> idList) {
        QueryWrapper<SendMessageConfigEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().in(SendMessageConfigEntity::getId, idList);
        return this.selectList(queryWrapper);
    }
    
    default List<SendMessageConfigEntity> getSelectorList(SendMessageConfigPagination sendMessageConfigPagination) {
        QueryWrapper<SendMessageConfigEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SendMessageConfigEntity::getEnabledMark, 1);
        queryWrapper.lambda().eq(SendMessageConfigEntity::getTemplateType, 0);
        Page<SendMessageConfigEntity> page = new Page<>(sendMessageConfigPagination.getCurrentPage(),
                sendMessageConfigPagination.getPageSize());
        IPage<SendMessageConfigEntity> userIPage = this.selectPage(page, queryWrapper);
        return sendMessageConfigPagination.setData(userIPage.getRecords(), userIPage.getTotal());
    }
    
    default SendMessageConfigEntity getInfo(String id) {
        QueryWrapper<SendMessageConfigEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SendMessageConfigEntity::getId, id);
        return this.selectOne(queryWrapper);
    }
    
    default SendMessageConfigEntity getInfoByEnCode(String enCode) {
        QueryWrapper<SendMessageConfigEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SendMessageConfigEntity::getEnCode, enCode);
        SendMessageConfigEntity configEntity = this.selectOne(queryWrapper);
        if (configEntity == null) {
            configEntity = this.selectById(enCode);
        }
        return configEntity;
    }
    
    default boolean isExistByFullName(String fullName, String id) {
        QueryWrapper<SendMessageConfigEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SendMessageConfigEntity::getFullName, fullName);
        if (!StringUtil.isEmpty(id)) {
            queryWrapper.lambda().ne(SendMessageConfigEntity::getId, id);
        }
        return this.selectCount(queryWrapper) > 0;
    }
    
    default boolean isExistByEnCode(String enCode, String id) {
        QueryWrapper<SendMessageConfigEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SendMessageConfigEntity::getEnCode, enCode);
        if (!StringUtil.isEmpty(id)) {
            queryWrapper.lambda().ne(SendMessageConfigEntity::getId, id);
        }
        return this.selectCount(queryWrapper) > 0;
    }
    
    default List<String> getIdList(String usedId) {
        List<String> idList = new ArrayList<>();
        QueryWrapper<SendMessageConfigEntity> queryWrapper = new QueryWrapper<>();
        if (this.selectList(queryWrapper) != null && !this.selectList(queryWrapper).isEmpty()) {
            idList = this.selectList(queryWrapper)
                    .stream()
                    .distinct()
                    .map(SuperBaseEntity::getId)
                    .collect(Collectors.toList());
        }
        return idList;
    }
}
