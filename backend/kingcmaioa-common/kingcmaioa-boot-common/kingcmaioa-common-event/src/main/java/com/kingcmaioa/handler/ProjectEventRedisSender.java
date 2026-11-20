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
import com.kingcmaioa.consts.RedisConst;
import com.kingcmaioa.event.ProjectEventSender;
import com.kingcmaioa.module.ProjectEvent;
import com.kingcmaioa.properties.EventProperty;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;

import java.util.Objects;

/**
 * 自定义事件发布 Redis渠道
 */
@Slf4j
public class ProjectEventRedisSender<K, V> implements ProjectEventSender {
    
    private final RedisTemplate<K, V> redisTemplate;
    
    private final EventProperty eventProperties;
    
    public ProjectEventRedisSender(RedisTemplate<K, V> redisTemplate, EventProperty eventProperties) {
        this.redisTemplate = redisTemplate;
        this.eventProperties = eventProperties;
    }
    
    @Override
    public void send(ProjectEvent event) {
        String channel = event.getChannel();
        // channel 加上指定前缀
        if (Objects.equals(eventProperties.getRedisPublishType(), ProjectEventConst.REDIS_PUBLISH_TYPE_ALL)) {
            // 订阅同一个Redis里的所有消息
            channel = ProjectEventConst.DEFAULT_CHANNEL_PREFIX + channel;
        } else {
            // 只订阅当前配置的库索引
            channel = RedisConst.getRedisLock4JPrefix() + ProjectEventConst.DEFAULT_CHANNEL_PREFIX + channel;
        }
        redisTemplate.convertAndSend(channel, event);
        if (log.isDebugEnabled()) {
            log.debug("发送Redis自定义事件: {}", JSON.toJSONString(event));
        }
    }
}
