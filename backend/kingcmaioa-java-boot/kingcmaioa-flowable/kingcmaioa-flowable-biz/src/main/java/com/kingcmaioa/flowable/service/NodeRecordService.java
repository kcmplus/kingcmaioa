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
package com.kingcmaioa.flowable.service;

import com.kingcmaioa.base.service.SuperService;
import com.kingcmaioa.flowable.entity.NodeRecordEntity;
import com.kingcmaioa.flowable.model.record.NodeRecordModel;

import java.util.List;

/**
 * 类的描述
 *
 * @author KINGCMAIOAKINGCMAIOA开发组
 * @version 5.0.x
 * @since 2024/6/25 17:07
 */
public interface NodeRecordService extends SuperService<NodeRecordEntity> {
    
    /**
     * 列表
     *
     * @param taskId 任务主键
     */
    List<NodeRecordEntity> getList(String taskId);
    
    /**
     * 节点记录保存
     *
     * @param model 参数
     */
    void create(NodeRecordModel model);
    
    /**
     * 节点记录更新
     *
     * @param model 参数
     */
    void update(NodeRecordModel model);
}
