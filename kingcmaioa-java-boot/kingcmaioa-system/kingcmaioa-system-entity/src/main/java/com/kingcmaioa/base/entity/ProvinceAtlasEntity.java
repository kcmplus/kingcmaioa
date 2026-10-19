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
 * 行政区划-地图
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2023/09/27m
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName("base_province_atlas")
public class ProvinceAtlasEntity extends SuperExtendEntity.SuperExtendDEEntity<String> implements Serializable {
    
    /**
     * 区域上级
     */
    @TableField("F_PARENT_ID")
    private String parentId;
    
    /**
     * 区域编号
     */
    @TableField("F_EN_CODE")
    private String enCode;
    
    /**
     * 区域名称
     */
    @TableField("F_FULL_NAME")
    private String fullName;
    
    /**
     * 快速查询
     */
    @TableField("F_QUICK_QUERY")
    private String quickQuery;
    
    /**
     * 区域类型
     */
    @TableField("F_TYPE")
    private String type;
    
    /**
     * 行政区划编码
     */
    @TableField("F_DIVISION_CODE")
    private String divisionCode;
    
    /**
     * 中心经纬度
     */
    @TableField("F_ATLAS_CENTER")
    private String atlasCenter;
}
