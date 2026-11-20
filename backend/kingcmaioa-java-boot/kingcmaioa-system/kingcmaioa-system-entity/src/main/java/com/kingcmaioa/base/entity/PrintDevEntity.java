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
 * 打印模板-实体类
 *
 * @author KINGCMAIOA开发平台组 YY
 * @version V3.2.0
 * @copyright 高玥贸易有限公司
 * @date 2024-09-30
 */
@Data
@EqualsAndHashCode(callSuper = true)
@TableName("base_print_template")
public class PrintDevEntity extends SuperExtendEntity.SuperExtendDescriptionEntity<String> {
    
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
     * 分类
     */
    @TableField("F_CATEGORY")
    private String category;
    
    /**
     * 状态：0-未发布，1-已发布，2-已修改
     */
    @TableField("F_STATE")
    private Integer state;
    
    /**
     * 通用-将该模板设为通用(0-表单用，1-业务打印模板用)
     */
    @TableField("F_COMMON_USE")
    private Integer commonUse;
    
    /**
     * 发布范围：1-公开，2-权限设置
     */
    @TableField("F_VISIBLE_TYPE")
    private Integer visibleType;
    
    /**
     * 图标
     */
    @TableField("F_ICON")
    private String icon;
    
    /**
     * 图标颜色
     */
    @TableField("F_ICON_BACKGROUND")
    private String iconBackground;
    
    /**
     * 系统id
     */
    @TableField("F_SYSTEM_ID")
    private String systemId;
}
