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
import com.kingcmaioa.scheduletask.entity.XxlJobInfo;

import java.util.List;

public interface XxlJobInfoService extends IService<XxlJobInfo> {

    List<XxlJobInfo> pageList(int offset,
                              int pagesize,
                              String jobGroup,
                              int triggerStatus,
                              String jobDesc,
                              String executorHandler,
                              String author);

    long pageListCount(int offset,
                             int pagesize,
                             String jobGroup,
                             int triggerStatus,
                             String jobDesc,
                             String executorHandler,
                             String author);

    int create(XxlJobInfo info);

    XxlJobInfo loadById(String id);

    int update(XxlJobInfo xxlJobInfo);

    int delete(String id);

    List<XxlJobInfo> getJobsByGroup(String jobGroup);

    int findAllCount();

    List<XxlJobInfo> scheduleJobQuery(long maxNextTime, int pagesize );

    int scheduleUpdate(XxlJobInfo xxlJobInfo);

    /**
     * 通过taskId获取任务信息
     *
     * @param taskId
     * @return
     */
    XxlJobInfo queryByTaskId(String taskId);

    /**
     * 通过taskId删除任务
     *
     * @param taskId
     * @return
     */
    boolean deleteByTaskId(String taskId);

}
