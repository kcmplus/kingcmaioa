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
package com.kingcmaioa.permission.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.kingcmaioa.base.entity.SuperExtendEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
@TableName("base_action")
public class ActionEntity extends SuperExtendEntity<String> {
    
    /**
     * 动作名称
     */
    @TableField("f_full_name")
    private String fullName;
    
    /**
     * 动作编码
     */
    @TableField("f_en_code")
    private String enCode;
    
    /**
     * 说明
     */
    @TableField("f_description")
    private String description;
    
    /**
     * 是否系统（1-自定义 2-自定义）
     */
    @TableField("f_type")
    private Integer type;
    
    /**
     * 启用
     */
    @TableField("f_enabled_mark")
    private String enabledMark;
}
