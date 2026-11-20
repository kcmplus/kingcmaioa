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
package com.kingcmaioa.message.util;

import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.message.entity.NoticeEntity;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.context.SpringContext;
import lombok.extern.slf4j.Slf4j;
import org.quartz.DisallowConcurrentExecution;
import org.quartz.JobDataMap;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;
import org.springframework.scheduling.quartz.QuartzJobBean;
import org.springframework.stereotype.Component;

import java.util.List;

@Slf4j
@DisallowConcurrentExecution
@Component
public class NoticeSendJob extends QuartzJobBean {
    
    private final SendFlowMsgUtil sendFlowMsgUtil = SpringContext.getBean(SendFlowMsgUtil.class);
    
    @Override
    protected void executeInternal(JobExecutionContext context) throws JobExecutionException {
        log.info("开始执行定时任务{}", context.getJobDetail().getKey());
        JobDataMap jobDataMap = context.getJobDetail().getJobDataMap();
        String notice = jobDataMap.getString("notice");
        NoticeEntity noticeEntity = JsonUtil.getJsonToBean(notice, NoticeEntity.class);
        String toUserIdList = jobDataMap.getString("toUserIdList");
        List<String> list = JsonUtil.getJsonToList(toUserIdList, String.class);
        String info = jobDataMap.getString("userInfo");
        UserInfo userInfo = JsonUtil.getJsonToBean(info, UserInfo.class);
        sendFlowMsgUtil.executeBatch(list, noticeEntity, userInfo, true);
        log.info("执行成功");
    }
}
