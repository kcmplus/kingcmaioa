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
package com.kingcmaioa.flowable.job;

import com.kingcmaioa.flowable.model.trigger.TimeTriggerModel;
import com.kingcmaioa.util.CacheKeyUtil;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.RedisUtil;
import com.kingcmaioa.util.StringUtil;
import lombok.extern.slf4j.Slf4j;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * 类的描述
 *
 * @author KINGCMAIOAKINGCMAIOA开发组
 * @version 5.0.x
 * @since 2024/9/20 10:22
 */
@Slf4j
public class TriggerJobUtil {
    
    public static final String TRIGGER_MODEL = CacheKeyUtil.FLOWABLE + "trigger";
    
    private TriggerJobUtil() {
    }
    
    public static TimeTriggerModel getModel(TimeTriggerModel model, RedisUtil redisUtil) {
        String hashValues = redisUtil.hGet(TRIGGER_MODEL, model.getId());
        return StringUtil.isNotEmpty(hashValues) ? JsonUtil.getJsonToBean(hashValues, TimeTriggerModel.class) : null;
    }
    
    public static void insertModel(TimeTriggerModel model, RedisUtil redisUtil) {
        String id = model.getId();
        redisUtil.hSet(TRIGGER_MODEL, id, JsonUtil.getObjectToString(model));
    }
    
    public static void removeModel(TimeTriggerModel model, RedisUtil redisUtil) {
        redisUtil.hDel(TRIGGER_MODEL, model.getId());
    }
    
    public static List<TimeTriggerModel> getList(RedisUtil redisUtil) {
        List<TimeTriggerModel> list = new ArrayList<>();
        Map<String, String> objectMap = redisUtil.hmGet(TRIGGER_MODEL);
        if (!objectMap.isEmpty()) {
            for (String value : objectMap.values()) {
                if (StringUtil.isNotEmpty(value)) {
                    list.add(JsonUtil.getJsonToBean(value, TimeTriggerModel.class));
                }
            }
        }
        return list;
    }
    
}
