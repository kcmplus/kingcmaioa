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
package com.kingcmaioa.handler;

import com.alibaba.fastjson2.JSON;
import com.kingcmaioa.consts.ProjectEventConst;
import com.kingcmaioa.module.ProjectEventInstance;
import com.kingcmaioa.util.JsonUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.ApplicationEventPublisherAware;
import org.springframework.messaging.Message;

import java.util.function.Consumer;

/**
 * 自定义事件监听, MQ渠道, 收到通知后发送Spring事件(RedisEventInstance)
 */
@Slf4j
public class ProjectEventMQMessageHandler implements Consumer<Message<?>>, ApplicationEventPublisherAware {
    
    private ApplicationEventPublisher applicationEventPublisher;
    
    @Override
    public void accept(Message<?> o) {
        if (log.isDebugEnabled()) {
            log.debug("事件监听收到MQ消息:{}", JSON.toJSONString(o));
        }
        // 是否存在自定义事件的标识
        if (o.getHeaders().get(ProjectEventConst.DEFAULT_CHANNEL_PREFIX) == null) {
            if (log.isDebugEnabled()) {
                log.debug("事件监听忽略MQ消息:{}", JSON.toJSONString(o));
            }
            return;
        }
        Object payload = o.getPayload();
        ProjectEventInstance instance;
        if (payload instanceof byte[]) {
            instance = JSON.parseObject((byte[]) payload, ProjectEventInstance.class);
        } else if (payload instanceof String) {
            instance = JSON.parseObject((String) payload, ProjectEventInstance.class);
        } else {
            instance = JsonUtil.getJsonToBean(payload, ProjectEventInstance.class);
        }
        applicationEventPublisher.publishEvent(instance);
    }
    
    @Override
    public void setApplicationEventPublisher(ApplicationEventPublisher applicationEventPublisher) {
        this.applicationEventPublisher = applicationEventPublisher;
    }
}
