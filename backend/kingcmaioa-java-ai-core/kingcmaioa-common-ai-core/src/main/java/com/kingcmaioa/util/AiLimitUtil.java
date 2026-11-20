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

import cn.hutool.cache.CacheUtil;
import cn.hutool.cache.impl.TimedCache;
import com.kingcmaioa.config.AiProperties;
import com.kingcmaioa.util.context.SpringContext;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * AI接口限流
 *
 * @author KINGCMAIOA开发平台组
 * @copyright 高玥贸易有限公司
 * @date 2025/3/7 10:00
 */
public class AiLimitUtil {
    
    private static final AiProperties AI_PROPERTIES = SpringContext.getBean(AiProperties.class);
    
    private static final TimedCache<String, AtomicInteger> LIMIT_CACHE = CacheUtil.newTimedCache(
            Objects.requireNonNull(SpringContext.getBean(AiProperties.class)).getUserLimitTime().toMillis());
    
    private static final String TOTAL_KEY = "ai_limit_total";
    
    static {
        // 一分钟清理一次无用数据
        LIMIT_CACHE.schedulePrune(1000L * 60);
    }
    
    private AiLimitUtil() {
    }
    
    /**
     * 是否可以请求
     *
     * @param userId
     * @return
     */
    public static boolean tryAcquire(String userId) {
        if (StringUtil.isNotEmpty(userId)) {
            // 按用户限制
            AtomicInteger userCount = LIMIT_CACHE.get(userId, false, AtomicInteger::new);
            if (userCount.incrementAndGet() > AI_PROPERTIES.getUserLimitCount()) {
                return false;
            }
        }
        // 所有请求限制
        AtomicInteger totalCount = LIMIT_CACHE.get(TOTAL_KEY, false, AI_PROPERTIES.getTotalLimitTime().toMillis(),
                AtomicInteger::new);
        return totalCount.incrementAndGet() <= AI_PROPERTIES.getTotalLimitCount();
    }
}
