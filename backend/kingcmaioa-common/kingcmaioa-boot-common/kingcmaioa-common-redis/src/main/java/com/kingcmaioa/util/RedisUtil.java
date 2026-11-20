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

import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.data.redis.connection.DataType;
import org.springframework.data.redis.core.Cursor;
import org.springframework.data.redis.core.HashOperations;
import org.springframework.data.redis.core.ListOperations;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ScanOptions;
import org.springframework.data.redis.core.SetOperations;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.data.redis.core.ZSetOperations;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

/**
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/3/16 10:51
 */
@Slf4j
@Component
public class RedisUtil {
    
    /**
     * 默认缓存时间 60S
     */
    public static final int CAHCETIME = 60;
    
    /**
     * 默认缓存时间 1hr
     */
    public static final int CAHCEHOUR = CAHCETIME * 60;
    
    /**
     * 默认缓存时间 1Day
     */
    public static final int CAHCEDAY = CAHCEHOUR * 24;
    
    /**
     * 默认缓存时间 1week
     */
    public static final int CAHCEWEEK = CAHCEDAY * 7;
    
    /**
     * 默认缓存时间 1month
     */
    public static final int CAHCEMONTH = CAHCEWEEK * 30;
    
    /**
     * 默认缓存时间 1年
     */
    public static final int CAHCEYEAR = CAHCEMONTH * 12;
    
    private final RedisTemplate<String, Object> redisTemplate;
    
    private final HashOperations<String, Object, Object> objectHashOperations;
    
    private final ListOperations<String, Object> listOperations;
    
    private final SetOperations<String, Object> setOperations;
    
    private final ZSetOperations<String, Object> zSetOperations;
    
    private final ValueOperations<String, Object> valueOperations;
    
    public RedisUtil(RedisTemplate<String, Object> redisTemplate) {
        this.redisTemplate = redisTemplate;
        this.objectHashOperations = redisTemplate.opsForHash();
        this.listOperations = redisTemplate.opsForList();
        this.setOperations = redisTemplate.opsForSet();
        this.zSetOperations = redisTemplate.opsForZSet();
        this.valueOperations = redisTemplate.opsForValue();
    }
    
    // ============================= 共通操作 =============================
    
    /**
     * 指定缓存失效时间
     *
     * @param key  键
     * @param time 时间（秒）
     * @return true 成功，false 失败
     */
    public boolean expire(String key, long time) {
        try {
            if (time > 0) {
                redisTemplate.expire(key, time, TimeUnit.SECONDS);
            }
            return true;
        } catch (Exception e) {
            log.error(e.getMessage(), e);
            return false;
        }
    }
    
    /**
     * 根据 key 获取过期时间
     *
     * @param key 键，不能为 null
     * @return 时间（秒），返回 0 表示永久有效，-2 表示 key 不存在
     */
    public long getExpire(String key) {
        return Optional.ofNullable(redisTemplate.getExpire(key, TimeUnit.SECONDS)).orElse(0L);
    }
    
    /**
     * 判断 key 是否存在
     *
     * @param key 键
     * @return true 存在，false 不存在
     */
    public boolean hasKey(String key) {
        try {
            return redisTemplate.hasKey(key);
        } catch (Exception e) {
            log.error(e.getMessage(), e);
            return false;
        }
    }
    
    /**
     * 删除缓存（支持多个 key）
     *
     * @param keys 可变参数
     */
    public void del(String... keys) {
        if (keys != null && keys.length > 0) {
            if (keys.length == 1) {
                redisTemplate.delete(keys[0]);
            } else {
                redisTemplate.delete(Arrays.asList(keys));
            }
        }
    }
    
    /**
     * 删除缓存（支持多个 key）
     *
     * @param keys 可变参数
     */
    public void del(Collection<String> keys) {
        if (keys != null && !keys.isEmpty()) {
            redisTemplate.delete(keys);
        }
    }
    
    /**
     * 删除白名单外的缓存
     *
     */
    public void delAll() {
        Set<String> keys = findKeysContaining("*");
        if (CollectionUtils.isNotEmpty(keys)) {
            del(keys);
        }
    }
    
    /**
     * 返回key存储的类型
     *
     * @param key
     */
    public String type(String key) {
        DataType dataType = redisTemplate.type(key);
        if (dataType == null) {
            return null;
        }
        return dataType.code();
    }
    
    /**
     * 修改key
     *
     * @param oldKey 旧的key
     * @param newKey 新的key
     */
    public void rename(String oldKey, String newKey) {
        redisTemplate.rename(oldKey, newKey);
    }
    
