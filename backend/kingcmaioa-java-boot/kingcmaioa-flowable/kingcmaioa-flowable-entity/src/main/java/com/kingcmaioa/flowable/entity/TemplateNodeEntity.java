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

import java.io.Serializable;

/**
 * 流程引擎
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.4.2
 * @copyright 高玥贸易有限公司
 * @date 2024年7月11日 上午9:18
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName("workflow_node")
public class TemplateNodeEntity extends SuperExtendEntity<String> implements Serializable {
    
    /**
     * 流程版本主键
     */
    @TableField("F_FLOW_ID")
    private String flowId;
    
    /**
     * 表单主键
     */
    @TableField("f_form_id")
    private String formId;
    
    /**
     * 节点类型
     */
    @TableField("f_node_type")
    private String nodeType;
    
    /**
     * 节点编码
     */
    @TableField("f_node_code")
    private String nodeCode;
    
    /**
     * 节点属性
     */
    @TableField("f_node_json")
    private String nodeJson;
    
}
