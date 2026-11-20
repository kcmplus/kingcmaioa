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
import com.xxl.job.admin.dao.XxlJobLogDao;
import com.xxl.job.core.util.DateUtil;
import com.kingcmaioa.scheduletask.entity.XxlJobLog;
import com.kingcmaioa.scheduletask.model.TaskPage;
import com.kingcmaioa.scheduletask.service.XxlJobLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.jdbc.DataSourceProperties;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * XxJobLogServiceImpl
 *
 * @author ：KINGCMAIOA开发平台组
 * @version: V3.1.0
 * @copyright 高玥贸易有限公司
 * @date ：2022/3/29 15:06
 */
@Service
public class XxlJobLogServiceImpl extends ServiceImpl<XxlJobLogDao, XxlJobLog> implements XxlJobLogService {

    @Autowired
    private DataSourceProperties basicProperties;

    @Override
    public List<XxlJobLog> getList(String taskId, TaskPage taskPage) {
        QueryWrapper<XxlJobLog> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(XxlJobLog::getJobId, taskId);
        //日期范围
        if (taskPage.getStartTime() != null && taskPage.getEndTime() != null) {
            queryWrapper.lambda().between(XxlJobLog::getTriggerTime, new Date(taskPage.getStartTime()), new Date(taskPage.getEndTime()));
        }
        if (taskPage.getRunResult() != null) {
            if (taskPage.getRunResult() == 1) {
                queryWrapper.lambda().ne(XxlJobLog::getHandleCode, 200);
            } else {
                queryWrapper.lambda().eq(XxlJobLog::getHandleCode, 200);
            }
        }
        queryWrapper.lambda().orderByDesc(XxlJobLog::getTriggerTime);
        queryWrapper.select(XxlJobLog.class, t -> !"executor_param".equals(t.getColumn()));
        Page page = new Page(taskPage.getCurrentPage(), taskPage.getPageSize());
        IPage<XxlJobLog> iPage = this.page(page, queryWrapper);
        return taskPage.setData(iPage.getRecords(), page.getTotal());
    }

    @Override
    public Long queryCountByJobId(String jobId) {
        QueryWrapper<XxlJobLog> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(XxlJobLog::getJobId, jobId);
        return this.count(queryWrapper);
    }

    @Override
    public List<XxlJobLog> pageList(int offset, int pagesize, String jobGroup, String jobId, Date triggerTimeStart, Date triggerTimeEnd, int logStatus) {
        QueryWrapper<XxlJobLog> queryWrapper = new QueryWrapper<>();
        if (StringUtils.hasLength(jobGroup) && !jobGroup.equals("0")) {
            queryWrapper.lambda().eq(XxlJobLog::getJobGroup, jobGroup);
        }
        if (StringUtils.hasLength(jobId) && !jobId.equals("0")) {
            queryWrapper.lambda().eq(XxlJobLog::getJobId, jobId);
        }
        if (triggerTimeStart != null) {
            queryWrapper.lambda().ge(XxlJobLog::getTriggerTime, triggerTimeStart);
        }
        if (triggerTimeEnd != null) {
            queryWrapper.lambda().le(XxlJobLog::getTriggerTime, triggerTimeEnd);
        }
        if (logStatus == 1) {
            queryWrapper.lambda().eq(XxlJobLog::getHandleCode, 200);
        } else if (logStatus == 2) {
            queryWrapper.lambda().and(t -> t.notIn(XxlJobLog::getTriggerCode, 0, 200).or().notIn(XxlJobLog::getHandleCode, 0, 200));
        } else if (logStatus == 3) {
            queryWrapper.lambda().eq(XxlJobLog::getTriggerCode, 200).eq(XxlJobLog::getHandleCode, 200);
        }
        queryWrapper.lambda().orderByDesc(XxlJobLog::getTriggerTime);
        Page<XxlJobLog> page = new Page<>(offset/pagesize + 1, pagesize);
        IPage<XxlJobLog> iPage = this.page(page, queryWrapper);
        return iPage.getRecords();
    }

