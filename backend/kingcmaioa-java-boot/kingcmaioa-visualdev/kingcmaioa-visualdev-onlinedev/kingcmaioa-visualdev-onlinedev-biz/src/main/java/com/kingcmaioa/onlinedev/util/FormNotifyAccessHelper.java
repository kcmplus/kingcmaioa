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
package com.kingcmaioa.onlinedev.util;

import cn.hutool.core.collection.CollUtil;
import com.kingcmaioa.util.RedisUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.UserProvider;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.Collection;

/**
 * 用户选择提醒：为收件人授予指定表单数据的只读查看授权（飞书/站内跳转免菜单权限）。
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class FormNotifyAccessHelper {

    private static final String KEY_DATA = "formNotify:data:";

    private static final String KEY_MODEL = "formNotify:model:";

    /** 30 天 */
    private static final long TTL_SECONDS = 30L * 24 * 3600;

    private final RedisUtil redisUtil;

    public void grant(Collection<String> userIds, String modelId, String dataId) {
        if (CollUtil.isEmpty(userIds) || StringUtil.isEmpty(modelId) || StringUtil.isEmpty(dataId)) {
            return;
        }
        for (String userId : userIds) {
            if (StringUtil.isEmpty(userId)) {
                continue;
            }
            try {
                redisUtil.set(dataKey(userId, modelId, dataId), "1", TTL_SECONDS);
                redisUtil.set(modelKey(userId, modelId), "1", TTL_SECONDS);
            } catch (Exception e) {
                log.warn("写入表单提醒查看授权失败 userId={}, modelId={}, dataId={}: {}", userId, modelId, dataId,
                        e.getMessage());
            }
        }
    }

    public void grant(String userId, String modelId, String dataId) {
        if (StringUtil.isEmpty(userId)) {
            return;
        }
        grant(java.util.Collections.singletonList(userId), modelId, dataId);
    }

    /** 是否可访问该表单配置/列表（作为提醒收件人） */
    public boolean canAccessModel(String modelId) {
        String userId = UserProvider.getLoginUserId();
        if (StringUtil.isEmpty(userId) || StringUtil.isEmpty(modelId)) {
            return false;
        }
        try {
            return redisUtil.hasKey(modelKey(userId, modelId));
        } catch (Exception e) {
            return false;
        }
    }

    /** 是否可查看指定数据 */
    public boolean canAccessData(String modelId, String dataId) {
        String userId = UserProvider.getLoginUserId();
        if (StringUtil.isEmpty(userId) || StringUtil.isEmpty(modelId) || StringUtil.isEmpty(dataId)) {
            return false;
        }
        try {
            return redisUtil.hasKey(dataKey(userId, modelId, dataId));
        } catch (Exception e) {
            return false;
        }
    }

    private static String dataKey(String userId, String modelId, String dataId) {
        return KEY_DATA + userId + ":" + modelId + ":" + dataId;
    }

    private static String modelKey(String userId, String modelId) {
        return KEY_MODEL + userId + ":" + modelId;
    }
}
