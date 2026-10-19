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
package com.kingcmaioa.flowable.util;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.script.DefaultRedisScript;
import org.springframework.data.redis.core.script.RedisScript;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.concurrent.TimeUnit;

/**
 * 类的描述
 *
 * @author KINGCMAIOAKINGCMAIOA开发组
 * @version 5.0.x
 * @since 2025/1/9 14:19
 */
@Component
@RequiredArgsConstructor
public class RedisLock {
    
    private static final String LOCK_KEY_PREFIX = "workflow-lock:";
    
    private final RedisTemplate<String, Object> redisTemplate;
    
    private String getLockKey(String lockName) {
        return LOCK_KEY_PREFIX + lockName;
    }
    
    // false表示设置失败
    public boolean lock(String lockName, String lockValue, long expireTime, TimeUnit unit) {
        Boolean result = redisTemplate.opsForValue()
                .setIfAbsent(getLockKey(lockName), lockValue, unit.toSeconds(expireTime), TimeUnit.SECONDS);
        
        return Boolean.TRUE.equals(result);
    }
    
    public boolean unlock(String lockName, String lockValue) {
        String script = "if redis.call('get', KEYS[1]) == ARGV[1] then return redis.call('del', KEYS[1]) else return "
                + "0 end";
        RedisScript<Long> redisScript = new DefaultRedisScript<>(script, Long.class);
        Long result = redisTemplate.execute(redisScript, Collections.singletonList(getLockKey(lockName)),
                Collections.singletonList(lockValue));
        assert result != null;
        return result > 0;
    }
}
