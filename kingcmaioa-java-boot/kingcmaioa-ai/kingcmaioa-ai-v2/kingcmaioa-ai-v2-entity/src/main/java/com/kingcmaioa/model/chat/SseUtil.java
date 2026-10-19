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
package com.kingcmaioa.model.chat;

import cn.hutool.http.HttpRequest;
import cn.hutool.http.Method;
import com.kingcmaioa.config.ConfigValueUtil;
import com.kingcmaioa.model.AiForm;
import com.kingcmaioa.model.AiHisVo;
import com.kingcmaioa.util.Constants;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.context.SpringContext;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import javax.annotation.PreDestroy;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class SseUtil {
    
    private static final Map<String, SseEmitter> EMITTER_MAP = new ConcurrentHashMap<>();
    
    private static final Map<String, SseModel> USER_MESSAGES = new ConcurrentHashMap<>();
    
    private static final Map<String, Integer> USER_COUNT = new ConcurrentHashMap<>();
    
    private static final ConfigValueUtil CONFIG_VALUE_UTIL = SpringContext.getBean(ConfigValueUtil.class);
    
    private static final Map<String, ScheduledFuture<?>> TASK_MAP = new ConcurrentHashMap<>();
    
    private static final ScheduledThreadPoolExecutor POOL_EXECUTOR = new ScheduledThreadPoolExecutor(10);
    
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
     * 获取对象
     */
    public static SseModel getUserMessages(String id) {
        return USER_MESSAGES.get(id);
    }
    
    /**
     * 保存对象
     */
    public static void setUserMessages(String id, SseModel model) {
        USER_MESSAGES.put(id, model);
    }
    
    /**
     * 关闭连接
     *
     */
    public static void closeStream(String id) {
        closeStream(id, false);
    }
    
    /**
     * 关闭连接
     *
     */
    private static void closeStream(String id, boolean isAdd) {
        cleanup(id, isAdd);
        SseEmitter emitter = EMITTER_MAP.remove(id);
        if (emitter != null) {
            emitter.complete();
        }
        cancelTask(id);
    }
    
    /**
     * 取消定时发送任务
     */
    private static void cancelTask(String id) {
        ScheduledFuture<?> task = TASK_MAP.remove(id);
        if (task != null && !task.isDone()) {
            task.cancel(true);
        }
    }
    
    /**
     * 清空
     */
    private static void cleanup(String id, boolean isAdd) {
        SseModel saveModel = USER_MESSAGES.get(id);
        if (isAdd && saveModel != null) {
            SseUtil.asyncSave(saveModel);
        }
        USER_MESSAGES.remove(id);
        USER_COUNT.remove(id);
    }
    
    /**
     * 发送消息
     *
     */
    public static void sendMessage(SseModel model, List<SseModel> messageContent) {
        String id = model.getId();
        String chatId = model.getChatId();
        String token = model.getToken();
        String keyword = model.getKeyword();
        boolean isEnd = model.getIsEnd();
        SseEmitter emitter = EMITTER_MAP.get(id);
        if (emitter == null) {
            return;
        }
        
        if (isEnd) {
            SseModel endModel = new SseModel();
            endModel.setContent("[DONE]");
            endModel.setId(id);
            endModel.setChatId(chatId);
            endModel.setMsgType(MsgEnum.END.getType());
            messageContent.add(endModel);
        }
        
        ScheduledFuture<?> task = POOL_EXECUTOR.scheduleAtFixedRate(() -> {
            // 检查当前emitter是否仍然有效（防止已被清理但任务还在运行）
            if (!EMITTER_MAP.containsKey(id) || EMITTER_MAP.get(id) != emitter) {
                cancelTask(id);
                return;
            }
            
            int count = USER_COUNT.get(id) != null ? USER_COUNT.get(id) : 0;
            if (count > messageContent.size() - 1) {
                if (isEnd) {
                    closeStream(id, true);
                }
                return;
            }
            try {
                SseModel msgModel = messageContent.get(count);
                String type = msgModel.getMsgType();
                String content = msgModel.getContent();
                SseModel sseModel = new SseModel();
                sseModel.setId(id);
                sseModel.setChatId(chatId);
                sseModel.setContent(content);
                sseModel.setMsgType(type);
                
                String message = JsonUtil.getObjectToString(sseModel);
                // 发送数据到客户端（自动格式化为 SSE data: 行）
                emitter.send(SseEmitter.event().data(message));
                
                SseModel saveModel = new SseModel();
                saveModel.setChatId(chatId);
                saveModel.setToken(token);
                saveModel.setKeyword(keyword);
                
                SseModel messageSave = USER_MESSAGES.get(id) != null ? USER_MESSAGES.get(id) : saveModel;
                if (MsgEnum.TEXT.getType().equals(type)) {
                    StringBuilder builder = new StringBuilder();
                    if (StringUtil.isNotEmpty(messageSave.getContent())) {
                        builder.append(messageSave.getContent());
                    }
                    builder.append(content);
                    messageSave.setContent(builder.toString());
                }
                USER_MESSAGES.put(id, messageSave);
                USER_COUNT.put(id, ++count);
            } catch (Exception e) {
                closeStream(id);
            }
        }, 0, 100, TimeUnit.MILLISECONDS);
        
        // 保存定时任务引用，以便后续清理
        TASK_MAP.put(id, task);
    }
    
    private static void asyncSave(SseModel saveModel) {
        try {
            AiHisVo hisVo = new AiHisVo();
            hisVo.setQuestionText(saveModel.getKeyword());
            hisVo.setType(0);
            hisVo.setContent(saveModel.getContent());
            List<AiHisVo> list = new ArrayList<>();
            list.add(hisVo);
            AiForm form = new AiForm();
            form.setId(saveModel.getChatId());
            form.setData(list);
            String token = saveModel.getToken();
            String url = CONFIG_VALUE_UTIL.getApiDomain() + "/api/ai/Chat/history/save";
            HttpRequest request = HttpRequest.of(url).method(Method.POST).body(JsonUtil.getObjectToString(form));
            request.header(Constants.AUTHORIZATION, token);
            request.execute().body();
        } catch (Exception e) {
            e.getStackTrace();
        }
    }
    
    /**
     * 应用关闭时，清理所有资源和线程池
     */
    @PreDestroy
    public void destroy() {
        for (String id : EMITTER_MAP.keySet()) {
            closeStream(id);
        }
        POOL_EXECUTOR.shutdown();
        try {
            if (!POOL_EXECUTOR.awaitTermination(5, TimeUnit.SECONDS)) {
                POOL_EXECUTOR.shutdownNow();
            }
        } catch (InterruptedException e) {
            POOL_EXECUTOR.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }
}
