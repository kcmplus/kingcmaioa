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
 * 表单套件
 *
 * @author KINGCMAIOA开发平台组
 * @version v5.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/8/22 10:29:10
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName("base_visual_kit")
public class VisualKitEntity extends SuperExtendEntity.SuperExtendDEEntity<String> {
    
    /**
     * 名称
     */
    @TableField("F_FULL_NAME")
    private String fullName;
    
    /**
     * 编码
     */
    @TableField("F_EN_CODE")
    private String enCode;
    
    /**
     * 分类（数据字典）
     */
    @TableField("F_CATEGORY")
    private String category;
    
    /**
     * 图标
     */
    @TableField("F_ICON")
    private String icon;
    
    /**
     * 套件设计内容
     */
    @TableField("F_FORM_DATA")
    private String formData;
    
}
