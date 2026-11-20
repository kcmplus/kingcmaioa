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
package com.kingcmaioa.flowable.model.trigger;

import lombok.Data;

import java.util.Date;

/**
 * 类的描述
 *
 * @author KINGCMAIOAKINGCMAIOA开发组
 * @version 5.0.x
 * @since 2024/9/21 13:51
 */
@Data
public class TriggerTaskModel {
    
    /**
     * 开始时间
     */
    private String id;
    
    /**
     * 标题
     */
    private String fullName;
    
    /**
     * 重试任务开始时间
     */
    private Date parentTime;
    
    /**
     * 重试任务主键id
     */
    private String parentId;
    
    /**
     * 开始时间
     */
    private Date startTime;
    
    /**
     * 状态(0-进行中 1-通过 2-异常 3-终止)
     */
    private Integer status;
    
    /**
     * 是否重试任务  0否  1是
     */
    private Integer isRetry;
    
    /**
     * 流程版本主键
     */
    private String flowId;
    
    /**
     * 应用主键
     */
    private String systemName;
    
    /**
     * 流程上下架状态
     */
    private Integer templateStatus = 1;
}
