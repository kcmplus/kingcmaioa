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
package com.kingcmaioa.scheduletask.model;

import lombok.Data;

import java.util.List;
import java.util.Map;

/**
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/3/12 15:31
 */
@Data
public class ContentNewModel {
    
    private String id;
    /**
     * 表达式设置
     */
    private String cron;
    /**
     * 数据接口Id
     */
    private String interfaceId;
    /**
     * 数据接口名称
     */
    private String interfaceName;
    /**
     * 本地任务Id
     */
    private String localHostTaskId;

    /**
     * 租户id
     */
    private String tenantId;
    
    /**
     * 用户ID
     */
    private String userId;

    /**
     * token
     */
//    private String token;

    /**
     * 开始时间
     */
    private Long startTime;

    /**
     * 结束时间
     */
    private Long endTime;

    private String executeType;

    /**
     * 请求参数
     */
    private List<Map> parameter;

}
