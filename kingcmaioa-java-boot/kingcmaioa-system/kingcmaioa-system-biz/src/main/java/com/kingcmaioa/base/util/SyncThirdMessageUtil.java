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
package com.kingcmaioa.base.util;

import com.kingcmaioa.message.entity.MessageTemplateConfigEntity;
import com.kingcmaioa.message.entity.SendConfigTemplateEntity;
import com.kingcmaioa.message.entity.SendMessageConfigEntity;
import com.kingcmaioa.message.model.SentMessageForm;
import com.kingcmaioa.message.service.MessageTemplateConfigService;
import com.kingcmaioa.message.service.SendConfigTemplateService;
import com.kingcmaioa.message.service.SendMessageConfigService;
import com.kingcmaioa.util.UserProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;

@Component
@RequiredArgsConstructor
public class SyncThirdMessageUtil {
    
    private final SendMessageConfigService sendMessageConfigService;
    
    private final MessageTemplateConfigService templateConfigService;
    
    private final SendConfigTemplateService sendConfigTemplateService;
    
    public SentMessageForm getSentMessageForm(List<String> toUserList, String sendEnCode, String platformName,
            String type, String result) {
        SendMessageConfigEntity sendMessageConfigEntity = sendMessageConfigService.getInfoByEnCode(sendEnCode);
        List<SendConfigTemplateEntity> sendConfigTemplateEntities =
                sendConfigTemplateService.getConfigTemplateListByConfigId(
                sendMessageConfigEntity.getId());
        MessageTemplateConfigEntity templateConfigEntity = templateConfigService.getInfo(
                sendConfigTemplateEntities.get(0).getTemplateId());
        SentMessageForm sentMessageForm = new SentMessageForm();
        sentMessageForm.setUserInfo(UserProvider.getUser());
        sentMessageForm.setToUserIds(toUserList);
        sentMessageForm.setTemplateId(sendMessageConfigEntity.getId());
        sentMessageForm.setTitle(templateConfigEntity.getTitle());
        sentMessageForm.setContent(templateConfigEntity.getContent());
        HashMap<String, Object> hashMap = new HashMap<>();
        hashMap.put("@Result", result);
        hashMap.put("@Type", type);
        hashMap.put("@PlatformName", platformName);
        sentMessageForm.setParameterMap(hashMap);
        return sentMessageForm;
        
    }
}
