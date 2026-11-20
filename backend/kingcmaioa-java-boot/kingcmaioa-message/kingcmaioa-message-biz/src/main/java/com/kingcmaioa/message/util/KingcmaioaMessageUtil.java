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

import com.kingcmaioa.message.entity.MessageEntity;
import com.kingcmaioa.message.entity.NoticeEntity;
import com.kingcmaioa.util.RandomUtil;

import java.util.Date;

/**
 * 消息实体类
 *
 * @版本： V3.2.0
 * @版权： 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @作者： KINGCMAIOA开发平台组
 * @日期： 2021/4/22 9:06
 */
public class KingcmaioaMessageUtil {
    
    KingcmaioaMessageUtil() {
    }
    
    public static NoticeEntity setMessageEntity(String userId, String title, String bodyText, Integer recType) {
        NoticeEntity entity = new NoticeEntity();
        entity.setTitle(title);
        entity.setBodyText(bodyText);
        entity.setId(RandomUtil.uuId());
        entity.setCreatorUserId(userId);
        entity.setCreatorTime(new Date());
        entity.setLastModifyTime(entity.getCreatorTime());
        entity.setLastModifyUserId(entity.getCreatorUserId());
        return entity;
    }
    
    public static MessageEntity setMessageReceiveEntity(String toUserId, String title, Integer sendType) {
        MessageEntity entity = new MessageEntity();
        entity.setId(RandomUtil.uuId());
        entity.setUserId(toUserId);
        entity.setIsRead(0);
        entity.setType(sendType);
        entity.setFlowType(1);
        entity.setTitle(title);
        return entity;
    }
}
