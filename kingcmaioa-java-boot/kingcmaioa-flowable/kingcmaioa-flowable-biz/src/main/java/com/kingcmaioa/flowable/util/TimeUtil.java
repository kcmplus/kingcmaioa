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

import cn.hutool.core.date.DateUtil;
import com.kingcmaioa.flowable.entity.OperatorEntity;
import com.kingcmaioa.flowable.entity.TaskEntity;
import com.kingcmaioa.flowable.enums.ConfigEnum;
import com.kingcmaioa.flowable.enums.NodeEnum;
import com.kingcmaioa.flowable.enums.NodeLimitEnum;
import com.kingcmaioa.flowable.job.FlowJobUtil;
import com.kingcmaioa.flowable.job.FlowTime;
import com.kingcmaioa.flowable.model.task.FlowModel;
import com.kingcmaioa.flowable.model.templatenode.nodejson.NodeModel;
import com.kingcmaioa.flowable.model.templatenode.nodejson.TimeConfig;
import com.kingcmaioa.flowable.model.time.FlowTimeModel;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.RedisUtil;
import org.quartz.CalendarIntervalScheduleBuilder;
import org.quartz.Job;
import org.quartz.JobBuilder;
import org.quartz.JobDataMap;
import org.quartz.JobDetail;
import org.quartz.JobKey;
import org.quartz.Scheduler;
import org.quartz.SchedulerException;
import org.quartz.SchedulerFactory;
import org.quartz.Trigger;
import org.quartz.TriggerBuilder;
import org.quartz.TriggerKey;
import org.quartz.impl.StdSchedulerFactory;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * @author ：KINGCMAIOA开发平台组
 * @version: V3.1.0
 * @copyright 高玥贸易有限公司
 * @date ：2024/5/22 下午7:22
 */
public class TimeUtil {
    
    private static final boolean TEST = false;
    
    private static final SchedulerFactory STD_SCHEDULER_FACTORY = new StdSchedulerFactory();
    
    TimeUtil() {
    
    }
    
    public static void addJob(String jobName, Integer time, Class<? extends Job> jobClass, JobDataMap jobDataMap,
            Date startDate, Date endDate) {
        if (jobDataMap == null) {
            jobDataMap = new JobDataMap();
        }
        JobDetail jobDetail = JobBuilder.newJob(jobClass).withIdentity(jobName).setJobData(jobDataMap).build();
        Trigger trigger = TriggerBuilder.newTrigger()
                .forJob(jobDetail)
                .withIdentity(jobName)
                .withSchedule(CalendarIntervalScheduleBuilder.calendarIntervalSchedule()
                        .withIntervalInMinutes(TEST ? time : time * 60))
                .startAt(startDate == null ? new Date() : startDate)
                .endAt(endDate)
                .build();
        try {
            //获取实例化的 Scheduler。
            Scheduler scheduler = getScheduler();
            if (scheduler != null) {
                //将任务及其触发器放入调度器
                scheduler.scheduleJob(jobDetail, trigger);
                //调度器开始调度任务
                if (!scheduler.isShutdown()) {
                    scheduler.start();
                }
            }
        } catch (SchedulerException e) {
            e.getStackTrace();
        }
    }
    
    private static Scheduler getScheduler() {
        try {
            return STD_SCHEDULER_FACTORY.getScheduler();
        } catch (SchedulerException e) {
            e.getStackTrace();
        }
        return null;
    }
    
    public static void deleteJob(String jobName) {
        try {
            TriggerKey triggerKey = TriggerKey.triggerKey(jobName);
            Scheduler scheduler = getScheduler();
            if (scheduler != null) {
                scheduler.pauseTrigger(triggerKey);
                scheduler.unscheduleJob(triggerKey);
                scheduler.deleteJob(JobKey.jobKey(jobName));
            }
        } catch (SchedulerException e) {
            e.getStackTrace();
        }
    }
    
