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

/**
 * 默认模型
 *
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName("base_ai_default_model")
public class DefaultModelEntity extends SuperExtendEntity.SuperExtendDEEntity<String> {
    
    /**
     * 供应商主键
     */
    @TableField("F_SUPPLIER_ID")
    private String supplierId;
    
    /**
     * 模型主键
     */
    @TableField("F_MODEL_ID")
    private String modelId;
    
    /**
     * 名称
     */
    @TableField("F_FULL_NAME")
    private String fullName;
    
    /**
     * 编码
     */
    @TableField("F_CODE")
    private String code;
    
    /**
     * 标签编码
     */
    @TableField("F_TAG_CODE")
    private String tagCode;
    
    /**
     * 模型配置
     */
    @TableField("F_CONFIG_JSON")
    private String configJson;
    
    /**
     * 图标
     */
    @TableField("F_ICON")
    private String icon;
    
    /**
     * 类型
     */
    @TableField("F_TYPE")
    private String type;
    
}

