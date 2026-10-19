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
 * @since 2024/6/25 17:00
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName("workflow_node_record")
public class NodeRecordEntity extends SuperExtendEntity<String> {
    
    /**
     * 任务id
     */
    @TableField("F_TASK_ID")
    private String taskId;
    
    /**
     * 节点id
     */
    @TableField("F_NODE_ID")
    private String nodeId;
    
    /**
     * 节点编码
     */
    @TableField("F_NODE_CODE")
    private String nodeCode;
    
    /**
     * 节点名称
     */
    @TableField("F_NODE_NAME")
    private String nodeName;
    
    /**
     * 节点状态，1-已提交 2-已通过 3-已拒绝 4-审批中 5-已退回 6-已撤回 7-等待中
     */
    @TableField("F_NODE_STATUS")
    private Integer nodeStatus;
}
