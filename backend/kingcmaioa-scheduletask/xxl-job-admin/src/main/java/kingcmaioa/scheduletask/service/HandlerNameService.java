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
import com.kingcmaioa.scheduletask.entity.HandlerNameEntity;

import java.util.List;

/**
 * 任务名称业务类
 *
 * @author ：KINGCMAIOA开发平台组
 * @version: V3.1.0
 * @copyright 高玥贸易有限公司
 * @date ：2022/3/29 11:10
 */
public interface HandlerNameService extends IService<HandlerNameEntity> {

    /**
     * 创建任务名称
     *
     * @param entity
     * @return
     */
    boolean create(HandlerNameEntity entity);

    /**
     * 创建任务名称
     *
     * @param entity
     * @return
     */
    boolean delete(HandlerNameEntity entity);

    /**
     * 获取本地方法
     *
     * @return
     */
    List<HandlerNameEntity> queryList();
    
    /**
     * 获取本地方法
     *
     * @return
     */
    List<HandlerNameEntity> queryList(HandlerNameEntity handlerNameEntity);
    
    /**
     * 删除所有数据
     *
     * @return
     */
    boolean removeAll();

    /**
     * 获取本地方法
     *
     * @param localHostTaskId
     * @return
     */
    HandlerNameEntity getInfo(String localHostTaskId);
}
