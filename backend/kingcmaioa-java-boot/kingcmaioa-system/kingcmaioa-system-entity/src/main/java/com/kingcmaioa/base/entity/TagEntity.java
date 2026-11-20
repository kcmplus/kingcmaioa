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
 * @author YinMai
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName("base_tag")
public class TagEntity extends SuperExtendEntity.SuperExtendDEEntity<String> {
    
    @TableField("f_full_name")
    private String fullName;
    
    @TableField("f_en_code")
    private String enCode;
    
    @TableField("f_parent_id")
    private String parentId;
    
    @TableField("f_icon")
    private String icon;
    
    @TableField("f_type")
    private String type;
    
    @TableField("f_background_color")
    private String backgroundColor;
    
}
