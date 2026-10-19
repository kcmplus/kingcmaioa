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
package com.kingcmaioa.database.plugins;

import cn.dev33.satoken.context.SaHolder;
import com.kingcmaioa.database.model.NoTenantInfoModel;
import com.kingcmaioa.util.UserProvider;
import org.apache.commons.lang3.StringUtils;

import java.util.function.Consumer;

public interface ITenantPlugin {
    
    default void printNoTenant(Consumer<NoTenantInfoModel> logConsumer) {
        String stack = null;
        String userId = UserProvider.getUser().getTenantId();
        String token = UserProvider.getToken();
        String url = SaHolder.getRequest().getRequestPath();
        if (url == null) {
            try {
                stack = StringUtils.join(Thread.currentThread().getStackTrace(), "\n");
            } catch (Exception e) {
                e.getStackTrace();
            }
        }
        logConsumer.accept(new NoTenantInfoModel(token, url, stack, userId));
    }
    
}

