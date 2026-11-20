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
package com.kingcmaioa.onlinedev.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.kingcmaioa.base.entity.SuperExtendEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;

/**
 *
 * 0代码功能数据表 版本： V3.0.0 版权： 高玥贸易有限公司 作者： 管理员/admin 日期： 2020-07-24 11:59
 */
@EqualsAndHashCode(callSuper = true)
@Data
//@TableName("base_visualdev_modeldata")
public class VisualdevModelDataEntity extends SuperExtendEntity<String> {
    
    @TableField("F_VISUALDEVID")
    private String visualDevId;
    
    @TableField("F_SORTCODE")
    private Long sortcode;
    
    @TableField("F_ENABLEDMARK")
    private Integer enabledmark;
    
    @TableField("F_CREATORTIME")
    private Date creatortime;
    
    @TableField("F_CREATORUSERID")
    private String creatoruserid;
    
    @TableField("F_LASTMODIFYTIME")
    private Date lastmodifytime;
    
    @TableField("F_LASTMODIFYUSERID")
    private String lastmodifyuserid;
    
    @TableField("F_DELETEMARK")
    private Integer deletemark;
    
    @TableField("F_DELETETIME")
    private Date deletetime;
    
    @TableField("F_DELETEUSERID")
    private String deleteuserid;
    
    @TableField("F_DATA")
    private String data;
    
}

