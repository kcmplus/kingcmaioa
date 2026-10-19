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
package com.kingcmaioa.base.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 单据递增序号
 *
 * @author KINGCMAIOA开发平台组
 * @version v5.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/9/3 14:08:03
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName("base_bill_num")
public class BillNumEntity extends SuperEntity<String> {
    
    /**
     * 单据规则id
     */
    @TableField("f_rule_id")
    private String ruleId;
    
    /**
     * 功能id
     */
    @TableField("f_visual_id")
    private String visualId;
    
    /**
     * 流程模板id
     */
    @TableField("f_flow_id")
    private String flowId;
    
    /**
     * 时间规则类型
     */
    @TableField("f_rule_config")
    private String ruleConfig;
    
    /**
     * 时间规则值：用于判断是否重置
     */
    @TableField("f_date_value")
    private String dateValue;
    
    /**
     * 单据递增序号
     */
    @TableField("f_num")
    private Integer num;
}
