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

@EqualsAndHashCode(callSuper = true)
@Data
@TableName("workflow_event_log")
public class EventLogEntity extends SuperExtendEntity<String> {
    
    /**
     * 任务主键
     */
    @TableField("f_task_id")
    private String taskId;
    
    /**
     * 节点主建
     */
    @TableField("f_node_id")
    private String nodeId;
    
    /**
     * 节点名称
     */
    @TableField("f_node_name")
    private String nodeName;
    
    /**
     * 节点编码
     */
    @TableField("f_node_code")
    private String nodeCode;
    
    /**
     * 事件类型
     */
    @TableField("f_type")
    private String type;
    
    /**
     * 上一个节点
     */
    @TableField("f_up_node")
    private String upNode;
    
    /**
     * 接口主建
     */
    @TableField("f_interface_id")
    private String interfaceId;
    
    /**
     * 执行参数
     */
    @TableField("f_data")
    private String data;
    
    /**
     * 执行结果
     */
    @TableField("f_result")
    private String result;
    
    /**
     * 执行状态 0.成功 1.失败
     */
    @TableField("f_status")
    private Integer status;
}
