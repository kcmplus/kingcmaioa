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
@TableName("workflow_template")
public class TemplateEntity extends SuperExtendEntity.SuperExtendDEEntity<String> implements Serializable {
    
    /**
     * 流程主版本
     */
    @TableField("F_FLOW_ID")
    private String flowId;
    
    /**
     * 流程主版本
     */
    @TableField("F_VERSION")
    private String version;
    
    /**
     * 流程编码
     */
    @TableField("F_EN_CODE")
    private String enCode;
    
    /**
     * 流程名称
     */
    @TableField("F_FULL_NAME")
    private String fullName;
    
    /**
     * 流程类型
     */
    @TableField("F_TYPE")
    private Integer type;
    
    /**
     * 流程分类
     */
    @TableField("F_CATEGORY")
    private String category;
    
    /**
     * 图标
     */
    @TableField("F_ICON")
    private String icon;
    
    /**
     * 图标背景色
     */
    @TableField("F_ICON_BACKGROUND")
    private String iconBackground;
    
    /**
     * 流程设置
     */
    @TableField("F_FLOW_CONFIG")
    private String flowConfig;
    
    /**
     * 流程权限（1全局权限  2局部权限）
     */
    @TableField("F_VISIBLE_TYPE")
    private Integer visibleType;
    
    @TableField("F_FLOWABLE_ID")
    private String flowableId;
    
    @TableField("F_ACTIVITI_ID")
    private String activitiId;
    
    @TableField("F_CAMUNDA_ID")
    private String camundaId;
    
    /**
     * 流程显示类型（0-全局 1-流程 2-菜单）
     */
    @TableField("F_SHOW_TYPE")
    private Integer showType;
    
    /**
     * 状态(0.未上架,1.上架,2.下架-继续审批，3.下架-隐藏审批)
     */
    @TableField("F_STATUS")
    private Integer status;
    
    /**
     * 应用主建
     */
    @TableField("F_SYSTEM_ID")
    private String systemId;
    
    /**
     * 决策类型 0 漏斗 1 覆盖
     */
    @TableField("F_DECISION_TYPE")
    private Integer decisionType;
}