    /**
     * 查找所有包含指定子串的 key
     *
     * @param findKey 要匹配的子字符串（如 "user*"）
     * @return 匹配的 key 集合
     */
    public Set<String> findKeysContaining(String findKey) {
        Set<String> matchedKeys = scan(findKey);
        if (CollectionUtils.isNotEmpty(matchedKeys)) {
            //排除ID生成器的缓存记录， 如果删除在集群情况下ID生成器的机器编号可能会重复导致生成的ID重复
            matchedKeys = matchedKeys.stream()
                    .filter(s -> !s.startsWith(CacheKeyUtil.IGNORE))
                    .collect(Collectors.toSet());
        }
        return matchedKeys;
    }
    
    /**
     * 查找所有包含指定子串的 key
     *
     * @param findKey 要匹配的子字符串（如 "user*"）
     * @return 匹配的 key 集合
     */
    public Set<String> scan(String findKey) {
        Set<String> matchedKeys = new HashSet<>();
        ScanOptions scanOptions = ScanOptions.scanOptions().match(findKey).count(1000).build();
        
        try (Cursor<String> cursor = redisTemplate.scan(scanOptions)) {
            while (cursor.hasNext()) {
                matchedKeys.add(cursor.next());
            }
        } catch (Exception e) {
            log.error(e.getMessage(), e);
            return Collections.emptySet();
        }
        return matchedKeys;
    }
    
    /**
     * 获取缓存的长度
     *
     * @param key 键
     * @return 长度
     */
    public long getSize(@NonNull String key) {
        long size;
        String type = type(key);
        switch (type) {
            case "string":
                size = getLength(key);
                break;
            case "hash":
                size = hGetSize(key);
                break;
            case "set":
                size = sGetSize(key);
                break;
            case "list":
                size = lGetSize(key);
                break;
            case "zset":
                size = zGetSize(key);
                break;
            default:
                size = 0;
        }
        return size;
    }
    
    /**
     * 获取值
     *
     * @param key
     * @return
     */
    public Object getValue(@NonNull String key) {
        Object value;
        String type = type(key);
        switch (type) {
            case "string":
                value = get(key);
                break;
            case "hash":
                value = hmGet(key);
                break;
            case "set":
                value = sGet(key);
                break;
            case "list":
                value = lGet(key);
                break;
            case "zset":
                value = zGet(key);
                break;
            default:
                value = null;
        }
        return value;
    }
    
    // ============================= String（字符串） =============================
    
    /**
     * 普通缓存获取
     *
     * @param key 键
     * @return 值
     */
    public <T> T get(String key) {
        return key == null ? null : (T) valueOperations.get(key);
    }
    
    /**
     * 普通缓存放入
     *
     * @param key   键
     * @param value 值
     * @return true 成功，false 失败
     */
    public boolean set(String key, Object value) {
        try {
            valueOperations.set(key, value);
            return true;
        } catch (Exception e) {
            log.error(e.getMessage(), e);
            return false;
        }
    }
    
    /**
     * 普通缓存放入并设置时间
     *
     * @param key   键
     * @param value 值
     * @param time  时间（秒），time 要大于 0
     * @return true 成功，false 失败
     */
    public boolean set(String key, Object value, long time) {
        try {
            if (time > 0) {
                valueOperations.set(key, value, time, TimeUnit.SECONDS);
            } else {
                set(key, value);
            }
            return true;
        } catch (Exception e) {
            log.error(e.getMessage(), e);
            return false;
        }
    }
    
    /**
     * 普通缓存放入并设置时间(如果存在)
     *
     * @param key   键
     * @param value 值
     * @param time  时间（秒），time 要大于 0
     * @return true 成功，false 失败
     */
    public boolean setIfPresent(String key, Object value, long time) {
        try {
            if (time > 0) {
                valueOperations.setIfPresent(key, value, time, TimeUnit.SECONDS);
            } else {
                set(key, value);
            }
            return true;
        } catch (Exception e) {
            log.error(e.getMessage(), e);
            return false;
        }
    }
    
    /**
     * 普通缓存放入并设置时间(如果不存在)
     *
     * @param key   键
     * @param value 值
     * @param time  时间（秒），time 要大于 0
     * @return true 成功，false 失败
     */
    public boolean setIfAbsent(String key, Object value, long time) {
        try {
            if (time > 0) {
                valueOperations.setIfAbsent(key, value, time, TimeUnit.SECONDS);
            } else {
                set(key, value);
            }
            return true;
        } catch (Exception e) {
            log.error(e.getMessage(), e);
            return false;
        }
    }
    
