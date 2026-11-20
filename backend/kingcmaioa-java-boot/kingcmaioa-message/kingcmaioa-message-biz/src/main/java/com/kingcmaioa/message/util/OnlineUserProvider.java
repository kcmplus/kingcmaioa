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
package com.kingcmaioa.message.util;

import cn.dev33.satoken.stp.StpUtil;
import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONObject;
import com.google.common.util.concurrent.Striped;
import jakarta.websocket.Session;
import com.kingcmaioa.consts.AuthConsts;
import com.kingcmaioa.util.TenantHolder;
import com.kingcmaioa.util.UserProvider;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.ObjectUtils;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.locks.Lock;
import java.util.stream.Collectors;

import static com.kingcmaioa.consts.AuthConsts.TOKEN_PREFIX;

/**
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/3/16 10:51
 */
@Slf4j
public class OnlineUserProvider {
    
    private static final Striped<Lock> LOCK_STRIPED = Striped.lock(64);
    
    /**
     * 在线用户
     */
    private static final List<OnlineUserModel> USER_MODEL_ARRAY_LIST = new CopyOnWriteArrayList<>();
    
    OnlineUserProvider() {
    }
    
    public static List<OnlineUserModel> getUserModelArrayList() {
        String tenantId = Optional.ofNullable(TenantHolder.getDatasourceId()).orElse("");
        return OnlineUserProvider.USER_MODEL_ARRAY_LIST.stream()
                .filter(t -> Objects.equals(t.getTenantId(), tenantId))
                .collect(Collectors.toList());
    }
    
    public static void addModel(OnlineUserModel model) {
        OnlineUserProvider.USER_MODEL_ARRAY_LIST.add(model);
    }
    
    public static void removeModel(OnlineUserModel onlineUserModel) {
        USER_MODEL_ARRAY_LIST.remove(onlineUserModel);
    }
    
    // =================== Websocket相关操作 ===================
    
    /**
     * 根据Token精准推送Websocket 登出消息
     *
     */
    public static void removeWebSocketByToken(String... token) {
        List<String> tokens = Arrays.stream(token)
                .map(t -> t.contains(AuthConsts.TOKEN_PREFIX) ? t : TOKEN_PREFIX + " " + t)
                .collect(Collectors.toList());
        //清除websocket登录状态
        List<OnlineUserModel> users = OnlineUserProvider.getUserModelArrayList()
                .stream()
                .filter(t -> tokens.contains(t.getToken()))
                .collect(Collectors.toList());
        if (!ObjectUtils.isEmpty(users)) {
            for (OnlineUserModel user : users) {
                OnlineUserProvider.logoutWS(user, null);
                //先移除对象， 并推送下线信息， 避免网络原因导致就用户未断开 新用户连不上WebSocket
                OnlineUserProvider.removeModel(user);
                //通知所有在线，有用户离线
            }
        }
    }
    
    /**
     * 根据用户ID 推送全部Websocket 登出消息
     *
     */
    public static void removeWebSocketByUser(String userId) {
        List<String> tokens = StpUtil.getTokenValueListByLoginId(UserProvider.splicingLoginId(userId));
        removeWebSocketByToken(tokens.toArray(new String[0]));
    }
    
    /**
     * 发送用户退出消息
     *
     */
    public static void logoutWS(OnlineUserModel onlineUserModel, Session session) {
        JSONObject obj = new JSONObject();
        obj.put("method", "logout");
        obj.put("token", onlineUserModel.getToken());
        sendMessage(onlineUserModel, obj);
    }
    
    /**
     * 发送关闭WebSocket消息, 前端不在重连
     *
     */
    public static void closeFrontWs(OnlineUserModel onlineUserModel, Session session) {
        JSONObject obj = new JSONObject();
        obj.put("method", "closeSocket");
        if (onlineUserModel != null) {
            sendMessage(onlineUserModel, obj);
        } else {
            sendMessage(session, obj);
        }
    }
    
    public static void sendMessage(OnlineUserModel onlineUserModel, Object message) {
        if (onlineUserModel == null || onlineUserModel.getWebSocket() == null) {
            return;
        }
        Session session = onlineUserModel.getWebSocket();
        Lock lock = LOCK_STRIPED.get(session.getId());
        lock.lock();
        try {
            if (session.isOpen()) {
                session.getAsyncRemote().sendText(JSON.toJSONString(message));
            } else {
                handleClosedSession(onlineUserModel, session);
            }
        } catch (Exception e) {
            log.debug("WS消息发送失败: tenantId={}, sessionId={}, userId={}, token={}, message={}",
                    onlineUserModel.getTenantId(), session.getId(), onlineUserModel.getUserId(),
                    onlineUserModel.getToken(), message, e);
        } finally {
            lock.unlock();
        }
    }
    
    public static void sendMessage(Session session, Object message) {
        OnlineUserModel onlineUserModel = OnlineUserProvider.getUserModelArrayList()
                .stream()
                .filter(t -> t.getConnectionId().equals(session.getId()))
                .findFirst()
                .orElse(null);
        
        if (onlineUserModel == null) {
            onlineUserModel = new OnlineUserModel();
            onlineUserModel.setWebSocket(session);
        }
        
        sendMessage(onlineUserModel, message);
    }
    
    private static void handleClosedSession(OnlineUserModel onlineUserModel, Session session) {
        log.debug("WS未打开: tenantId={}, sessionId={}, userId={}, token={}", onlineUserModel.getTenantId(),
                session.getId(), onlineUserModel.getUserId(), onlineUserModel.getToken());
        
        try {
            session.close();
        } catch (Exception e) {
            // 忽略关闭异常
        } finally {
            OnlineUserProvider.removeModel(onlineUserModel);
        }
    }
    
}
