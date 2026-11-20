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
package com.kingcmaioa.i18n.config;

import jakarta.annotation.Resource;
import com.kingcmaioa.event.ProjectEventListener;
import com.kingcmaioa.i18n.constant.I18nConst;
import com.kingcmaioa.i18n.provider.MyI18nMessageProvider;
import com.kingcmaioa.module.ProjectEventInstance;
import org.springframework.context.annotation.Configuration;

/**
 * 国际化语言Redis缓存监听配置 收到租户多语言缓存变动时清空租户多语言缓存
 */
@Configuration(proxyBeanMethods = false)
public class I18nRefreshListenerConfig {
    
    @Resource
    private MyI18nMessageProvider myI18nMessageProvider;
    
    @ProjectEventListener(channelRegex = {I18nConst.CACHE_KEY_SERVER + ".*", I18nConst.CACHE_KEY_FRONT + ".*"})
    //    @ProjectEventListener(channelSpel = {"#root.channel.startsWith(T(com.kingcmaioa.i18n.constant.I18nConst)
    //    .CACHE_KEY_SERVER) || #root.channel.startsWith(T(com.kingcmaioa.i18n.constant.I18nConst).CACHE_KEY_FRONT)"})
    public void onRedisKeySetEvent(ProjectEventInstance redisEvent) {
        String key = redisEvent.getChannel();
        // 获取多租户编码
        key = key.replace(I18nConst.CACHE_KEY_SERVER, "").replace(I18nConst.CACHE_KEY_FRONT, "");
        myI18nMessageProvider.removeTenantCache(key);
    }
    
}
