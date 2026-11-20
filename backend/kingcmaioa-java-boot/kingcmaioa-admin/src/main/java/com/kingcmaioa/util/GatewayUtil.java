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

/**
 * 网关工具类
 */
public class GatewayUtil {
    
    private static final long TIMEOUT = 1000L * 60;
    
    private static TimedCache<String, Integer> renewLimit = null;
    
    static {
        renewLimit = CacheUtil.newTimedCache(TIMEOUT);
        // 一分钟清理一次无用数据
        renewLimit.schedulePrune(TIMEOUT);
    }
    
    private GatewayUtil() {
    }
    
    /**
     * 同一个TOKEN一分钟内只会续期一次
     */
    public static void renewToken(String token) {
        if (renewLimit.containsKey(token)) {
            return;
        }
        UserProvider.renewTimeout(token);
        renewLimit.put(token, 0);
    }
    
}