    @Override
    public int pageListCount(int offset, int pagesize, String jobGroup, String jobId, Date triggerTimeStart, Date triggerTimeEnd, int logStatus) {
        QueryWrapper<XxlJobLog> queryWrapper = new QueryWrapper<>();
        if (StringUtils.hasLength(jobGroup) && !jobGroup.equals("0")) {
            queryWrapper.lambda().eq(XxlJobLog::getJobGroup, jobGroup);
        }
        if (StringUtils.hasLength(jobId) && !jobId.equals("0")) {
            queryWrapper.lambda().eq(XxlJobLog::getJobId, jobId);
        }
        if (triggerTimeStart != null) {
            queryWrapper.lambda().ge(XxlJobLog::getTriggerTime, triggerTimeStart);
        }
        if (triggerTimeEnd != null) {
            queryWrapper.lambda().le(XxlJobLog::getTriggerTime, triggerTimeEnd);
        }
        if (logStatus == 1) {
            queryWrapper.lambda().eq(XxlJobLog::getHandleCode, 200);
        } else if (logStatus == 2) {
            queryWrapper.lambda().and(t -> t.notIn(XxlJobLog::getTriggerCode, 0, 200).or().notIn(XxlJobLog::getHandleCode, 0, 200));
        } else if (logStatus == 3) {
            queryWrapper.lambda().eq(XxlJobLog::getTriggerCode, 200).eq(XxlJobLog::getHandleCode, 200);
        }
        queryWrapper.lambda().orderByDesc(XxlJobLog::getTriggerTime);
        Page<XxlJobLog> page = new Page<>(offset/pagesize + 1, pagesize);
        IPage<XxlJobLog> iPage = this.page(page, queryWrapper);
        return (int) iPage.getTotal();
    }

    @Override
    public XxlJobLog load(String id) {
        QueryWrapper<XxlJobLog> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(XxlJobLog::getId, id);
        return this.getOne(queryWrapper);
    }

    @Override
    public long create(XxlJobLog xxlJobLog) {
        return this.save(xxlJobLog) ? 1 : 0;
    }

    @Override
    public int updateTriggerInfo(XxlJobLog xxlJobLog) {
        return this.updateById(xxlJobLog) ? 1 : 0;
    }

    @Override
    public int updateHandleInfo(XxlJobLog xxlJobLog) {
        UpdateWrapper<XxlJobLog> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(XxlJobLog::getId, xxlJobLog.getId());
        updateWrapper.lambda().set(XxlJobLog::getHandleTime, xxlJobLog.getHandleTime());
        updateWrapper.lambda().set(XxlJobLog::getHandleCode, xxlJobLog.getHandleCode());
        updateWrapper.lambda().set(XxlJobLog::getHandleMsg, xxlJobLog.getHandleMsg());
        return this.update(updateWrapper) ? 1 : 0;
    }

    @Override
    public int delete(String jobId) {
        return this.removeById(jobId) ? 1 : 0;
    }

    @Override
    public Map<String, Object> findLogReport(Date from, Date to) {
        String url = null;
        try {
            url = basicProperties.getUrl();
        } catch (Exception e) {
            log.error("获取连接连接失败：" + e.getMessage());
        }
        String dbType = getDbType(url);
        if(dbType.equals("Oracle")){
            SimpleDateFormat fmt = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            return this.baseMapper.oracleFindLogReport(fmt.format(from), fmt.format(to), dbType);
        }
        return this.baseMapper.findLogReport(from, to, dbType);
    }

    /**
     * 得到当前库类型
     * @param url
     * @return
     */
    private static String getDbType(String url) {
        if (url == null) {
            return "";
        }
        if (url.contains("mysql")) {
            return "MySQL";
        } else if (url.contains("sqlserver")) {
            return "SQLServer";
        } else if (url.contains("oracle")) {
            return "Oracle";
        } else if (url.contains("dm")) {
            return "DM8";
        } else if (url.contains("kingbase8")) {
            return "KingbaseES";
        } else if (url.contains("postgresql")) {
            return "PostgreSQL";
        }
        return "";
    }

