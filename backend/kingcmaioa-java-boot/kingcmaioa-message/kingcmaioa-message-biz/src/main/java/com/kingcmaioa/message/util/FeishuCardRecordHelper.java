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

import com.alibaba.fastjson2.JSONObject;
import com.kingcmaioa.util.RedisUtil;
import com.kingcmaioa.util.StringUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

/**
 * 飞书卡片 message_id 与经办映射（Redis，默认 30 天）。
 */
@Component
@RequiredArgsConstructor
public class FeishuCardRecordHelper {

    public static final String KEY_PREFIX = "feishu:card:op:";

    public static final String MSG_KEY_PREFIX = "feishu:card:msg:";

    /** 与飞书卡片交互有效期对齐 */
    public static final long TTL_SECONDS = RedisUtil.CAHCEDAY * 30L;

    private final RedisUtil redisUtil;

    public void save(String operatorId, String messageId, String title, String summary) {
        if (StringUtil.isEmpty(operatorId) || StringUtil.isEmpty(messageId)) {
            return;
        }
        JSONObject meta = new JSONObject();
        meta.put("messageId", messageId);
        meta.put("operatorId", operatorId);
        meta.put("title", title);
        meta.put("summary", summary);
        meta.put("status", "pending");
        redisUtil.set(KEY_PREFIX + operatorId, meta.toJSONString(), TTL_SECONDS);
        redisUtil.set(MSG_KEY_PREFIX + messageId, operatorId, TTL_SECONDS);
    }

    public JSONObject getByOperatorId(String operatorId) {
        if (StringUtil.isEmpty(operatorId)) {
            return null;
        }
        Object val = redisUtil.getValue(KEY_PREFIX + operatorId);
        if (val == null) {
            return null;
        }
        return JSONObject.parseObject(String.valueOf(val));
    }

    public String getMessageId(String operatorId) {
        JSONObject meta = getByOperatorId(operatorId);
        return meta == null ? null : meta.getString("messageId");
    }

    public void markStatus(String operatorId, String status) {
        JSONObject meta = getByOperatorId(operatorId);
        if (meta == null) {
            return;
        }
        meta.put("status", status);
        redisUtil.set(KEY_PREFIX + operatorId, meta.toJSONString(), TTL_SECONDS);
    }
}
