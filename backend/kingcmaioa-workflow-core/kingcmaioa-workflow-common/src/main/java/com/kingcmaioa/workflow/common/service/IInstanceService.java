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
package com.kingcmaioa.workflow.common.service;


import com.kingcmaioa.workflow.common.model.fo.InstanceDeleteFo;
import com.kingcmaioa.workflow.common.model.fo.InstanceStartFo;
import com.kingcmaioa.workflow.common.model.vo.HistoricInstanceVo;
import com.kingcmaioa.workflow.common.model.vo.InstanceVo;

/**
 * 流程实例服务接口
 *
 * @author KINGCMAIOA FlowableKINGCMAIOA开发组
 * @version 1.0.0
 * @since 2024/4/7 14:31
 */
public interface IInstanceService {
    /**
     * 根据ID启动实例
     *
     * @param fo {@link InstanceStartFo}
     * @return {@link InstanceVo}
     * @since 2024/4/7 15:44
     **/
    InstanceVo startById(InstanceStartFo fo);

    /**
     * 获取历史流程实例
     *
     * @param processInstanceId {@link String}
     * @return {@link HistoricInstanceVo}
     * @since 2024/4/7 17:30
     **/
    HistoricInstanceVo getHistoricProcessInstance(String processInstanceId);

    /**
     * 删除流程实例
     *
     * @param fo {@link InstanceDeleteFo}
     * @return {@link boolean}
     * @since 2024/4/7 16:07
     **/
    boolean deleteInstance(InstanceDeleteFo fo);
}
