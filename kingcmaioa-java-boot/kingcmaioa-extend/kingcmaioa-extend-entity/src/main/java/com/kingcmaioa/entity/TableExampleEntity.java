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
 * 表格示例数据
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2024-09-26 上午9:18
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName("ext_table_example")
public class TableExampleEntity extends SuperExtendEntity<String> {
    
    /**
     * 交互日期
     */
    @TableField("F_INTERACTION_DATE")
    private Date interactionDate;
    
    /**
     * 项目编码
     */
    @TableField("F_PROJECT_CODE")
    private String projectCode;
    
    /**
     * 项目名称
     */
    @TableField("F_PROJECT_NAME")
    private String projectName;
    
    /**
     * 负责人
     */
    @TableField("F_PRINCIPAL")
    private String principal;
    
    /**
     * 立顶人
     */
    @TableField("F_JACK_STANDS")
    private String jackStands;
    
    /**
     * 项目类型
     */
    @TableField("F_PROJECT_TYPE")
    private String projectType;
    
    /**
     * 项目阶段
     */
    @TableField("F_PROJECT_PHASE")
    private String projectPhase;
    
    /**
     * 客户名称
     */
    @TableField("F_CUSTOMER_NAME")
    private String customerName;
    
    /**
     * 费用金额
     */
    @TableField("F_COST_AMOUNT")
    private BigDecimal costAmount;
    
    /**
     * 已用金额
     */
    @TableField("F_TUNES_AMOUNT")
    private BigDecimal tunesAmount;
    
    /**
     * 预计收入
     */
    @TableField("F_PROJECTED_INCOME")
    private BigDecimal projectedIncome;
    
    /**
     * 登记人
     */
    @TableField("F_REGISTRANT")
    private String registrant;
    
    /**
     * 登记时间
     */
    @TableField("F_REGISTER_DATE")
    private Date registerDate;
    
    /**
     * 标记
     */
    @TableField("F_SIGN")
    private String sign;
    
    /**
     * 批注列表Json
     */
    @TableField("f_postil_json")
    private String postilJson;
    
    /**
     * 批注总数
     */
    @TableField("F_POSTIL_COUNT")
    private Integer postilCount;
    
}
