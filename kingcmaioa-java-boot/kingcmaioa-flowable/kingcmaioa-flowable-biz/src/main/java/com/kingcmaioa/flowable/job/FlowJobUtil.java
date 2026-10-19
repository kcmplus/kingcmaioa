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

import com.kingcmaioa.flowable.model.time.FlowTimeModel;
import com.kingcmaioa.flowable.util.TimeUtil;
import com.kingcmaioa.util.CacheKeyUtil;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.RedisUtil;
import com.kingcmaioa.util.StringUtil;
import lombok.extern.slf4j.Slf4j;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * @author KINGCMAIOA开发平台组
 * @version V3.3.0 flowable
 * @copyright 高玥贸易有限公司
 * @date 2024/6/15 17:37
 */
@Slf4j
public class FlowJobUtil {
    
    /**
     * 自动审批
     */
    public static final String OPERATOR_REDIS_KEY = CacheKeyUtil.FLOWABLE + "operator";
    
    /**
     * 自动转审
     */
    public static final String OPERATOR_TRANSFER = CacheKeyUtil.FLOWABLE + "transfer";
    
    /**
     * 超时
     */
    public static final String TIME_REDIS_KEY = CacheKeyUtil.FLOWABLE + "timeModel";
    
    /**
     * 提醒
     */
    public static final String NOTICE_REDIS_KEY = CacheKeyUtil.FLOWABLE + "notice";
    
    private FlowJobUtil() {
    }
    
    public static FlowTimeModel getModel(FlowTimeModel model, RedisUtil redisUtil) {
        String id = model.getOperatorId();
        String hashValues = redisUtil.hGet(Boolean.TRUE.equals(model.getOverTime()) ? TIME_REDIS_KEY : NOTICE_REDIS_KEY,
                id);
        return StringUtil.isNotEmpty(hashValues) ? JsonUtil.getJsonToBean(hashValues, FlowTimeModel.class) : null;
    }
    
    public static void insertModel(FlowTimeModel model, RedisUtil redisUtil) {
        String integrateId = model.getOperatorId();
        redisUtil.hSet(Boolean.TRUE.equals(model.getOverTime()) ? TIME_REDIS_KEY : NOTICE_REDIS_KEY, integrateId,
                JsonUtil.getObjectToString(model));
    }
    
    public static void removeModel(FlowTimeModel model, RedisUtil redisUtil) {
        redisUtil.hDel(Boolean.TRUE.equals(model.getOverTime()) ? TIME_REDIS_KEY : NOTICE_REDIS_KEY,
                model.getOperatorId());
    }
    
    //-----------------------审批------------------------------
    
    public static void insertOperator(FlowTimeModel model, RedisUtil redisUtil) {
        redisUtil.hSet(OPERATOR_REDIS_KEY, model.getOperatorId(), JsonUtil.getObjectToString(model));
    }
    
    public static List<FlowTimeModel> getOperator(RedisUtil redisUtil) {
        return getList(redisUtil, OPERATOR_REDIS_KEY);
    }
    
    //-----------------------转审------------------------------
    
    public static void removeTransfer(FlowTimeModel model, RedisUtil redisUtil) {
        redisUtil.hDel(OPERATOR_TRANSFER, model.getOperatorId());
    }
    
    public static void insertTransfer(FlowTimeModel model, RedisUtil redisUtil) {
        redisUtil.hSet(OPERATOR_TRANSFER, model.getOperatorId(), JsonUtil.getObjectToString(model));
    }
    
    public static List<FlowTimeModel> getTransfer(RedisUtil redisUtil) {
        return getList(redisUtil, OPERATOR_TRANSFER);
    }
    
    //-----------------------删除------------------------------
    
    public static void deleteByOperatorId(String operatorId, RedisUtil redisUtil) {
        FlowTimeModel timeModel = new FlowTimeModel();
        timeModel.setOperatorId(operatorId);
        FlowTimeModel flowTimeModel = getModel(timeModel, redisUtil);
        if (null != flowTimeModel) {
            TimeUtil.deleteJob(flowTimeModel.getId());
            remove(flowTimeModel, redisUtil);
        }
        timeModel.setOverTime(true);
        FlowTimeModel overTimeModel = getModel(timeModel, redisUtil);
        if (null != overTimeModel) {
            TimeUtil.deleteJob(overTimeModel.getId());
            remove(overTimeModel, redisUtil);
        }
    }
    
    public static void remove(FlowTimeModel model, RedisUtil redisUtil) {
        redisUtil.hDel(OPERATOR_TRANSFER, model.getOperatorId());
        redisUtil.hDel(OPERATOR_REDIS_KEY, model.getOperatorId());
        redisUtil.hDel(TIME_REDIS_KEY, model.getOperatorId());
        redisUtil.hDel(NOTICE_REDIS_KEY, model.getOperatorId());
    }
    
    public static List<FlowTimeModel> getList(RedisUtil redisUtil, String key) {
        List<FlowTimeModel> list = new ArrayList<>();
        Map<String, String> objectMap = redisUtil.hmGet(key);
        if (!objectMap.isEmpty()) {
            for (String value : objectMap.values()) {
                if (StringUtil.isNotEmpty(value)) {
                    list.add(JsonUtil.getJsonToBean(value, FlowTimeModel.class));
                }
            }
        }
        return list;
    }
}
