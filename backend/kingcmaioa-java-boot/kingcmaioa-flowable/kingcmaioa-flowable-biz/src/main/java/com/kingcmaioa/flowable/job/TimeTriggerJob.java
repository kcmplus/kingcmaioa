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

import cn.hutool.core.util.ObjectUtil;
import cn.hutool.http.HttpRequest;
import cn.hutool.http.Method;
import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.config.ConfigValueUtil;
import com.kingcmaioa.flowable.model.trigger.TimeTriggerModel;
import com.kingcmaioa.flowable.model.trigger.TriggerModel;
import com.kingcmaioa.util.AuthUtil;
import com.kingcmaioa.util.Constants;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.RedisUtil;
import com.kingcmaioa.util.context.SpringContext;
import org.quartz.JobDataMap;
import org.quartz.JobDetail;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;
import org.springframework.scheduling.quartz.QuartzJobBean;

/**
 * 类的描述
 *
 * @author KINGCMAIOAKINGCMAIOA开发组
 * @version 5.0.x
 * @since 2024/9/20 9:28
 */
//@DisallowConcurrentExecution
public class TimeTriggerJob extends QuartzJobBean {
    
    private static final RedisUtil REDIS_UTIL;
    
    private static final ConfigValueUtil CONFIG_VALUE_UTIL;
    
    static {
        REDIS_UTIL = SpringContext.getBean(RedisUtil.class);
        CONFIG_VALUE_UTIL = SpringContext.getBean(ConfigValueUtil.class);
    }
    
    @Override
    protected void executeInternal(JobExecutionContext context) throws JobExecutionException {
        JobDetail jobDetail = context.getJobDetail();
        String jobName = jobDetail.getKey().getName();
        JobDataMap jobDataMap = jobDetail.getJobDataMap();
        TimeTriggerModel jsonToBean = JsonUtil.getJsonToBean(jobDataMap, TimeTriggerModel.class);
        TimeTriggerModel timeTriggerModel = TriggerJobUtil.getModel(jsonToBean, REDIS_UTIL);
        TimeTriggerModel model = timeTriggerModel == null ? jsonToBean : timeTriggerModel;
        
        UserInfo userInfo = model.getUserInfo();
        
        try {
            long currentTimeMillis = System.currentTimeMillis();
            model.setTime(currentTimeMillis);
            Integer num = model.getNum();
            Integer endTimeType = model.getEndTimeType();
            Integer endLimit = model.getEndLimit();
            int currentNum = num + 1;
            
            boolean isNext = true;
            // 触发次数、指定时间
            if (ObjectUtil.equals(endTimeType, 1)) {
                isNext = currentNum <= endLimit;
            } else if (ObjectUtil.equals(endTimeType, 2)) {
                isNext = currentTimeMillis <= model.getEndTime();
            }
            
            model.setNum(currentNum);
            if (isNext) {
                TriggerJobUtil.insertModel(model, REDIS_UTIL);
                
                String token = AuthUtil.loginTempUser(userInfo.getUserId(), userInfo.getTenantId(), true);
                String url = CONFIG_VALUE_UTIL.getApiDomain() + "/api/workflow/trigger/TimeExecute";
                
                TriggerModel triggerModel = new TriggerModel();
                triggerModel.setUserInfo(userInfo);
                triggerModel.setId(model.getFlowId());
                HttpRequest request = HttpRequest.of(url)
                        .method(Method.POST)
                        .body(JsonUtil.getObjectToString(triggerModel));
                request.header(Constants.AUTHORIZATION, token);
                request.execute().body();
            } else {
                TriggerJobUtil.removeModel(model, REDIS_UTIL);
                QuartzJobUtil.deleteJob(jobName);
            }
        } catch (Exception e) {
            e.getStackTrace();
        }
    }
}
