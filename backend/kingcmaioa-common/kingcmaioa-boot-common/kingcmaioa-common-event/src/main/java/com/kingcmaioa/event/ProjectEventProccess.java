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

import cn.hutool.core.text.StrPool;
import com.alibaba.fastjson2.JSON;
import com.baomidou.lock.LockInfo;
import com.baomidou.lock.LockTemplate;
import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.config.ConfigValueUtil;
import com.kingcmaioa.consts.ProjectEventConst;
import com.kingcmaioa.consts.RedisConst;
import com.kingcmaioa.database.util.TenantDataSourceUtil;
import com.kingcmaioa.module.ProjectEvent;
import com.kingcmaioa.module.ProjectEventInstance;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.UserProvider;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;

import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * 自定义事件执行
 */
@Slf4j
public class ProjectEventProccess {
    
    /**
     * 集群模式锁定事件
     */
    private static final long LOCK_TIME = 24 * 60 * 60000L;
    
    private final LockTemplate lockTemplate;
    
    private final ConfigValueUtil configValueUtil;
    
    public ProjectEventProccess(LockTemplate lockTemplate, ConfigValueUtil configValueUtil) {
        this.lockTemplate = lockTemplate;
        this.configValueUtil = configValueUtil;
    }
    
    /**
     * 同步执行
     *
     * @param event
     */
    @EventListener(condition = "(#event?.async ?: false) == false")
    public void onApplicationEvent(ProjectEventInstance event) {
        processEvent(event);
    }
    
    /**
     * 异步执行
     *
     * @param event
     */
    @Async
    @EventListener(condition = "#event?.async == true")
    public void onApplicationEventAsync(ProjectEventInstance event) {
        processEvent(event);
    }
    
    private void processEvent(ProjectEvent event) {
        String topic = event.getToptic();
        List<Consumer<ProjectEvent>> eventListener = ProjectEventHolder.getEventListener(topic, event);
        LockInfo lock = null;
        // 集群消费模式, 添加Redis锁
        if (!eventListener.isEmpty() && Objects.equals(event.getMessageModel(),
                ProjectEventConst.EVENT_PUBLISH_MODEL_CLUSTERING)) {
            // lock:服务名:事件编号
            String key = RedisConst.getRedisLock4JPrefix() + configValueUtil.getApplicationName() + StrPool.COLON
                    + event.getEventId().toString();
            lock = lockTemplate.lock(key, LOCK_TIME, 0L);
            if (lock == null) {
                if (log.isDebugEnabled()) {
                    log.debug("事件在其他服务已经处理: {}", JSON.toJSONString(event));
                }
                return;
            }
        }
        try {
            // 设置用户信息
            if (!eventListener.isEmpty()) {
                UserInfo userInfo = null;
                // 初始化线程用户信息
                if (event.getToken() != null) {
                    userInfo = UserProvider.getUser(event.getToken());
                    UserProvider.setLocalLoginUser(userInfo);
                }
                // 开启多租户 切库
                if (configValueUtil.isMultiTenancy()) {
                    if (userInfo != null && StringUtil.isNotEmpty(userInfo.getTenantId())) {
                        // 优先从用户获取多租户
                        TenantDataSourceUtil.switchTenant(userInfo.getTenantId());
                    } else if (event.getTenantId() != null) {
                        // 从事件里获取多租户
                        TenantDataSourceUtil.switchTenant(event.getTenantId());
                    }
                }
            }
            for (Consumer<ProjectEvent> consumer : eventListener) {
                consumer.accept(event);
            }
        } catch (Exception e) {
            lockTemplate.releaseLock(lock);
            log.error("事件处理失败: {}", event, e);
            throw e;
        }
    }
}
