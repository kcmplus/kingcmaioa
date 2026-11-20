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

import com.baomidou.mybatisplus.annotation.FieldStrategy;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * 单据规则
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2023/09/27
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName("base_bill_rule")
public class BillRuleEntity extends SuperExtendEntity.SuperExtendDEEntity<String> implements Serializable {
    
    /**
     * 单据名称
     */
    @TableField("f_full_name")
    private String fullName;
    
    /**
     * 单据编码
     */
    @TableField("f_en_code")
    private String enCode;
    
    /**
     * 单据前缀
     */
    @TableField("f_prefix")
    private String prefix;
    
    /**
     * 日期格式
     */
    @TableField("f_date_format")
    private String dateFormat;
    
    /**
     * 流水位数
     */
    @TableField("f_digit")
    private Integer digit;
    
    /**
     * 流水起始
     */
    @TableField("f_start_number")
    private String startNumber;
    
    /**
     * 流水范例
     */
    @TableField("f_example")
    private String example;
    
    /**
     * 当前流水号
     */
    @TableField(value = "f_this_number", updateStrategy = FieldStrategy.ALWAYS)
    private Integer thisNumber;
    
    /**
     * 输出流水号
     */
    @TableField(value = "f_output_number", updateStrategy = FieldStrategy.ALWAYS)
    private String outputNumber;
    
    /**
     * 分类
     */
    @TableField("f_category")
    private String category;
    
    /**
     * 方式 1-时间格式，2-随机数编号，3-UUID
     */
    @TableField("f_type")
    private Integer type;
    
    /**
     * 随机数位数
     */
    @TableField("f_random_digit")
    private Integer randomDigit;
    
    /**
     * 随机数类型
     */
    @TableField("f_random_type")
    private Integer randomType;
    
    /**
     * 单据后缀
     */
    @TableField("f_suffix")
    private String suffix;
    
}
