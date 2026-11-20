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
package com.kingcmaioa.visualdata.entity;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

/**
 * 静态资源
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.5.0
 * @copyright 高玥贸易有限公司
 * @date 2023年12月28日
 */
@Data
@TableName("blade_visual_assets")
public class VisualAssetsEntity {
    
    /**
     * 主键
     */
    @TableId("id")
    private String id;
    
    /**
     * 资源名称
     */
    @TableField("assetsName")
    private String assetsName;
    
    /**
     * 资源大小 1M
     */
    @TableField("assetsSize")
    private String assetsSize;
    
    /**
     * 资源上传时间
     */
    @TableField("assetsTime")
    private Date assetsTime;
    
    /**
     * 资源后缀名
     */
    @TableField("assetsType")
    private String assetsType;
    
    /**
     * 资源地址
     */
    @TableField("assetsUrl")
    private String assetsUrl;
    
    @TableField("SYSTEM_ID")
    private String systemId;
    
    /**
     * 租户id
     */
    @TableField(value = "f_tenant_id", fill = FieldFill.INSERT)
    private String tenantId;
    
}
