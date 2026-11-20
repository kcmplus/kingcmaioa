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
package com.kingcmaioa.base.service;

import com.kingcmaioa.base.entity.ScheduleNewEntity;
import com.kingcmaioa.base.model.schedule.ScheduleDetailModel;
import com.kingcmaioa.base.model.schedule.ScheduleJobModel;
import com.kingcmaioa.base.model.schedule.ScheduleNewTime;
import com.kingcmaioa.exception.WorkFlowException;

import java.util.Date;
import java.util.List;

/**
 * 日程
 *
 * @author KINGCMAIOA开发平台组
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 */
public interface ScheduleNewService extends SuperService<ScheduleNewEntity> {
    
    /**
     * 列表
     */
    List<ScheduleNewEntity> getList(ScheduleNewTime scheduleNewTime);
    
    /**
     * 列表
     */
    List<ScheduleNewEntity> getList(String groupId, Date date);
    
    /**
     * 列表
     */
    List<ScheduleNewEntity> getStartDayList(String groupId, Date date);
    
    /**
     * 列表
     */
    List<ScheduleNewEntity> getListAll(Date date);
    
    /**
     * 信息
     *
     * @param id 主键值
     * @return 单据规则
     */
    ScheduleNewEntity getInfo(String id);
    
    /**
     * 信息
     *
     * @return 单据规则
     */
    List<ScheduleNewEntity> getGroupList(ScheduleDetailModel detailModel);
    
    /**
     * 创建
     *
     * @param entity        实体
     * @param operationType 1.新增 2.修改
     */
    void create(ScheduleNewEntity entity, List<String> toUserIds, String groupId, String operationType,
            List<String> idList) throws WorkFlowException;
    
    /**
     * 更新
     *
     * @param id     主键值
     * @param entity 实体对象
     * @param type   1.此日程 2.此日程及后续 3.所有日程
     * @return ignore
     */
    boolean update(String id, ScheduleNewEntity entity, List<String> toUserIds, String type) throws WorkFlowException;
    
    /**
     * 更新
     *
     * @param id     主键值
     * @param entity 实体对象
     */
    boolean update(String id, ScheduleNewEntity entity);
    
    /**
     * 删除
     */
    void deleteScheduleList(List<String> idList);
    
    /**
     * 删除
     *
     * @param entity 实体
     * @param type   1.此日程 2.此日程及后续 3.所有日程
     */
    void delete(ScheduleNewEntity entity, String type);
    
    /**
     * 发送重复提醒
     */
    void scheduleMessage(ScheduleJobModel scheduleJobModel);
    
    /**
     * 根据发送配置获取数据（用于判断是否被使用）
     */
    List<ScheduleNewEntity> getBySendId(String sendId);
}
