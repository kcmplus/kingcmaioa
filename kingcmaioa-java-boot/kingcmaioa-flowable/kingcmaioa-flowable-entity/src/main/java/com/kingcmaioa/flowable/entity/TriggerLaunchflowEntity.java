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

/**
 * 类的描述
 *
 * @author KINGCMAIOAKINGCMAIOA开发组
 * @version 5.0.x
 * @since 2024/4/18 15:50
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName("workflow_trigger_launchflow")
public class TriggerLaunchflowEntity extends SuperExtendEntity<String> {
    
    /**
     * 触发id
     */
    @TableField("f_trigger_id")
    private String triggerId;
    
    /**
     * 任务id
     */
    @TableField("f_task_id")
    private String taskId;
    
    /**
     * 节点id
     */
    @TableField("f_node_id")
    private String nodeId;
    
    /**
     * 记录id
     */
    @TableField("f_record_id")
    private String recordId;
    
    /**
     * 节点编码
     */
    @TableField("f_node_code")
    private String nodeCode;
    
    /**
     * 节点名称
     */
    @TableField("f_node_name")
    private String nodeName;
    
    /**
     * 任务节点模型
     */
    @TableField("f_event_model")
    private String eventModel;
    
    /**
     * 任务节点模型
     */
    @TableField("f_extra_data")
    private String extraData;
    
    /**
     * 任务节点模型
     */
    @TableField("f_task_ids")
    private String taskIds;
    
    /**
     * 分组id
     */
    @TableField("f_group_id")
    private String groupId;
    
    /**
     * 比例值
     */
    @TableField("f_ratio")
    private Integer ratio;
}
