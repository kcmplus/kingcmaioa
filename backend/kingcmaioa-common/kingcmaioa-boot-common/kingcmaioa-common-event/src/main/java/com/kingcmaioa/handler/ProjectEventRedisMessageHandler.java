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
import jakarta.validation.constraints.NotNull;
import com.kingcmaioa.constant.GlobalConst;
import com.kingcmaioa.consts.ProjectEventConst;
import com.kingcmaioa.consts.RedisConst;
import com.kingcmaioa.module.ProjectEvent;
import com.kingcmaioa.module.ProjectEventInstance;
import com.kingcmaioa.properties.EventProperty;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.ApplicationEventPublisherAware;
import org.springframework.data.redis.connection.Message;
import org.springframework.data.redis.listener.KeyspaceEventMessageListener;
import org.springframework.data.redis.listener.PatternTopic;
import org.springframework.data.redis.listener.RedisMessageListenerContainer;
import org.springframework.data.redis.listener.Topic;
import org.springframework.lang.Nullable;

import java.util.Objects;

/**
 * 自定义事件监听, Redis渠道, 收到通知后发送Spring事件(RedisEventInstance)
 */
@Slf4j
public class ProjectEventRedisMessageHandler extends KeyspaceEventMessageListener
        implements ApplicationEventPublisherAware {
    
    private static Topic topicAllKeyevents;
    
    private @Nullable ApplicationEventPublisher publisher;
    
    /**
     * Creates new {@link KeyspaceEventMessageListener}.
     *
     * @param listenerContainer must not be {@literal null}.
     */
    public ProjectEventRedisMessageHandler(RedisMessageListenerContainer listenerContainer,
            EventProperty eventProperties) {
        super(listenerContainer);
        final String keyprefix;
        if (Objects.equals(eventProperties.getRedisPublishType(), ProjectEventConst.REDIS_PUBLISH_TYPE_ALL)) {
            // 只订阅当前配置的库索引
            keyprefix = ProjectEventConst.DEFAULT_CHANNEL_PREFIX;
        } else {
            // 订阅同一个Redis里的所有消息
            keyprefix = RedisConst.getRedisLock4JPrefix() + ProjectEventConst.DEFAULT_CHANNEL_PREFIX;
        }
        ProjectEventRedisMessageHandler.setTopicAllKeyevents(new PatternTopic(keyprefix + "*"));
        log.info("初始化自定义事件Redis监听器");
    }
    
    public static Topic getTopicAllKeyevents() {
        return topicAllKeyevents;
    }
    
    public static void setTopicAllKeyevents(Topic topicAllKeyevents) {
        ProjectEventRedisMessageHandler.topicAllKeyevents = topicAllKeyevents;
    }
    
    @Override
    protected void doRegister(RedisMessageListenerContainer container) {
        container.addMessageListener(this, topicAllKeyevents);
    }
    
    @Override
    protected void doHandleMessage(@NotNull Message message) {
        String channel = new String(message.getChannel(), GlobalConst.DEFAULT_CHARSET);
        if (log.isDebugEnabled()) {
            log.debug("事件监听收到Redis消息, channel: {}, body: {}", channel,
                    new String(message.getBody(), GlobalConst.DEFAULT_CHARSET));
        }
        publishEvent(JSON.parseObject(message.getBody(), ProjectEventInstance.class));
    }
    
    /**
     * Publish the event in case an {@link ApplicationEventPublisher} is set.
     *
     * @param event can be {@literal null}.
     */
    protected void publishEvent(ProjectEvent event) {
        if (publisher != null) {
            event.setAsync(true);
            this.publisher.publishEvent(event);
        }
    }
    
    @Override
    public void setApplicationEventPublisher(ApplicationEventPublisher applicationEventPublisher) {
        publisher = applicationEventPublisher;
    }
}
