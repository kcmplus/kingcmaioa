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
package com.kingcmaioa.flowable.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.kingcmaioa.base.entity.SuperExtendEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;

/**
 * 流程委托
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2023/09/27
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName("workflow_delegate")
public class DelegateEntity extends SuperExtendEntity.SuperExtendDEEntity<String> {
    
    /**
     * 委托人id
     */
    @TableField("F_USER_ID")
    private String userId;
    
    /**
     * 委托人
     */
    @TableField("F_USER_NAME")
    private String userName;
    
    /**
     * 委托类型（0-发起委托，1-审批委托）
     */
    @TableField("F_TYPE")
    private Integer type;
    
    /**
     * 委托流程
     */
    @TableField("F_FLOW_ID")
    private String flowId;
    
    /**
     * 委托流程名称
     */
    @TableField("F_FLOW_NAME")
    private String flowName;
    
    /**
     * 开始时间
     */
    @TableField("F_START_TIME")
    private Date startTime;
    
    /**
     * 结束时间
     */
    @TableField("F_END_TIME")
    private Date endTime;
    
}
