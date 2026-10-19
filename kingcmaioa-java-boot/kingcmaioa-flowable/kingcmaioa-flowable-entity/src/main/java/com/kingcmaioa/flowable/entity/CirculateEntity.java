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
 * @author ：KINGCMAIOA开发平台组 {@code @version:} V3.1.0
 * @copyright 高玥贸易有限公司
 * @date ：2024/4/25 下午6:12
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName("workflow_circulate")
public class CirculateEntity extends SuperExtendEntity<String> {
    
    /**
     * 用户主键
     */
    @TableField("f_user_id")
    private String userId;
    
    /**
     * 任务主键
     */
    @TableField("f_task_id")
    private String taskId;
    
    /**
     * 节点编号
     */
    @TableField("f_node_code")
    private String nodeCode;
    
    /**
     * 节点名称
     */
    @TableField("f_node_name")
    private String nodeName;
    
    /**
     * 节点主键
     */
    @TableField("f_node_id")
    private String nodeId;
    
    /**
     * 经办主键
     */
    @TableField("f_operator_id")
    private String operatorId;
    
    /**
     * 是否已读
     */
    @TableField("f_read")
    private Integer circulateRead;
}
