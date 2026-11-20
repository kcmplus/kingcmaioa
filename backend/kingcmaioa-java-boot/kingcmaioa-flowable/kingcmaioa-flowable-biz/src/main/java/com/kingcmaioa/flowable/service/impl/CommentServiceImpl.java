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
package com.kingcmaioa.flowable.service.impl;

import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.exception.WorkFlowException;
import com.kingcmaioa.flowable.entity.CommentEntity;
import com.kingcmaioa.flowable.mapper.CommentMapper;
import com.kingcmaioa.flowable.model.comment.CommentPagination;
import com.kingcmaioa.flowable.model.message.FlowMsgModel;
import com.kingcmaioa.flowable.service.CommentService;
import com.kingcmaioa.flowable.util.FlowUtil;
import com.kingcmaioa.flowable.util.MsgUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 流程评论
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 */
@Service
@RequiredArgsConstructor
public class CommentServiceImpl extends SuperServiceImpl<CommentMapper, CommentEntity> implements CommentService {
    
    private final MsgUtil msgUtil;
    
    private final FlowUtil flowUtil;
    
    @Override
    public List<CommentEntity> getlist(CommentPagination pagination) {
        return this.baseMapper.getlist(pagination);
    }
    
    @Override
    public List<CommentEntity> getlist() {
        return this.baseMapper.getlist();
    }
    
    @Override
    public List<CommentEntity> getlist(List<String> idList) {
        return this.baseMapper.getlist(idList);
    }
    
    @Override
    public CommentEntity getInfo(String id) {
        return this.baseMapper.getInfo(id);
    }
    
    @Override
    public void create(CommentEntity entity) throws WorkFlowException {
        this.baseMapper.create(entity);
        FlowMsgModel msgModel = flowUtil.sendMsg(entity);
        msgUtil.message(msgModel);
    }
    
    @Override
    public void update(String id, CommentEntity entity) {
        this.baseMapper.update(id, entity);
    }
    
    @Override
    public void delete(CommentEntity entity, boolean delComment) {
        this.baseMapper.delete(entity, delComment);
    }
}
