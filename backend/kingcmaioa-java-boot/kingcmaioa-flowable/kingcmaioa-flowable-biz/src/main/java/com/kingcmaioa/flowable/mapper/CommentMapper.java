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
package com.kingcmaioa.flowable.mapper;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.base.mapper.SuperMapper;
import com.kingcmaioa.exception.WorkFlowException;
import com.kingcmaioa.flowable.entity.CommentEntity;
import com.kingcmaioa.flowable.model.comment.CommentPagination;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.UserProvider;
import org.apache.ibatis.annotations.Mapper;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * 流程评论
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 */
@Mapper
public interface CommentMapper extends SuperMapper<CommentEntity> {
    
    default List<CommentEntity> getlist(CommentPagination pagination) {
        QueryWrapper<CommentEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(CommentEntity::getTaskId, pagination.getTaskId());
        queryWrapper.lambda().isNull(CommentEntity::getDeleteMark);
        queryWrapper.lambda().orderByDesc(CommentEntity::getCreatorTime);
        Page<CommentEntity> page = new Page<>(pagination.getCurrentPage(), pagination.getPageSize());
        IPage<CommentEntity> userIPage = this.selectPage(page, queryWrapper);
        return pagination.setData(userIPage.getRecords(), page.getTotal());
    }
    
    default List<CommentEntity> getlist() {
        QueryWrapper<CommentEntity> queryWrapper = new QueryWrapper<>();
        return this.selectList(queryWrapper);
    }
    
    default List<CommentEntity> getlist(List<String> idList) {
        List<CommentEntity> list = new ArrayList<>();
        if (!idList.isEmpty()) {
            QueryWrapper<CommentEntity> queryWrapper = new QueryWrapper<>();
            queryWrapper.lambda().in(CommentEntity::getId, idList);
            list.addAll(this.selectList(queryWrapper));
        }
        return list;
    }
    
    default CommentEntity getInfo(String id) {
        QueryWrapper<CommentEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(CommentEntity::getId, id);
        return this.selectOne(queryWrapper);
    }
    
    default void create(CommentEntity entity) throws WorkFlowException {
        entity.setCreatorTime(new Date());
        entity.setCreatorUserId(UserProvider.getUser().getUserId());
        entity.setId(RandomUtil.uuId());
        this.insert(entity);
    }
    
    default void update(String id, CommentEntity entity) {
        entity.setId(id);
        this.updateById(entity);
    }
    
    default void delete(CommentEntity entity, boolean delComment) {
        if (entity != null) {
            UserInfo userInfo = UserProvider.getUser();
            if (delComment) {
                entity.setDeleteShow(1);
            } else {
                entity.setDeleteMark(1);
            }
            entity.setDeleteTime(new Date());
            entity.setDeleteUserId(userInfo.getUserId());
            this.updateById(entity);
        }
    }
}
