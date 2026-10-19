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
package com.kingcmaioa.event;

import com.kingcmaioa.consts.ProjectEventConst;
import com.kingcmaioa.module.ProjectEvent;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

/**
 * 自定义事件注册
 */
public class ProjectEventHolder {
    
    /**
     * {topic:{keymatcher:consumer}}
     */
    private static final Map<String, Map<ProjectEventKeyMatcher, Consumer<ProjectEvent>>> EVENTS_CACHE =
            new HashMap<>();
    
    private ProjectEventHolder() {
    }
    
    /**
     * 添加事件处理器, 默认主题
     */
    public static void addEventListener(ProjectEventKeyMatcher keyMatcher, Consumer<ProjectEvent> consumer) {
        addEventListener(ProjectEventConst.DEFAULT_TOPIC_NAME, keyMatcher, consumer);
    }
    
    /**
     * 添加事件处理器
     */
    public static void addEventListener(String topic, ProjectEventKeyMatcher keyMatcher,
            Consumer<ProjectEvent> consumer) {
        Map<ProjectEventKeyMatcher, Consumer<ProjectEvent>> topicEvents = EVENTS_CACHE.computeIfAbsent(topic,
                k -> new HashMap<>());
        topicEvents.put(keyMatcher, consumer);
    }
    
    /**
     * 获取事件匹配的处理器, 默认主题
     */
    public static List<Consumer<ProjectEvent>> getEventListener(ProjectEvent event) {
        return getEventListener(ProjectEventConst.DEFAULT_TOPIC_NAME, event);
    }
    
    /**
     * 获取事件匹配的处理器
     */
    public static List<Consumer<ProjectEvent>> getEventListener(String topic, ProjectEvent event) {
        Map<ProjectEventKeyMatcher, Consumer<ProjectEvent>> topicEvents = EVENTS_CACHE.getOrDefault(topic,
                Collections.emptyMap());
        List<Consumer<ProjectEvent>> consumers = new ArrayList<>();
        for (Map.Entry<ProjectEventKeyMatcher, Consumer<ProjectEvent>> entry : topicEvents.entrySet()) {
            if (entry.getKey().isMatch(event)) {
                consumers.add(entry.getValue());
            }
        }
        return consumers;
    }
}
