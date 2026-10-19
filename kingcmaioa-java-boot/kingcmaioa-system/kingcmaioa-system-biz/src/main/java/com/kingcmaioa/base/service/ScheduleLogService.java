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

import com.kingcmaioa.base.entity.ScheduleLogEntity;

import java.util.List;

/**
 * 日程
 *
 * @author KINGCMAIOA开发平台组
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 */
public interface ScheduleLogService extends SuperService<ScheduleLogEntity> {
    
    /**
     * 列表
     *
     */
    List<ScheduleLogEntity> getListAll(List<String> scheduleIdList);
    
    /**
     * 信息
     *
     * @param id 主键值
     * @return 单据规则
     */
    ScheduleLogEntity getInfo(String id);
    
    /**
     * 创建
     *
     * @param entity 实体
     */
    void create(ScheduleLogEntity entity);
    
    /**
     * 删除
     *
     */
    void delete(List<String> scheduleIdList, String operationType);
    
    /**
     * 更新
     *
     * @param id     主键值
     * @param entity 实体对象
     * @return ignore
     */
    boolean update(String id, ScheduleLogEntity entity);
    
}
