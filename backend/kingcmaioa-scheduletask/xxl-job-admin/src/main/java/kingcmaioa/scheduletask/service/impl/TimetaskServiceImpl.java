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

import cn.hutool.json.JSONUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.IdWorker;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xxl.job.admin.core.conf.XxlJobAdminConfig;
import com.xxl.job.admin.core.route.ExecutorRouteStrategyEnum;
import com.xxl.job.admin.service.XxlJobService;
import com.kingcmaioa.base.Pagination;
import com.kingcmaioa.scheduletask.entity.HandlerNameEntity;
import com.kingcmaioa.scheduletask.entity.TimeTaskEntity;
import com.kingcmaioa.scheduletask.entity.XxlJobGroup;
import com.kingcmaioa.scheduletask.entity.XxlJobInfo;
import com.kingcmaioa.scheduletask.mapper.TimeTaskMapper;
import com.kingcmaioa.scheduletask.model.ContentNewModel;
import com.kingcmaioa.scheduletask.service.HandlerNameService;
import com.kingcmaioa.scheduletask.service.TimetaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.Assert;
import org.springframework.util.StringUtils;

import java.util.Date;
import java.util.List;
import java.util.Objects;

/**
 * 定时任务
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2023/09/27
 */
@Service
public class TimetaskServiceImpl extends ServiceImpl<TimeTaskMapper, TimeTaskEntity> implements TimetaskService {

    @Autowired
    private HandlerNameService handlerNameService;
    @Autowired
    private XxlJobService xxlJobService;

    @Override
    public List<TimeTaskEntity> getList(Pagination pagination) {
        QueryWrapper<TimeTaskEntity> queryWrapper = new QueryWrapper<>();
        if (pagination.getKeyword() != null) {
            queryWrapper.lambda().and(
                    t -> t.like(TimeTaskEntity::getEnCode, pagination.getKeyword())
                            .or().like(TimeTaskEntity::getFullName, pagination.getKeyword())
            );
        }
        // 验证是否为多租户
        if (StringUtils.hasLength(pagination.getTenantId())) {
            queryWrapper.lambda().eq(TimeTaskEntity::getTenantId, pagination.getTenantId());
        }
        //排序
        queryWrapper.lambda().orderByAsc(TimeTaskEntity::getSortCode).orderByDesc(TimeTaskEntity::getCreatorTime);
        Page page = new Page(pagination.getCurrentPage(), pagination.getPageSize());
        IPage<TimeTaskEntity> iPage = this.page(page, queryWrapper);
        return pagination.setData(iPage.getRecords(), page.getTotal());
    }

    @Override
    public TimeTaskEntity getInfo(String id, String tenantId) {
        QueryWrapper<TimeTaskEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(TimeTaskEntity::getId, id);
        // 验证是否为多租户
        if (StringUtils.hasLength(tenantId)) {
            queryWrapper.lambda().eq(TimeTaskEntity::getTenantId, tenantId);
        }
        return this.getOne(queryWrapper);
    }

    @Override
    public boolean isExistByFullName(String fullName, String id) {
        QueryWrapper<TimeTaskEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(TimeTaskEntity::getFullName, fullName);
        if (StringUtils.hasLength(id)) {
            queryWrapper.lambda().ne(TimeTaskEntity::getId, id);
        }
        return this.count(queryWrapper) > 0 ? true : false;
    }

    @Override
    public boolean isExistByEnCode(String enCode, String id) {
        QueryWrapper<TimeTaskEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(TimeTaskEntity::getEnCode, enCode);
        if (StringUtils.hasLength(id)) {
            queryWrapper.lambda().ne(TimeTaskEntity::getId, id);
        }
        return this.count(queryWrapper) > 0 ? true : false;
    }

    @Override
    public boolean create(TimeTaskEntity entity) {
        ContentNewModel model = JSONUtil.toBean(entity.getExecuteContent(), ContentNewModel.class);
        // 添加时间
        Date date = new Date();
        entity.setCreatorTime(date);
        if(!StringUtils.hasLength(entity.getId())){
            entity.setId(IdWorker.getIdStr());
        }
        // 设置任务用户
        model.setUserId(entity.getCreatorUserId());
        model.setTenantId(entity.getTenantId());
        entity.setExecuteContent(JSONUtil.toJsonStr(model));
        // 将任务添加到info表中
        // 构造模型
        XxlJobInfo xxlJobInfo = buildModel(entity, model, new XxlJobInfo());
        // 保存到kingcmaioa的表中
        this.save(entity);
        XxlJobAdminConfig.getAdminConfig().getXxlJobInfoService().create(xxlJobInfo);
        // 启用状态开始调度
        if(Objects.equals(xxlJobInfo.getTriggerStatus(), 1)) {
            xxlJobService.start(xxlJobInfo.getId());
        }
        return true;
    }

