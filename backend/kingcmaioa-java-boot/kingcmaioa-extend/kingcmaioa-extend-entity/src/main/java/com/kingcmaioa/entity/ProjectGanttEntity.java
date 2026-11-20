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
package com.kingcmaioa.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.kingcmaioa.base.entity.SuperExtendEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 项目计划
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2024-09-26 上午9:18
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName("ext_project_gantt")
public class ProjectGanttEntity extends SuperExtendEntity.SuperExtendDEEntity<String> {
    
    /**
     * 项目上级
     */
    @TableField("F_PARENT_ID")
    private String parentId;
    
    /**
     * 项目主键
     */
    @TableField("F_PROJECT_ID")
    private String projectId;
    
    /**
     * 项目类型
     */
    @TableField("F_TYPE")
    private Integer type;
    
    /**
     * 项目编码
     */
    @TableField("F_EN_CODE")
    private String enCode;
    
    /**
     * 项目名称
     */
    @TableField("F_FULL_NAME")
    private String fullName;
    
    /**
     * 项目工期
     */
    @TableField("F_TIME_LIMIT")
    private BigDecimal timeLimit;
    
    /**
     * 项目标记
     */
    @TableField("F_SIGN")
    private String sign;
    
    /**
     * 标记颜色
     */
    @TableField("F_SIGN_COLOR")
    private String signColor;
    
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
     * 当前进度
     */
    @TableField("F_SCHEDULE")
    private Integer schedule;
    
    /**
     * 负责人
     */
    @TableField("F_MANAGER_IDS")
    private String managerIds;
    
}
