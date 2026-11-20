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

import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.base.service.SuperService;
import com.kingcmaioa.entity.LogEntity;
import com.kingcmaioa.model.PaginationLogModel;

import java.util.List;
import java.util.Set;

/**
 * 系统日志
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2023/09/27
 */
public interface LogService extends SuperService<LogEntity> {
    
    /**
     * 列表
     *
     * @param category       日志分类
     * @param paginationTime 分页条件
     */
    List<LogEntity> getList(int category, PaginationLogModel paginationTime, Boolean filterUser);
    
    /**
     * 信息
     *
     * @param id 主键值
     */
    LogEntity getInfo(String id);
    
    /**
     * 删除
     *
     */
    boolean delete(String[] ids);
    
    /**
     * 写入日志
     *
     * @param userId    用户Id
     * @param userName  用户名称
     * @param abstracts 摘要
     */
    void writeLogAsync(String userId, String userName, String abstracts, long requestDuration);
    
    /**
     * 写入日志
     *
     * @param userId    用户Id
     * @param userName  用户名称
     * @param abstracts 摘要
     */
    void writeLogAsync(String userId, String userName, String abstracts, UserInfo userInfo, int loginMark,
            Integer loginType, long requestDuration);
    
    /**
     * 请求日志
     *
     * @param logEntity 实体对象
     */
    void writeLogAsync(LogEntity logEntity);
    
    /**
     * 请求日志
     */
    void deleteHandleLog(String type, Integer userOnline, String dataInterfaceId);
    
    /**
     * 获取操作模块名
     *
     */
    Set<String> queryList();
    
    @Override
    boolean save(LogEntity logEntity);
}
