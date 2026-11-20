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
package com.kingcmaioa.database;

import com.kingcmaioa.event.ProjectEventListener;
import com.kingcmaioa.metadata.constant.BaseTypeConst;
import com.kingcmaioa.metadata.provider.DataTypeProvider;
import com.kingcmaioa.module.ProjectEventInstance;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

/**
 * 数据库映射 监听器(相关修改，移除数据库映射缓存)
 *
 * @author KINGCMAIOA开发平台组
 * @version v7.0.0
 * @copyright 高玥贸易有限公司
 * @date 2026/4/20 17:22:12
 */
@Component
@RequiredArgsConstructor
public class DataTypeListener {
    
    private final DataTypeProvider dataTypeProvider;
    
    /**
     * 监听缓存-有缓存则移除相关数据
     */
    @ProjectEventListener(channelRegex = BaseTypeConst.CACHE_KEY_BASE_TYPE + ".*")
    public void onRedisKeySetEvent(ProjectEventInstance redisEvent) {
        String key = redisEvent.getChannel();
        // 获取多租户编码
        key = key.substring(BaseTypeConst.CACHE_KEY_BASE_TYPE.length());
        dataTypeProvider.removeTenantCache(key);
    }
    
}
