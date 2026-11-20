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

import cn.hutool.core.collection.CollUtil;
import cn.hutool.http.HttpRequest;
import cn.hutool.http.Method;
import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.config.ConfigValueUtil;
import com.kingcmaioa.flowable.model.task.FlowModel;
import com.kingcmaioa.flowable.model.time.FlowTimeModel;
import com.kingcmaioa.flowable.util.TimeUtil;
import com.kingcmaioa.util.AuthUtil;
import com.kingcmaioa.util.Constants;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.RedisUtil;
import com.kingcmaioa.util.context.SpringContext;
import lombok.extern.slf4j.Slf4j;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;
import org.springframework.scheduling.quartz.QuartzJobBean;

import java.util.List;

/**
 * 类的描述
 *
 * @author KINGCMAIOAKINGCMAIOA开发组
 * @version 5.0.x
 * @since 2024/12/10 9:17
 */
@Slf4j
public class AutoTransferJob extends QuartzJobBean {
    
    private static final RedisUtil REDIS_UTIL;
    
    private static final ConfigValueUtil CONFIG_VALUE_UTIL;
    
    static {
        REDIS_UTIL = SpringContext.getBean(RedisUtil.class);
        CONFIG_VALUE_UTIL = SpringContext.getBean(ConfigValueUtil.class);
    }
    
    @Override
    protected void executeInternal(JobExecutionContext context) throws JobExecutionException {
        List<FlowTimeModel> list = FlowJobUtil.getTransfer(REDIS_UTIL);
        if (CollUtil.isNotEmpty(list)) {
            for (FlowTimeModel timeModel : list) {
                try {
                    FlowModel flowModel = timeModel.getFlowModel();
                    UserInfo info = flowModel.getUserInfo();
                    String token = AuthUtil.loginTempUser(info.getUserId(), info.getTenantId(), true);
                    String url = CONFIG_VALUE_UTIL.getApiDomain() + "/api/workflow/Auto/AutoTransfer";
                    HttpRequest request = HttpRequest.of(url)
                            .method(Method.POST)
                            .body(JsonUtil.getObjectToString(timeModel));
                    request.header(Constants.AUTHORIZATION, token);
                    request.execute().body();
                } catch (Exception e) {
                    e.getStackTrace();
                    this.delete(timeModel);
                } finally {
                    FlowJobUtil.removeTransfer(timeModel, REDIS_UTIL);
                }
            }
        }
    }
    
    private void delete(FlowTimeModel timeModel) {
        TimeUtil.deleteJob(timeModel.getId());
        FlowJobUtil.remove(timeModel, REDIS_UTIL);
    }
}
