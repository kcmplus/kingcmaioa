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
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.toolkit.SqlHelper;
import com.kingcmaioa.base.mapper.SuperMapper;
import com.kingcmaioa.message.entity.NoticeEntity;
import com.kingcmaioa.message.model.NoticePagination;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.UserProvider;
import com.kingcmaioa.util.XSSEscape;
import org.apache.commons.lang3.StringUtils;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;

/**
 * 消息实例
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2023/09/27
 */
@Mapper
public interface NoticeMapper extends SuperMapper<NoticeEntity> {
    
    int getUnreadCount(@Param("userId") String userId, @Param("type") Integer type);
    
    default List<NoticeEntity> getNoticeList(NoticePagination pagination) {
        // 定义变量判断是否需要使用修改时间倒序
        QueryWrapper<NoticeEntity> queryWrapper = new QueryWrapper<>();
        //关键词（消息标题）
        if (!StringUtils.isEmpty(pagination.getKeyword())) {
            queryWrapper.lambda().like(NoticeEntity::getTitle, pagination.getKeyword());
        }
        // 类型
        if (CollUtil.isNotEmpty(pagination.getType())) {
            queryWrapper.lambda().in(NoticeEntity::getCategory, pagination.getType());
        }
        // 状态
        if (CollUtil.isNotEmpty(pagination.getEnabledMark())) {
            queryWrapper.lambda().in(NoticeEntity::getEnabledMark, pagination.getEnabledMark());
        } else {
            queryWrapper.lambda()
                    .and(t -> t.ne(NoticeEntity::getEnabledMark, -1).or().isNull(NoticeEntity::getEnabledMark));
        }
        // 发布人
        if (CollUtil.isNotEmpty(pagination.getReleaseUser())) {
            queryWrapper.lambda().in(NoticeEntity::getLastModifyUserId, pagination.getReleaseUser());
        }
        // 发布时间
        if (CollUtil.isNotEmpty(pagination.getReleaseTime())) {
            queryWrapper.lambda()
                    .between(NoticeEntity::getLastModifyTime, new Date(pagination.getReleaseTime().get(0)),
                            new Date(pagination.getReleaseTime().get(1)));
        }
        // 失效时间
        if (CollUtil.isNotEmpty(pagination.getExpirationTime())) {
            queryWrapper.lambda()
                    .between(NoticeEntity::getExpirationTime, new Date(pagination.getExpirationTime().get(0)),
                            new Date(pagination.getExpirationTime().get(1)));
        }
        // 创建人
        if (CollUtil.isNotEmpty(pagination.getCreatorUser())) {
            queryWrapper.lambda().in(NoticeEntity::getCreatorUserId, pagination.getCreatorUser());
        }
        // 创建时间
        if (CollUtil.isNotEmpty(pagination.getCreatorTime())) {
            queryWrapper.lambda()
                    .between(NoticeEntity::getCreatorTime, new Date(pagination.getCreatorTime().get(0)),
                            new Date(pagination.getCreatorTime().get(1)));
        }
        //默认排序
        queryWrapper.lambda()
                .orderByAsc(NoticeEntity::getEnabledMark)
                .orderByDesc(NoticeEntity::getLastModifyTime)
                .orderByDesc(NoticeEntity::getCreatorTime);
        queryWrapper.lambda()
                .select(NoticeEntity::getId, NoticeEntity::getCreatorUserId, NoticeEntity::getEnabledMark,
                        NoticeEntity::getLastModifyTime, NoticeEntity::getTitle, NoticeEntity::getCreatorTime,
                        NoticeEntity::getLastModifyUserId, NoticeEntity::getExpirationTime, NoticeEntity::getCategory);
        Page<NoticeEntity> page = new Page<>(pagination.getCurrentPage(), pagination.getPageSize());
        IPage<NoticeEntity> userIPage = this.selectPage(page, queryWrapper);
        return pagination.setData(userIPage.getRecords(), page.getTotal());
    }
    
    default List<NoticeEntity> getNoticeList() {
        QueryWrapper<NoticeEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(NoticeEntity::getEnabledMark, 1);
        queryWrapper.lambda().orderByAsc(NoticeEntity::getSortCode);
        return this.selectList(queryWrapper);
    }
    
    default NoticeEntity getInfo(String id) {
        QueryWrapper<NoticeEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(NoticeEntity::getId, id);
        return this.selectOne(queryWrapper);
    }
    
    default NoticeEntity getInfoDefault(int type) {
        QueryWrapper<NoticeEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(NoticeEntity::getEnabledMark, 1);
        if (type == 1) {
            queryWrapper.lambda().orderByDesc(NoticeEntity::getCreatorTime);
        } else {
            queryWrapper.lambda().orderByDesc(NoticeEntity::getLastModifyTime);
        }
        // 只查询id
        queryWrapper.lambda().select(NoticeEntity::getId, NoticeEntity::getTitle, NoticeEntity::getCreatorTime);
        List<NoticeEntity> list = this.selectPage(new Page<>(1, 1, false), queryWrapper).getRecords();
        NoticeEntity entity = new NoticeEntity();
        if (!list.isEmpty()) {
            entity = list.get(0);
        }
        return entity;
    }
    
    default void create(NoticeEntity entity) {
        entity.setId(RandomUtil.uuId());
        entity.setBodyText(XSSEscape.escapeImgOnlyBase64(entity.getBodyText()));
        entity.setEnabledMark(0);
        entity.setCreatorUserId(UserProvider.getUser().getUserId());
        this.insert(entity);
    }
    
    default boolean update(String id, NoticeEntity entity) {
        entity.setId(id);
        entity.setBodyText(XSSEscape.escapeImgOnlyBase64(entity.getBodyText()));
        entity.setCreatorUserId(UserProvider.getUser().getUserId());
        entity.setLastModifyUserId(null);
        entity.setLastModifyTime(null);
        return SqlHelper.retBool(this.updateById(entity));
    }
    
    default Boolean updateEnabledMark() {
        QueryWrapper<NoticeEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda()
                .and(t -> t.eq(NoticeEntity::getEnabledMark, 1).lt(NoticeEntity::getExpirationTime, new Date()));
        List<NoticeEntity> list = this.selectList(queryWrapper);
        list.forEach(t -> {
            t.setEnabledMark(2);
            this.updateById(t);
        });
        return true;
    }
    
    default List<NoticeEntity> getBySendId(String sendId) {
        QueryWrapper<NoticeEntity> wrapper = new QueryWrapper<>();
        wrapper.lambda().eq(NoticeEntity::getSendConfigId, sendId);
        return selectList(wrapper);
    }
}
