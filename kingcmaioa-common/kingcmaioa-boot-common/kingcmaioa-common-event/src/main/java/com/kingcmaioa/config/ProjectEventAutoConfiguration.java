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
package com.kingcmaioa.config;

import com.baomidou.lock.LockTemplate;
import com.kingcmaioa.consts.ProjectEventConst;
import com.kingcmaioa.event.ProjectEventListenerAnnotationBeanPostProcessor;
import com.kingcmaioa.event.ProjectEventProccess;
import com.kingcmaioa.event.ProjectEventSender;
import com.kingcmaioa.handler.ProjectEventRedisMessageHandler;
import com.kingcmaioa.handler.ProjectEventRedisSender;
import com.kingcmaioa.properties.EventProperty;
import com.kingcmaioa.util.PublishEventUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.listener.RedisMessageListenerContainer;

@Configuration(proxyBeanMethods = false)
public class ProjectEventAutoConfiguration {
    
    @Bean
    @ConfigurationProperties(prefix = EventProperty.PREFIX)
    public EventProperty getEventProperties() {
        return new EventProperty();
    }
    
    @Bean
    public ProjectEventListenerAnnotationBeanPostProcessor getProjectEventListenerAnnotationBeanPostProcessor() {
        return new ProjectEventListenerAnnotationBeanPostProcessor();
    }
    
    @Bean
    public ProjectEventProccess getProjectEventProccess(LockTemplate lockTemplate, ConfigValueUtil configValueUtil) {
        return new ProjectEventProccess(lockTemplate, configValueUtil);
    }
    
    @Bean
    @ConditionalOnProperty(prefix = "event", name = "event-publish-type", havingValue =
            ProjectEventConst.EVENT_PUBLISH_TYPE_REDIS)
    public ProjectEventRedisMessageHandler getProjectEventRedisMessageHandler(RedisMessageListenerContainer container,
            EventProperty eventProperty) {
        return new ProjectEventRedisMessageHandler(container, eventProperty);
    }
    
    /**
     * 自定义事件发布渠道为QUEUE
     */
    @Bean
    @ConditionalOnProperty(prefix = "event", name = "event-publish-type", havingValue =
            ProjectEventConst.EVENT_PUBLISH_TYPE_REDIS)
    public <K, V> ProjectEventRedisSender<K, V> getProjectEventRedisSender(RedisTemplate<K, V> redisTemplate,
            EventProperty eventProperty) {
        return new ProjectEventRedisSender<>(redisTemplate, eventProperty);
    }
    
    @Bean
    public PublishEventUtil getPublishEventUtil(@Autowired(required = false) ProjectEventSender eventSender) {
        PublishEventUtil publishEventUtil = new PublishEventUtil();
        PublishEventUtil.setEventSender(eventSender);
        return publishEventUtil;
    }
    
}
