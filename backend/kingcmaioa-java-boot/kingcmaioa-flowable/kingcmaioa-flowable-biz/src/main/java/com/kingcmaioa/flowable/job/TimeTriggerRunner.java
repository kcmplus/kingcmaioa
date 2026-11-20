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
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.RedisUtil;
import lombok.RequiredArgsConstructor;
import org.quartz.JobDataMap;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.List;

/**
 * 类的描述
 *
 * @author KINGCMAIOAKINGCMAIOA开发组
 * @version 5.0.x
 * @since 2024/9/20 14:55
 */
@Component
@RequiredArgsConstructor
public class TimeTriggerRunner implements ApplicationRunner {
    
    private final RedisUtil redisUtil;
    
    @Override
    public void run(ApplicationArguments args) throws Exception {
        List<TimeTriggerModel> list = TriggerJobUtil.getList(redisUtil);
        for (TimeTriggerModel model : list) {
            JobDataMap jobDataMap = new JobDataMap();
            jobDataMap.putAll(JsonUtil.entityToMap(model));
            Date startTime = new Date(model.getStartTime());
            Date endTime = null != model.getEndTime() ? new Date(model.getEndTime()) : null;
            boolean isAdd = null == endTime || endTime.getTime() > System.currentTimeMillis();
            if (isAdd) {
                QuartzJobUtil.addJob(model.getId(), model.getCron(), TimeTriggerJob.class, jobDataMap, startTime,
                        endTime);
            } else {
                TriggerJobUtil.removeModel(model, redisUtil);
            }
        }
    }
}
