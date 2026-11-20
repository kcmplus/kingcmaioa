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
package com.kingcmaioa.service;

import com.kingcmaioa.base.service.SuperService;
import com.kingcmaioa.entity.LeaveApplyEntity;
import com.kingcmaioa.model.leaveapply.LeaveApplyForm;

/**
 * 流程表单【请假申请】
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024-09-29 上午9:18
 */
public interface LeaveApplyService extends SuperService<LeaveApplyEntity> {
    
    /**
     * 信息
     *
     * @param id 主键值
     */
    LeaveApplyEntity getInfo(String id);
    
    /**
     * 保存
     *
     * @param id     主键值
     * @param entity 实体对象
     */
    void save(String id, LeaveApplyEntity entity, LeaveApplyForm form);
    
    /**
     * 提交
     *
     * @param id     主键值
     * @param entity 实体对象
     */
    void submit(String id, LeaveApplyEntity entity, LeaveApplyForm form);
    
    /**
     * 更改数据
     *
     * @param id   主键值
     * @param data 实体对象
     */
    void data(String id, String data);
    
    /**
     * 删除
     *
     * @param entity 实体
     */
    void delete(LeaveApplyEntity entity);
}
