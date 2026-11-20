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

import org.quartz.CronScheduleBuilder;
import org.quartz.JobBuilder;
import org.quartz.JobDetail;
import org.quartz.Trigger;
import org.quartz.TriggerBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * 类的描述
 *
 * @author KINGCMAIOAKINGCMAIOA开发组
 * @version 5.0.x
 * @since 2024/5/23 18:16
 */
@Configuration
public class FlowJobConfig {
    
    @Bean
    public JobDetail autoAuditDetail() {
        // 必须调用该方法，添加任务
        return JobBuilder.newJob(AutoAuditJob.class).storeDurably().build();
    }
    
    @Bean
    public Trigger autoAuditTrigger() {
        // 任务频率
        CronScheduleBuilder cronScheduleBuilder = CronScheduleBuilder.cronSchedule("0/5 * * * * ?");
        return TriggerBuilder.newTrigger().forJob(autoAuditDetail()).withSchedule(cronScheduleBuilder).build();
    }
    
    @Bean
    public JobDetail autoTransferDetail() {
        // 必须调用该方法，添加任务
        return JobBuilder.newJob(AutoTransferJob.class).storeDurably().build();
    }
    
    @Bean
    public Trigger autoTransferTrigger() {
        // 任务频率
        CronScheduleBuilder cronScheduleBuilder = CronScheduleBuilder.cronSchedule("0/8 * * * * ?");
        return TriggerBuilder.newTrigger().forJob(autoTransferDetail()).withSchedule(cronScheduleBuilder).build();
    }
    
}
