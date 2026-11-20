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
 * 最终事件触发模型
 */
public class ProjectEventInstance extends ProjectEvent {
    
    public ProjectEventInstance() {
    }
    
    public ProjectEventInstance(String topic, String channel, Object source) {
        super(topic, channel, source);
    }
    
    public ProjectEventInstance(Long eventId, String topic, String channel, Object source, Integer messageModel,
            boolean async, boolean afterCommitTransaction, String token, String tenantId) {
        super(eventId, topic, channel, source, messageModel, async, afterCommitTransaction, token, tenantId);
    }
    
    public static ProjectEventInstance parseEvent(ProjectEvent event) {
        return new ProjectEventInstance(event.getEventId(), event.getToptic(), event.getChannel(), event.getSource(),
                event.getMessageModel(), event.isAsync(), event.isAfterCommitTransaction(), event.getToken(),
                event.getTenantId());
    }
    
}
