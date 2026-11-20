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
 * 基准数据类型Entity
 *
 * @author KINGCMAIOA开发平台组
 * @version v6.1.0
 * @copyright 高玥贸易有限公司
 * @date 2026-03-18
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("base_data_type")
public class DataTypeEntity extends SuperExtendEntity<String> {
    
    /**
     * 类型描述
     */
    @TableField("F_FULL_NAME")
    private String fullName;
    
    /**
     * 数据类型
     */
    @TableField("F_EN_CODE")
    private String enCode;
    
    /**
     * 映射控件
     */
    @TableField("F_KINGCMAIOA_KEY")
    private String kingcmaioaKey;
    
    /**
     * 是否系统（1-系统, 2-自定义）
     */
    @TableField("F_TYPE")
    private Integer type;
}