    @Override
    public List<String> findClearLogIds(String jobGroup, String jobId, Date clearBeforeTime, int clearBeforeNum, int pagesize) {
        QueryWrapper<XxlJobLog> queryWrapper = new QueryWrapper<>();
        if (StringUtils.hasLength(jobGroup) && !jobGroup.equals("0")) {
            queryWrapper.lambda().eq(XxlJobLog::getJobGroup, jobGroup);
        }
        if (StringUtils.hasLength(jobId) && !jobId.equals("0")) {
            queryWrapper.lambda().eq(XxlJobLog::getJobId, jobId);
        }
        if (clearBeforeTime != null) {
            queryWrapper.lambda().le(XxlJobLog::getTriggerTime, clearBeforeTime);
        }
        if (clearBeforeNum > 0) {
            // 子查询内容转换
            QueryWrapper<XxlJobLog> queryWrapper1 = new QueryWrapper<>();
            if (StringUtils.hasLength(jobGroup) && !jobGroup.equals("0")) {
                queryWrapper.lambda().eq(XxlJobLog::getJobGroup, jobGroup);
            }
            if (StringUtils.hasLength(jobId) && !jobId.equals("0")) {
                queryWrapper.lambda().eq(XxlJobLog::getId, jobId);
            }
            queryWrapper1.lambda().orderByDesc(XxlJobLog::getTriggerTime);
            Page<XxlJobLog> page = new Page<>(0, clearBeforeNum);
            IPage<XxlJobLog> iPage = this.page(page, queryWrapper1);
            List<String> collect = iPage.getRecords().stream().map(XxlJobLog::getId).collect(Collectors.toList());
            queryWrapper.lambda().notIn(XxlJobLog::getJobId, collect);
        }
        queryWrapper.lambda().orderByDesc(XxlJobLog::getTriggerTime);
        Page<XxlJobLog> page = new Page<>(0, pagesize);
        IPage<XxlJobLog> iPage = this.page(page, queryWrapper);
        return iPage.getRecords().stream().map(XxlJobLog::getId).collect(Collectors.toList());
    }

    @Override
    public int clearLog(List<String> logIds) {
        if (logIds.size() > 0) {
            QueryWrapper<XxlJobLog> queryWrapper = new QueryWrapper<>();
            queryWrapper.lambda().in(XxlJobLog::getId, logIds);
            return this.remove(queryWrapper) ? 1 : 0;
        }
        return 0;
    }

    @Override
    public List<String> findFailJobLogIds(int pagesize) {
        QueryWrapper<XxlJobLog> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(XxlJobLog::getAlarmStatus, 0);
        queryWrapper.lambda().orderByDesc(XxlJobLog::getJobId);
        queryWrapper.lambda().and(t->
                t.in(XxlJobLog::getTriggerCode, 201, 50000).and(tt -> tt.ne(XxlJobLog::getHandleCode, 0))
                        .or().ne(XxlJobLog::getHandleCode, 200)
        );
        Page<XxlJobLog> page = new Page<>(0, pagesize);
        IPage<XxlJobLog> iPage = this.page(page, queryWrapper);
        return iPage.getRecords().stream().map(XxlJobLog::getId).collect(Collectors.toList());
    }

    @Override
    public int updateAlarmStatus(String logId, int oldAlarmStatus, int newAlarmStatus) {
        UpdateWrapper<XxlJobLog> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(XxlJobLog::getId, logId).eq(XxlJobLog::getAlarmStatus, oldAlarmStatus);
        updateWrapper.lambda().set(XxlJobLog::getAlarmStatus, newAlarmStatus);
        return this.update(updateWrapper) ? 1 : 0;
    }

    @Override
    public List<String> findLostJobIds(Date losedTime) {
        String url = null;
        try {
            url = basicProperties.getUrl();
        } catch (Exception e) {
            log.error("获取连接连接失败：" + e.getMessage());
        }
        String dbType = getDbType(url);
        return this.baseMapper.findLostJobIds(DateUtil.formatDateTime(losedTime), dbType);
    }

    @Override
    public boolean deleteByTaskId(String taskId) {
        QueryWrapper<XxlJobLog> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(XxlJobLog::getId, taskId);
        return this.remove(queryWrapper);
    }

}
