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
 * @since 2024/5/8 17:57
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName("workflow_reject_data")
public class RejectDataEntity extends SuperExtendEntity<String> {
    
    /**
     * 任务json
     */
    @TableField("F_TASK_JSON")
    private String taskJson;
    
    /**
     * 经办json
     */
    @TableField("F_OPERATOR_JSON")
    private String operatorJson;
    
    /**
     * 外部json
     */
    @TableField("F_EVENT_LOG_JSON")
    private String eventLogJson;
    
    /**
     * 节点编码
     */
    @TableField("F_NODE_CODE")
    private String nodeCode;
}
