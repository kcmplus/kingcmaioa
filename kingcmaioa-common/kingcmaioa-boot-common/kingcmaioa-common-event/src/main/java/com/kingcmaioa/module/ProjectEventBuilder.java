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

/**
 * 发送自定义事件模型
 */
public class ProjectEventBuilder extends ProjectEvent {
    
    public ProjectEventBuilder(String channel, Object source) {
        super(null, channel, source);
    }
    
    public ProjectEventBuilder(String topic, String channel, Object source) {
        super(topic, channel, source);
    }
    
    public ProjectEventBuilder(Long eventId, String topic, String channel, Object source, Integer messageModel,
            boolean async, boolean afterCommitTransaction, String token, String tenantId) {
        super(eventId, topic, channel, source, messageModel, async, afterCommitTransaction, token, tenantId);
    }
    
    @Override
    public ProjectEventBuilder setSource(Object source) {
        return (ProjectEventBuilder) super.setSource(source);
    }
    
    @Override
    public ProjectEventBuilder setEventId(Long eventId) {
        return (ProjectEventBuilder) super.setEventId(eventId);
    }
    
    @Override
    public ProjectEventBuilder setAsync(boolean async) {
        return (ProjectEventBuilder) super.setAsync(async);
    }
    
    @Override
    public ProjectEventBuilder setMessageModel(int messageModel) {
        return (ProjectEventBuilder) super.setMessageModel(messageModel);
    }
    
    @Override
    public ProjectEventBuilder setAfterCommitTransaction(boolean afterCommitTransaction) {
        return (ProjectEventBuilder) super.setAfterCommitTransaction(afterCommitTransaction);
    }
}
