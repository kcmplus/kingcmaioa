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
package com.kingcmaioa.scheduletask.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xxl.job.admin.dao.XxlJobInfoDao;
import com.kingcmaioa.scheduletask.entity.XxlJobInfo;
import com.kingcmaioa.scheduletask.service.XxlJobInfoService;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;

@Service
public class XxlJobInfoServiceImpl extends ServiceImpl<XxlJobInfoDao, XxlJobInfo> implements XxlJobInfoService {

    @Override
    public List<XxlJobInfo> pageList(int offset, int pagesize, String jobGroup, int triggerStatus, String jobDesc, String executorHandler, String author) {
        QueryWrapper<XxlJobInfo> queryWrapper = new QueryWrapper<>();
        if (StringUtils.hasLength(jobGroup) && !"0".equals(jobGroup)) {
            queryWrapper.lambda().eq(XxlJobInfo::getJobGroup, jobGroup);
        }
        if (triggerStatus >= 0) {
            queryWrapper.lambda().eq(XxlJobInfo::getTriggerStatus, triggerStatus);
        }
        if (StringUtils.hasLength(jobDesc)) {
            queryWrapper.lambda().like(XxlJobInfo::getJobDesc, jobDesc);
        }
        if (StringUtils.hasLength(executorHandler)) {
            queryWrapper.lambda().like(XxlJobInfo::getExecutorHandler, executorHandler);
        }
        if (StringUtils.hasLength(author)) {
            queryWrapper.lambda().like(XxlJobInfo::getAuthor, author);
        }
        queryWrapper.lambda().orderByDesc(XxlJobInfo::getId);
        Page<XxlJobInfo> page = new Page<>(offset/pagesize + 1, pagesize);
        IPage<XxlJobInfo> iPage = this.page(page, queryWrapper);
        return iPage.getRecords();
    }

    @Override
    public long pageListCount(int offset, int pagesize, String jobGroup, int triggerStatus, String jobDesc, String executorHandler, String author) {
        QueryWrapper<XxlJobInfo> queryWrapper = new QueryWrapper<>();
        if (StringUtils.hasLength(jobGroup) && !"0".equals(jobGroup)) {
            queryWrapper.lambda().eq(XxlJobInfo::getJobGroup, jobGroup);
        }
        if (triggerStatus >= 0) {
            queryWrapper.lambda().eq(XxlJobInfo::getTriggerStatus, triggerStatus);
        }
        if (StringUtils.hasLength(jobDesc)) {
            queryWrapper.lambda().like(XxlJobInfo::getJobDesc, jobDesc);
        }
        if (StringUtils.hasLength(executorHandler)) {
            queryWrapper.lambda().like(XxlJobInfo::getExecutorHandler, executorHandler);
        }
        if (StringUtils.hasLength(author)) {
            queryWrapper.lambda().like(XxlJobInfo::getAuthor, author);
        }
        return this.count(queryWrapper);
    }

    @Override
    public int create(XxlJobInfo info) {
        return this.save(info) ? 1 : 0;
    }

    @Override
    public XxlJobInfo loadById(String id) {
        QueryWrapper<XxlJobInfo> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(XxlJobInfo::getId, id);
        return this.getOne(queryWrapper);
    }

    @Override
    public int update(XxlJobInfo xxlJobInfo) {
        return this.updateById(xxlJobInfo) ? 1 : 0;
    }

    @Override
    public int delete(String id) {
        return this.removeById(id) ? 1 : 0;
    }

    @Override
    public List<XxlJobInfo> getJobsByGroup(String jobGroup) {
        QueryWrapper<XxlJobInfo> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(XxlJobInfo::getJobGroup, jobGroup);
        return this.list(queryWrapper);
    }

    @Override
    public int findAllCount() {
        return this.list().size();
    }

    @Override
    public List<XxlJobInfo> scheduleJobQuery(long maxNextTime, int pagesize) {
        QueryWrapper<XxlJobInfo> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(XxlJobInfo::getTriggerStatus, 1);
        queryWrapper.lambda().le(XxlJobInfo::getTriggerNextTime, maxNextTime);
        queryWrapper.lambda().orderByAsc(XxlJobInfo::getId);
        return this.list(queryWrapper);
    }

    @Override
    public int scheduleUpdate(XxlJobInfo xxlJobInfo) {
        UpdateWrapper<XxlJobInfo> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(XxlJobInfo::getId, xxlJobInfo.getId());
        updateWrapper.lambda().eq(XxlJobInfo::getTriggerStatus, 1);
        updateWrapper.lambda().set(XxlJobInfo::getTriggerLastTime, xxlJobInfo.getTriggerLastTime());
        updateWrapper.lambda().set(XxlJobInfo::getTriggerNextTime, xxlJobInfo.getTriggerNextTime());
        if(xxlJobInfo.getTriggerStatus() >= 0) {
            updateWrapper.lambda().set(XxlJobInfo::getTriggerStatus, xxlJobInfo.getTriggerStatus());
        }
        return this.update(updateWrapper) ? 1 : 0;
    }

    @Override
    public XxlJobInfo queryByTaskId(String taskId) {
        QueryWrapper<XxlJobInfo> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(XxlJobInfo::getTaskId, taskId);
        return this.getOne(queryWrapper);
    }

    @Override
    public boolean deleteByTaskId(String taskId) {
        QueryWrapper<XxlJobInfo> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(XxlJobInfo::getTaskId, taskId);
        return this.remove(queryWrapper);
    }

}