    /**
     * 递增
     *
     * @param key   键
     * @param delta 要增加几（大于0）
     * @return 递增后的值
     */
    public long incr(String key, long delta) {
        return Optional.ofNullable(valueOperations.increment(key, delta)).orElse(0L);
    }
    
    /**
     * 递减
     *
     * @param key   键
     * @param delta 要减少几（小于0）
     * @return 递减后的值
     */
    public long decr(String key, long delta) {
        return Optional.ofNullable(valueOperations.increment(key, -delta)).orElse(0L);
    }
    
    /**
     * 返回键 key 储存的字符串值的长度
     *
     * @param key 键
     * @return 字符串值的长度。 当键 key 不存在时， 命令返回 0
     */
    public long getLength(@NonNull String key) {
        return Optional.ofNullable(valueOperations.size(key)).orElse(0L);
    }
    
    // ============================= Hash（哈希） =============================
    
    /**
     * HashGet
     *
     * @param key  键 不能为null
     * @param item 项 不能为null
     * @return 值
     */
    public <T> T hGet(String key, String item) {
        return (T) objectHashOperations.get(key, item);
    }
    
    /**
     * 获取 hash 中的所有键值对
     *
     * @param key 键
     * @return Map
     */
    public <K, V> Map<K, V> hmGet(String key) {
        return (Map<K, V>) objectHashOperations.entries(key);
    }
    
    /**
     * HashSet
     *
     * @param key 键
     * @param map 对应多个键值
     * @return true 成功，false 失败
     */
    public <V> boolean hmSet(String key, Map<String, V> map) {
        try {
            objectHashOperations.putAll(key, map);
            return true;
        } catch (Exception e) {
            log.error(e.getMessage(), e);
            return false;
        }
    }
    
    /**
     * HashSet 并设置时间
     *
     * @param key  键
     * @param map  对应多个键值
     * @param time 时间（秒）
     * @return true 成功，false 失败
     */
    public <V> boolean hmSet(String key, Map<String, V> map, long time) {
        try {
            objectHashOperations.putAll(key, map);
            if (time > 0) {
                expire(key, time);
            }
            return true;
        } catch (Exception e) {
            log.error(e.getMessage(), e);
            return false;
        }
    }
    
    /**
     * 向一张 hash 表中放入数据，如果不存在将创建
     *
     * @param key   键
     * @param item  项
     * @param value 值
     * @return true 成功，false 失败
     */
    public boolean hSet(String key, String item, Object value) {
        try {
            objectHashOperations.put(key, item, value);
            return true;
        } catch (Exception e) {
            log.error(e.getMessage(), e);
            return false;
        }
    }
    
    /**
     * 向 hash 表中放入数据并设置过期时间
     *
     * @param key   键
     * @param item  项
     * @param value 值
     * @param time  时间（秒）
     * @return true 成功，false 失败
     */
    public boolean hSet(String key, String item, Object value, long time) {
        try {
            objectHashOperations.put(key, item, value);
            if (time > 0) {
                expire(key, time);
            }
            return true;
        } catch (Exception e) {
            log.error(e.getMessage(), e);
            return false;
        }
    }
    
    /**
     * 删除 hash 表中的值
     *
     * @param key  键 不能为null
     * @param item 项 可以使多个 不能为null
     */
    public void hDel(String key, Object... item) {
        objectHashOperations.delete(key, item);
    }
    
    /**
     * 判断 hash 表中是否有该项的值
     *
     * @param key  键 不能为null
     * @param item 项 不能为null
     * @return true 存在，false 不存在
     */
    public boolean hHasKey(String key, String item) {
        return objectHashOperations.hasKey(key, item);
    }
    
    /**
     * hash 递增 如果不存在，就会创建一个 并把新增后的值返回
     *
     * @param key  键
     * @param item 项
     * @param by   要增加几（大于0）
     * @return 新增后的值
     */
    public double hIncr(String key, String item, double by) {
        return objectHashOperations.increment(key, item, by);
    }
    
    /**
     * hash 递减
     *
     * @param key  键
     * @param item 项
     * @param by   要减少几（大于0）
     * @return 减少后的值
     */
    public double hDecr(String key, String item, double by) {
        return objectHashOperations.increment(key, item, -by);
    }
    
