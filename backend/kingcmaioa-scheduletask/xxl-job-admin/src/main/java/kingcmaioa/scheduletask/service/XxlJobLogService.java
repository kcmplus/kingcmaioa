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
package com.kingcmaioa.scheduletask.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.kingcmaioa.scheduletask.entity.XxlJobLog;
import com.kingcmaioa.scheduletask.model.TaskPage;

import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * xxljoblog
 *
 * @author ：KINGCMAIOA开发平台组
 * @version: V3.1.0
 * @copyright 高玥贸易有限公司
 * @date ：2022/3/29 15:05
 */
public interface XxlJobLogService extends IService<XxlJobLog> {

    /**
     * 分页获取调用日志
     *
     * @param taskId 任务id
     * @param taskPage
     * @return
     */
    List<XxlJobLog> getList(String taskId, TaskPage taskPage);

    /**
     * 通过jobid获取日志总数
     *
     * @param jobId 任务id
     * @return
     */
    Long queryCountByJobId(String jobId);


    // exist jobId not use jobGroup, not exist use jobGroup
    List<XxlJobLog> pageList(int offset,
                                    int pagesize,
                                    String jobGroup,
                                    String jobId,
                                    Date triggerTimeStart,
                                    Date triggerTimeEnd,
                                    int logStatus);

    int pageListCount(int offset,
                             int pagesize,
                             String jobGroup,
                             String jobId,
                             Date triggerTimeStart,
                             Date triggerTimeEnd,
                             int logStatus);

    XxlJobLog load(String id);

    long create(XxlJobLog xxlJobLog);

    int updateTriggerInfo(XxlJobLog xxlJobLog);

    int updateHandleInfo(XxlJobLog xxlJobLog);

    int delete(String jobId);

    Map<String, Object> findLogReport(Date from,
                                             Date to);

    List<String> findClearLogIds(String jobGroup,
                                    String jobId,
                                      Date clearBeforeTime,
                                      int clearBeforeNum,
                                      int pagesize);

    int clearLog(List<String> logIds);

    List<String> findFailJobLogIds(int pagesize);

    int updateAlarmStatus(String logId,
                                 int oldAlarmStatus,
                                 int newAlarmStatus);

    List<String> findLostJobIds(Date losedTime);

    boolean deleteByTaskId(String taskId);

}
