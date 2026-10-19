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

import cn.hutool.core.collection.CollUtil;
import com.kingcmaioa.config.AiProperties;
import com.kingcmaioa.model.ai.AiModel;
import com.kingcmaioa.util.context.SpringContext;

public class AiUtil {
    
    private static final AiProperties PROPERTIES = SpringContext.getBean(AiProperties.class);
    
    public static AiModel getAiModel() {
        AiModel ai = new AiModel();
        if (PROPERTIES != null) {
            ai.setBaseUrl(PROPERTIES.getApiHost());
            if (CollUtil.isNotEmpty(PROPERTIES.getApiKey())) {
                ai.setCredential(PROPERTIES.getApiKey().get(0));
            }
            AiProperties.ChatOption chat = PROPERTIES.getChat();
            if (chat != null) {
                ai.setModel(chat.getMode());
            }
        }
        return ai;
    }
    
}