    /**
     * 获取 hash 缓存的长度
     *
     * @param key 键
     * @return 长度
     */
    public long hGetSize(String key) {
        try {
            return objectHashOperations.size(key);
        } catch (Exception e) {
            log.error(e.getMessage(), e);
            return 0;
        }
    }
    
    // ============================= Set（集合） =============================
    
    /**
     * 根据 key 获取 Set 中的所有值
     *
     * @param key 键
     * @return Set<Object>
     */
    public <T> Set<T> sGet(String key) {
        try {
            return (Set<T>) setOperations.members(key);
        } catch (Exception e) {
            log.error(e.getMessage(), e);
            return Collections.emptySet();
        }
    }
    
    /**
     * 判断 value 是否是 key 的成员
     *
     * @param key   键
     * @param value 值
     * @return true 是，false 否
     */
    public boolean sIsMember(String key, Object value) {
        try {
            return setOperations.isMember(key, value);
        } catch (Exception e) {
            log.error(e.getMessage(), e);
            return false;
        }
    }
    
    /**
     * 将数据放入 set 缓存
     *
     * @param key    键
     * @param values 值 可以是多个
     * @return 成功个数
     */
    public long sSet(String key, Object... values) {
        try {
            return setOperations.add(key, values);
        } catch (Exception e) {
            log.error(e.getMessage(), e);
            return 0;
        }
    }
    
    /**
     * 将 set 数据放入缓存并设置过期时间
     *
     * @param key    键
     * @param time   时间（秒）
     * @param values 值
     * @return 成功个数
     */
    public long sSetAndTime(String key, long time, Object... values) {
        try {
            Long count = setOperations.add(key, values);
            if (time > 0) {
                expire(key, time);
            }
            return count == null ? 0 : count;
        } catch (Exception e) {
            log.error(e.getMessage(), e);
            return 0;
        }
    }
    
    /**
     * 获取 set 缓存的长度
     *
     * @param key 键
     * @return 长度
     */
    public long sGetSize(String key) {
        try {
            return setOperations.size(key);
        } catch (Exception e) {
            log.error(e.getMessage(), e);
            return 0;
        }
    }
    
    /**
     * 移除值为 value 的元素
     *
     * @param key    键
     * @param values 值 可以是多个
     * @return 移除的个数
     */
    public long sDel(String key, Object... values) {
        try {
            return setOperations.remove(key, values);
        } catch (Exception e) {
            log.error(e.getMessage(), e);
            return 0;
        }
    }
    
    // ============================= List（列表） =============================
    
    /**
     * 获取 list 缓存的内容（全部）
     *
     * @param key 键
     * @return List<Object>
     */
    public <T> List<T> lGet(String key) {
        try {
            return lGet(key, 0, -1);
        } catch (Exception e) {
            log.error(e.getMessage(), e);
            return Collections.emptyList();
        }
    }
    
    /**
     * 获取 list 缓存的内容（范围）
     *
     * @param key   键
     * @param start 开始
     * @param end   结束（0 到 -1 代表所有值）
     * @return List<Object>
     */
    public <T> List<T> lGet(String key, long start, long end) {
        try {
            return (List<T>) listOperations.range(key, start, end);
        } catch (Exception e) {
            log.error(e.getMessage(), e);
            return Collections.emptyList();
        }
    }
    
    /**
     * 获取 list 缓存的长度
     *
     * @param key 键
     * @return 长度
     */
    public long lGetSize(String key) {
        try {
            return listOperations.size(key);
        } catch (Exception e) {
            log.error(e.getMessage(), e);
            return 0;
        }
    }
    
    /**
     * 通过索引获取 list 中的值
     *
     * @param key   键
     * @param index 索引（从0开始，负数表示从末尾）
     * @return 值
     */
    public <T> T lGetIndex(String key, long index) {
        try {
            return (T) listOperations.index(key, index);
        } catch (Exception e) {
            log.error(e.getMessage(), e);
            return null;
        }
    }
    
    /**
     * 将 list 放入缓存尾部
     *
     * @param key   键
     * @param value 值
     * @return true 成功
     */
    public boolean lSet(String key, Object... value) {
        try {
            listOperations.rightPushAll(key, value);
            return true;
        } catch (Exception e) {
            log.error(e.getMessage(), e);
            return false;
        }
    }
    
    /**
     * 将 list 放入缓存尾部
     *
     * @param key   键
     * @param value 值
     * @return true 成功
     */
    public <T> boolean lSet(String key, Collection<T> value) {
        try {
            listOperations.rightPushAll(key, (Collection) value);
            return true;
        } catch (Exception e) {
            log.error(e.getMessage(), e);
            return false;
        }
    }
    
