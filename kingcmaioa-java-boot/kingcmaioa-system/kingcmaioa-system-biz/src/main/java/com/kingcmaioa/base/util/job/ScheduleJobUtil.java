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
package com.kingcmaioa.base.util.job;

import com.kingcmaioa.base.model.schedule.ScheduleJobModel;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.RedisUtil;
import com.kingcmaioa.util.StringUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * 流程设计
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.3.0 flowable
 * @copyright 高玥贸易有限公司
 * @date 2024/6/15 17:37
 */
@Component
@Slf4j
public class ScheduleJobUtil {
    
    /**
     * 缓存key
     */
    public static final String WORKTIMEOUT_REDIS_KEY = "idgenerator_Schedule";
    
    /**
     * 将数据放入缓存
     *
     * @copyright 高玥贸易有限公司
     * @date 2024/6/2
     */
    public void insertRedis(List<ScheduleJobModel> scheduleJobList, RedisUtil redisUtil) {
        for (ScheduleJobModel jobModel : scheduleJobList) {
            String id = jobModel.getId();
            String objectToString = JsonUtil.getObjectToString(jobModel);
            redisUtil.hSet(WORKTIMEOUT_REDIS_KEY, id, objectToString);
        }
    }
    
    /**
     * 定时器取用数据调用创建方法
     *
     * @copyright 高玥贸易有限公司
     * @date 2024/6/2
     */
    public List<ScheduleJobModel> getListRedis(RedisUtil redisUtil) {
        List<ScheduleJobModel> scheduleJobList = new ArrayList<>();
        if (redisUtil.hasKey(WORKTIMEOUT_REDIS_KEY)) {
            Map<String, Object> map = redisUtil.hmGet(WORKTIMEOUT_REDIS_KEY);
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                String object = entry.getKey();
                if (map.get(object) instanceof String) {
                    ScheduleJobModel scheduleJobModel = JsonUtil.getJsonToBean(String.valueOf(map.get(object)),
                            ScheduleJobModel.class);
                    if (StringUtil.isNotEmpty(scheduleJobModel.getId())) {
                        scheduleJobList.add(scheduleJobModel);
                    } else {
                        redisUtil.hDel(WORKTIMEOUT_REDIS_KEY, object);
                    }
                } else {
                    redisUtil.hDel(WORKTIMEOUT_REDIS_KEY, object);
                }
            }
        }
        return scheduleJobList;
    }
    
}
