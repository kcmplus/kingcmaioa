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

import com.kingcmaioa.consts.ProjectEventConst;
import com.kingcmaioa.handler.ProjectEventMQMessageHandler;
import com.kingcmaioa.handler.ProjectEventMQSender;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.Message;

import java.util.function.Consumer;

@Slf4j
@Configuration(proxyBeanMethods = false)
public class MqAutoConfiguration {
    
    @Bean
    @ConditionalOnMissingClass("org.springframework.cloud.stream.function.StreamBridge")
    public Object mqNotExistsBean() {
        log.error("请添加spring-cloud-stream 对应的消息队列依赖");
        return new Object();
    }
    
    @Configuration(proxyBeanMethods = false)
    @ConditionalOnClass(name = "org.springframework.cloud.stream.function.StreamBridge")
    public static class MqExistsdConfiguration {
        
        @Bean(ProjectEventConst.DEFAULT_TOPIC_NAME)
        @ConditionalOnProperty(prefix = "event", name = "event-publish-type", havingValue =
                ProjectEventConst.EVENT_PUBLISH_TYPE_QUEUE)
        public ProjectEventMQMessageHandler getDefaultMqConsumer() {
            return new ProjectEventMQMessageHandler();
        }
        
        /**
         * 自定义事件发布渠道为QUEUE
         */
        @Bean
        @ConditionalOnProperty(prefix = "event", name = "event-publish-type", havingValue =
                ProjectEventConst.EVENT_PUBLISH_TYPE_QUEUE)
        public ProjectEventMQSender getProjectEventMQSender(StreamBridge streamBridge) {
            return new ProjectEventMQSender(streamBridge);
        }
        
        /**
         * 单点用户同步默认空处理器
         */
        @Bean("ssoEventReceiver")
        @ConditionalOnMissingBean(name = "ssoEventReceiver")
        public <T> Consumer<Message<T>> getDefaultSsoConsumer() {
            return message -> {
            };
        }
    }
    
}