    public static void timeModel(List<OperatorEntity> operatorList, FlowModel flowModel, RedisUtil redisUtil) {
        FlowModel model = new FlowModel();
        model.setUserInfo(flowModel.getUserInfo());
        model.setNodeEntityList(flowModel.getNodeEntityList());
        model.setNodes(flowModel.getNodes());
        model.setDeploymentId(flowModel.getDeploymentId());
        model.setTaskEntity(flowModel.getTaskEntity());
        model.setFormData(flowModel.getFormData());
        List<FlowTimeModel> timeList = new ArrayList<>();
        TaskEntity task = flowModel.getTaskEntity();
        Map<String, NodeModel> nodes = flowModel.getNodes();
        Map<String, Object> formData = flowModel.getFormData();
        Map<String, List<OperatorEntity>> map = operatorList.stream()
                .collect(Collectors.groupingBy(OperatorEntity::getNodeCode));
        for (Map.Entry<String, List<OperatorEntity>> object : map.entrySet()) {
            String key = object.getKey();
            model.setNodeCode(key);
            NodeModel nodeModel = new NodeModel();
            NodeModel childNode = nodes.get(key);
            NodeModel startNode = nodes.values()
                    .stream()
                    .filter(e -> e.getType().equals(NodeEnum.START.getType()))
                    .findFirst()
                    .orElse(new NodeModel());
            List<OperatorEntity> operatorEntities = map.get(key);
            for (OperatorEntity entity : operatorEntities) {
                TimeConfig limit = childNode.getTimeLimitConfig();
                if (Objects.equals(ConfigEnum.START.getType(), limit.getOn())) {
                    limit = startNode.getTimeLimitConfig();
                }
                nodeModel.setTimeLimitConfig(limit);
                boolean isOn = !Objects.equals(ConfigEnum.NONE.getType(), limit.getOn());
                if (isOn) {
                    TimeConfig notice = childNode.getNoticeConfig();
                    FlowTimeModel noticeModel = new FlowTimeModel();
                    noticeModel.setOperatorIdList(
                            operatorEntities.stream().map(OperatorEntity::getId).collect(Collectors.toList()));
                    noticeModel.setOperatorId(entity.getId());
                    noticeModel.setTaskId(entity.getTaskId());
                    noticeModel.setFlowModel(model);
                    if (Objects.equals(ConfigEnum.START.getType(), notice.getOn())) {
                        notice = startNode.getNoticeConfig();
                    }
                    noticeModel.setOn(!Objects.equals(ConfigEnum.NONE.getType(), notice.getOn()));
                    nodeModel.setNoticeConfig(notice);
                    FlowTimeModel overModel = new FlowTimeModel();
                    overModel.setOperatorIdList(
                            operatorEntities.stream().map(OperatorEntity::getId).collect(Collectors.toList()));
                    overModel.setOperatorId(entity.getId());
                    overModel.setTaskId(entity.getTaskId());
                    overModel.setFlowModel(model);
                    
                    TimeConfig overTime = childNode.getOverTimeConfig();
                    if (Objects.equals(ConfigEnum.START.getType(), overTime.getOn())) {
                        overTime = startNode.getOverTimeConfig();
                    }
                    overModel.setOn(!Objects.equals(ConfigEnum.NONE.getType(), overTime.getOn()));
                    nodeModel.setOverTimeConfig(overTime);
                    Date date = null;
                    if (Objects.equals(NodeLimitEnum.RECEIVE_TIME.getCode(), limit.getNodeLimit())) {
                        date = entity.getCreatorTime();
                    } else if (Objects.equals(NodeLimitEnum.START_TIME.getCode(), limit.getNodeLimit())) {
                        date = task.getStartTime();
                    } else if (Objects.equals(NodeLimitEnum.FORM_TIME.getCode(), limit.getNodeLimit())) {
                        Object data = formData.get(limit.getFormField());
                        try {
                            date = new Date((Long) data);
                        } catch (Exception e) {
                            try {
                                date = DateUtil.parse(String.valueOf(data));
                            } catch (Exception ex) {
                                ex.getStackTrace();
                            }
                        }
                    }
                    if (date == null) {
                        continue;
                    }
                    noticeModel.setStartDate(
                            DateUtil.offsetMinute(date, TEST ? notice.getFirstOver() : notice.getFirstOver() * 60));
                    noticeModel.setEndDate(DateUtil.offsetSecond(
                            DateUtil.offsetMinute(date, TEST ? limit.getDuringDeal() : limit.getDuringDeal() * 60), 1));
                    noticeModel.setChildNode(nodeModel);
                    noticeModel.setDuring(notice.getOverTimeDuring());
                    timeList.add(noticeModel);
                    
                    overModel.setStartDate(DateUtil.offsetMinute(noticeModel.getEndDate(),
                            TEST ? overTime.getFirstOver() : overTime.getFirstOver() * 60));
                    overModel.setEndDate(null);
                    overModel.setChildNode(nodeModel);
                    overModel.setOverTime(true);
                    overModel.setDuring(overTime.getOverTimeDuring());
                    timeList.add(overModel);
                }
            }
        }
        
        for (FlowTimeModel timeModel : timeList) {
            Date date = new Date();
            if (timeModel.getEndDate() != null && timeModel.getEndDate().getTime() < date.getTime()) {
                continue;
            }
            if (Boolean.TRUE.equals(timeModel.getOn())) {
                String uuid = RandomUtil.uuId();
                timeModel.setId(uuid);
                JobDataMap jobDataMap = new JobDataMap();
                jobDataMap.putAll(JsonUtil.entityToMap(timeModel));
                FlowJobUtil.insertModel(timeModel, redisUtil);
                TimeUtil.addJob(uuid, timeModel.getDuring(), FlowTime.class, jobDataMap, timeModel.getStartDate(),
                        timeModel.getEndDate());
            }
        }
    }
    
}