    /**
     * 将 list 放入缓存尾部并设置过期时间
     *
     * @param key   键
     * @param value 值
     * @param time  时间（秒）
     * @return true 成功
     */
    public boolean lSet(String key, Object value, long time) {
        try {
            listOperations.rightPush(key, value);
            if (time > 0) {
                expire(key, time);
            }
            return true;
        } catch (Exception e) {
            log.error(e.getMessage(), e);
            return false;
        }
    }
    
    /**
     * 将 list 放入缓存尾部并设置过期时间
     *
     * @param key   键
     * @param value 值
     * @param time  时间（秒）
     * @return true 成功
     */
    public <T> boolean lSet(String key, Collection<T> value, long time) {
        try {
            listOperations.rightPushAll(key, (Collection) value);
            if (time > 0) {
                expire(key, time);
            }
            return true;
        } catch (Exception e) {
            log.error(e.getMessage(), e);
            return false;
        }
    }
    
    /**
     * 根据索引修改 list 中的某条数据
     *
     * @param key   键
     * @param index 索引
     * @param value 值
     * @return true 成功
     */
    public boolean lUpdateIndex(String key, long index, Object value) {
        try {
            listOperations.set(key, index, value);
            return true;
        } catch (Exception e) {
            log.error(e.getMessage(), e);
            return false;
        }
    }
    
    /**
     * 移除 N 个值为 value 的元素
     *
     * @param key   键
     * @param count 移除多少个（>0: 从头开始；<0: 从尾开始；=0: 移除全部）
     * @param value 值
     * @return 移除的个数
     */
    public long lDel(String key, long count, Object value) {
        try {
            return listOperations.remove(key, count, value);
        } catch (Exception e) {
            log.error(e.getMessage(), e);
            return 0;
        }
    }
    
    // ============================= ZSet（有序集合） =============================
    
    /**
     * 向有序集合添加元素
     */
    public boolean zAdd(String key, Object value, double score) {
        try {
            zSetOperations.add(key, value, score);
            return true;
        } catch (Exception e) {
            log.error(e.getMessage(), e);
            return false;
        }
    }
    
    /**
     * 批量添加有序集合
     */
    public boolean zAddBatch(String key, Set<ZSetOperations.TypedTuple<Object>> tuples) {
        try {
            zSetOperations.add(key, tuples);
            return true;
        } catch (Exception e) {
            log.error(e.getMessage(), e);
            return false;
        }
    }
    
    /**
     * 获取有序集合的元素（按分数从小到大）
     */
    public <T> Set<T> zGet(String key) {
        return zRange(key, 0, -1);
    }
    
    /**
     * 获取有序集合的元素（按分数从小到大）
     */
    public <T> Set<T> zRange(String key, long start, long end) {
        try {
            return (Set<T>) zSetOperations.range(key, start, end);
        } catch (Exception e) {
            log.error(e.getMessage(), e);
            return Collections.emptySet();
        }
    }
    
    /**
     * 获取有序集合的元素（按分数从大到小）
     */
    public <T> Set<T> zRevRange(String key, long start, long end) {
        try {
            return (Set<T>) zSetOperations.reverseRange(key, start, end);
        } catch (Exception e) {
            log.error(e.getMessage(), e);
            return Collections.emptySet();
        }
    }
    
    /**
     * 根据分数区间获取元素（升序）
     */
    public <T> Set<T> zRangeByScore(String key, double min, double max) {
        try {
            return (Set<T>) zSetOperations.rangeByScore(key, min, max);
        } catch (Exception e) {
            log.error(e.getMessage(), e);
            return Collections.emptySet();
        }
    }
    
    /**
     * 获取有序集合的分数
     */
    public Double zScore(String key, Object value) {
        try {
            return zSetOperations.score(key, value);
        } catch (Exception e) {
            log.error(e.getMessage(), e);
            return null;
        }
    }
    
    /**
     * 删除有序集合中的元素
     */
    public long zDel(String key, Object... values) {
        try {
            return zSetOperations.remove(key, values);
        } catch (Exception e) {
            log.error(e.getMessage(), e);
            return 0;
        }
    }
    
    /**
     * 获取有序集合的长度
     *
     * @param key 键
     * @return 长度
     */
    public long zGetSize(String key) {
        try {
            return zSetOperations.size(key);
        } catch (Exception e) {
            log.error(e.getMessage(), e);
            return 0;
        }
    }
}
