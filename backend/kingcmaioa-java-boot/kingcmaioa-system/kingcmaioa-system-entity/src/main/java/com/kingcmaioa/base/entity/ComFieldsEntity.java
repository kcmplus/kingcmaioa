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

import java.io.Serializable;

/**
 * 常用字段表 版本： V3.0.0 版权： 高玥贸易有限公司 作者： 管理员/admin 日期： 2020-07-23 09:54
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName("base_common_fields")
public class ComFieldsEntity extends SuperExtendEntity.SuperExtendDEEntity<String> implements Serializable {
    
    @TableField("f_field_name")
    private String fieldName;
    
    @TableField("f_field")
    private String field;
    
    @TableField("f_data_type")
    private String dataType;
    
    @TableField("f_data_length")
    private String dataLength;
    
    @TableField("f_allow_null")
    private Integer allowNull;
    
    /**
     * 分类（1-缺省字段,2-常用字段）
     */
    @TableField("f_category")
    private String category;
    
    /**
     * 是否系统（1-系统, 2-自定义）
     */
    @TableField("f_type")
    private Integer type;
    
    /**
     * 允许删除（1允许，0不允许）
     */
    @TableField("f_allow_delete")
    private Integer allowDelete;
    
}

