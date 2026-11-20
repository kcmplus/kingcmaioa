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
 * 在线开发表单外链实体
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.4.2
 * @copyright 高玥贸易有限公司
 * @date 2024/12/30 11:10:44
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName("base_visual_link")
public class VisualdevShortLinkEntity extends SuperExtendEntity.SuperExtendEnabledEntity<String> {
    
    /**
     * 短链接
     */
    @TableField("F_SHORT_LINK")
    private String shortLink;
    
    /**
     * 外链填单开关
     */
    @TableField("F_FORM_USE")
    private Integer formUse;
    
    /**
     * 外链填单
     */
    @TableField("F_FORM_LINK")
    private String formLink;
    
    /**
     * 外链密码开关
     */
    @TableField("F_FORM_PASS_USE")
    private Integer formPassUse;
    
    /**
     * 外链填单密码
     */
    @TableField("F_FORM_PASSWORD")
    private String formPassword;
    
    /**
     * 公开查询开关
     */
    @TableField("F_COLUMN_USE")
    private Integer columnUse;
    
    /**
     * 公开查询
     */
    @TableField("F_COLUMN_LINK")
    private String columnLink;
    
    /**
     * 查询密码开关
     */
    @TableField("F_COLUMN_PASS_USE")
    private Integer columnPassUse;
    
    /**
     * 公开查询密码
     */
    @TableField("F_COLUMN_PASSWORD")
    private String columnPassword;
    
    /**
     * 查询条件
     */
    @TableField("F_COLUMN_CONDITION")
    private String columnCondition;
    
    /**
     * 显示内容
     */
    @TableField("F_COLUMN_TEXT")
    private String columnText;
    
    /**
     * PC端链接
     */
    @TableField("F_REAL_PC_LINK")
    private String realPcLink;
    
    /**
     * App端链接
     */
    @TableField("F_REAL_APP_LINK")
    private String realAppLink;
    
    /**
     * 用户id
     */
    @TableField("F_USER_ID")
    private String userId;
    
}