    @Override
    public boolean update(TimeTaskEntity entity) {
        ContentNewModel model = JSONUtil.toBean(entity.getExecuteContent(), ContentNewModel.class);
        entity.setLastModifyTime(new Date());
        // 修改任务
        // 通过任务id得到任务
        XxlJobInfo jobInfo = XxlJobAdminConfig.getAdminConfig().getXxlJobInfoService().queryByTaskId(entity.getId());
        if (jobInfo == null) {
            jobInfo = new XxlJobInfo();
        }
        // 设置任务用户
        model.setUserId(entity.getLastModifyUserId());
        model.setTenantId(entity.getTenantId());
        entity.setExecuteContent(JSONUtil.toJsonStr(model));
        // 构造模型
        XxlJobInfo xxlJobInfo = buildModel(entity, model, jobInfo);
        XxlJobAdminConfig.getAdminConfig().getXxlJobInfoService().update(xxlJobInfo);
        
        if(Objects.equals(xxlJobInfo.getTriggerStatus(), 1)) {
            xxlJobService.start(xxlJobInfo.getId());
        }
        // return修改结果
        return this.updateById(entity);
    }

    @Override
    public void delete(TimeTaskEntity entity) {
        this.removeById(entity.getId());
        // 删除任务
        XxlJobAdminConfig.getAdminConfig().getXxlJobInfoService().deleteByTaskId(entity.getId());

        XxlJobAdminConfig.getAdminConfig().getXxlJobLogService().deleteByTaskId(entity.getId());
    }

    @Override
    public void updateTask(String taskId, TimeTaskEntity entity) {
        entity.setId(taskId);
        this.updateById(entity);
    }

    /**
     * 构造任务并启动
     *
     * @param entity
     * @param model
     */
    private XxlJobInfo buildModel(TimeTaskEntity entity, ContentNewModel model, XxlJobInfo xxlJobInfo) {
        String groupId = "8";
        String executorHandler = "defaultHandler";
        if(Objects.equals(entity.getExecuteType(), "3")){
            Assert.hasText(model.getLocalHostTaskId(), "本地任务名称不允许为空");
            HandlerNameEntity handlerNameEntity = handlerNameService.getInfo(model.getLocalHostTaskId());
            Assert.notNull(handlerNameEntity, "未找到本地任务执行器");
            List<XxlJobGroup> xxlJobGroups = XxlJobAdminConfig.getAdminConfig().getXxlJobGroupService().findByAppname(handlerNameEntity.getExecutor());
            if(xxlJobGroups.size() != 1){
                throw new IllegalArgumentException("执行器分组异常");
            }
            groupId = xxlJobGroups.get(0).getId();
            executorHandler = model.getLocalHostTaskId();
        }
        // 默认一个执行器主键ID
        xxlJobInfo.setJobGroup(groupId);
        
        // 执行器任务handler（执行任务的handler）
        xxlJobInfo.setExecutorHandler(executorHandler);

        // 默认一个执行器描述
        xxlJobInfo.setJobDesc(entity.getFullName());
        // 负责人
        xxlJobInfo.setAuthor(entity.getCreatorUserId());
        // 调度类型
        xxlJobInfo.setScheduleType("CRON");
        // 添加时间
        xxlJobInfo.setAddTime(entity.getCreatorTime());
        // 调度配置，值含义取决于调度类型
        xxlJobInfo.setScheduleConf(model.getCron());
        // 调度过期策略（默认忽略）
        xxlJobInfo.setMisfireStrategy("DO_NOTHING");
        // 执行器路由策略（默认轮询）
        xxlJobInfo.setExecutorRouteStrategy(ExecutorRouteStrategyEnum.ROUND.name());
        // 执行参数
        // 将ContentNewModel当做参数传递给任务执行器
        model.setExecuteType(entity.getExecuteType());
        xxlJobInfo.setExecutorParam(JSONUtil.toJsonStr(model));
        // 阻塞处理策略（默认单行串行）
        xxlJobInfo.setExecutorBlockStrategy("SERIAL_EXECUTION");
        // 任务执行超时时间，单位秒（默认0秒）
        xxlJobInfo.setExecutorTimeout(0);
        // 失败重试次数（默认0）
        xxlJobInfo.setExecutorFailRetryCount(0);
        // GLUE类型（默认BEAN）
        xxlJobInfo.setGlueType("BEAN");
        // GLUE源代码
        xxlJobInfo.setGlueRemark("GLUE代码初始化");
        // 调度状态：0-停止，1-运行（默认运行）
        xxlJobInfo.setTriggerStatus(entity.getEnabledMark());
        // 上次调度时间
        xxlJobInfo.setTriggerLastTime(0L);
        // 下次调度时间
        xxlJobInfo.setTriggerNextTime(0L);
        // 创建时间GLUE
        xxlJobInfo.setGlueUpdatetime(entity.getCreatorTime());
        // GLUE源代码
        xxlJobInfo.setGlueSource("");
        // 子任务ID，多个逗号分隔
        xxlJobInfo.setChildJobId("");
        // 租户id
        xxlJobInfo.setTenantId(entity.getTenantId());
        // 创建时增加任务id
        xxlJobInfo.setTaskId(entity.getId());
        xxlJobInfo.setId(entity.getId());

        // 修改时间
        if (entity.getLastModifyTime() != null) {
            xxlJobInfo.setUpdateTime(entity.getLastModifyTime());
        }

        return xxlJobInfo;
    }

}
