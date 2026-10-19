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
package com.kingcmaioa.module;

import com.github.yitter.idgen.YitIdHelper;
import com.kingcmaioa.consts.ProjectEventConst;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.Optional;

/**
 * 项目事件基础类
 */
@Data
@Accessors(chain = true)
public class ProjectEvent {
    
    /**
     * 数据
     */
    private Object source;
    
    /**
     * 消息ID
     */
    private Long eventId;
    
    /**
     * 主题
     */
    private String toptic;
    
    /**
     * 频道
     */
    private String channel;
    
    /**
     * 是否异步
     */
    private boolean async;
    
    /**
     * 1:集群, 2:广播, 3:本地
     *
     * @see com.kingcmaioa.consts.ProjectEventConst#EVENT_PUBLISH_MODEL_CLUSTERING
     * @see com.kingcmaioa.consts.ProjectEventConst#EVENT_PUBLISH_MODEL_BROADCASTING
     * @see com.kingcmaioa.consts.ProjectEventConst#EVENT_PUBLISH_MODEL_LOCAL
     */
    private int messageModel;
    
    /**
     * 是否事务提交后才发送
     */
    private boolean afterCommitTransaction;
    
    /**
     * 用户TOKEN
     */
    private String token;
    
    /**
     * 租户编码
     */
    private String tenantId;
    
    public ProjectEvent() {
    }
    
    public ProjectEvent(String topic, String channel, Object source) {
        this(null, topic, channel, source, null, true, false, null, null);
    }
    
    public ProjectEvent(Long eventId, String topic, String channel, Object source, Integer messageModel, boolean async,
            boolean afterCommitTransaction, String token, String tenantId) {
        this.source = source;
        this.eventId = Optional.ofNullable(eventId).orElseGet(YitIdHelper::nextId);
        this.toptic = Optional.ofNullable(topic).orElse(ProjectEventConst.DEFAULT_TOPIC_NAME);
        this.messageModel = Optional.ofNullable(messageModel).orElse(ProjectEventConst.EVENT_PUBLISH_MODEL_CLUSTERING);
        this.channel = channel;
        this.async = async;
        this.afterCommitTransaction = afterCommitTransaction;
        this.token = token;
        this.tenantId = tenantId;
    }
    
}
