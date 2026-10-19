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
import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.message.entity.MessageEntity;
import com.kingcmaioa.message.enums.BusinessCategoryEnum;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.Objects;

/**
 * 消息推送工具类
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2024-07-07
 */
@Component
public class PushMessageUtil {
    
    PushMessageUtil() {
    }
    
    /**
     * 工作流消息发送
     *
     */
    public static void pushMessage(Map<String, MessageEntity> map, UserInfo userInfo, int messageType) {
        for (Map.Entry<String, MessageEntity> userItem : map.entrySet()) {
            String userId = userItem.getKey();
            MessageEntity entity = userItem.getValue();
            for (OnlineUserModel item : OnlineUserProvider.getUserModelArrayList()) {
                if (userId.equals(item.getUserId()) && Objects.equals(userInfo.getTenantId(), item.getTenantId())) {
                    JSONObject jsonObject = new JSONObject();
                    jsonObject.put("method", "messagePush");
                    jsonObject.put("enCode", BusinessCategoryEnum.getByCode(messageType).getEnCode());
                    jsonObject.put("unreadNoticeCount", 1);
                    jsonObject.put("messageType", messageType);
                    jsonObject.put("userId", userInfo.getUserId());
                    jsonObject.put("toUserId", userId);
                    jsonObject.put("title", entity.getTitle());
                    jsonObject.put("id", entity.getId());
                    jsonObject.put("messageDefaultTime",
                            entity.getLastModifyTime() != null ? entity.getLastModifyTime().getTime() : null);
                    OnlineUserProvider.sendMessage(item, jsonObject);
                }
            }
        }
    }
    
}
