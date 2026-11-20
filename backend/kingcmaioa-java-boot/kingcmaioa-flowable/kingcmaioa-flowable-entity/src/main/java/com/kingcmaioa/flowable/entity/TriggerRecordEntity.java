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
 * 类的描述
 *
 * @author KINGCMAIOAKINGCMAIOA开发组
 * @version 5.0.x
 * @since 2024/9/10 17:06
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName("workflow_trigger_record")
public class TriggerRecordEntity extends SuperExtendEntity<String> {
    
    /**
     * 触发主键
     */
    @TableField("F_TRIGGER_ID")
    private String triggerId;
    
    /**
     * 任务主键
     */
    @TableField("F_TASK_ID")
    private String taskId;
    
    /**
     * 节点id
     */
    @TableField("F_NODE_ID")
    private String nodeId;
    
    /**
     * 节点编号
     */
    @TableField("F_NODE_CODE")
    private String nodeCode;
    
    /**
     * 节点名称
     */
    @TableField("F_NODE_NAME")
    private String nodeName;
    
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
    
    /**
     * 状态，0-通过 1-异常
     */
    @TableField("F_STATUS")
    private Integer status;
    
    /**
     * 错误提示
     */
    @TableField("F_ERROR_TIP")
    private String errorTip;
    
    /**
     * 错误数据
     */
    @TableField("F_ERROR_DATA")
    private String errorData;
    
    /**
     * 决策数据
     */
    @TableField("F_RESULT_DATA")
    private String resultData;
}
