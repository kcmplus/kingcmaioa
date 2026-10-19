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
package com.kingcmaioa.util;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Slf4j
public class SseUtil {
    
    private static final Map<String, SseEmitter> EMITTER_MAP = new ConcurrentHashMap<>();
    
    /**
     * 创建 SSE 连接，并立即返回 SseEmitter。 不会自动发送任何消息，后续通过 sendEvent 方法动态发送。
     *
     * @param id 连接的唯一标识
     * @return SseEmitter 实例
     */
    public static SseEmitter start(String id) {
        // 关闭并清理已存在的连接（避免重复创建）
        closeStream(id);
        
        // 创建新的 SseEmitter
        SseEmitter emitter = new SseEmitter(0L);
        emitter.onCompletion(() -> closeStream(id));
        emitter.onTimeout(() -> closeStream(id));
        emitter.onError(throwable -> closeStream(id));
        
        EMITTER_MAP.put(id, emitter);
        return emitter;
    }
    
    /**
     * 创建 SSE 连接，并立即返回 SseEmitter。 不会自动发送任何消息，后续通过 sendEvent 方法动态发送。
     *
     * @param id 连接的唯一标识
     * @return SseEmitter 实例
     */
    public static SseEmitter getSseEmitter(String id) {
        return EMITTER_MAP.get(id);
    }
    
    /**
     * 关闭连接
     *
     */
    public static void closeStream(String id) {
        SseEmitter emitter = EMITTER_MAP.remove(id);
        if (emitter != null) {
            emitter.complete();
        }
    }
    
    /**
     * 发送消息
     *
     */
    public static void sendMsg(String id, Object msg) {
        SseEmitter emitter = getSseEmitter(id);
        if (emitter != null) {
            try {
                emitter.send(SseEmitter.event().data(msg));
            } catch (Exception e) {
                log.error("SSE消息发送失败：{}", e.getMessage());
            }
        }
    }
    
}
