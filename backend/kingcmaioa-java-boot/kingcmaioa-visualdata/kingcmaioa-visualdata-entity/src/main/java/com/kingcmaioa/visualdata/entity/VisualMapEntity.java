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

import com.alibaba.fastjson2.annotation.JSONField;
import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 大屏地图配置
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024年6月15日
 */
@Data
@TableName("blade_visual_map")
public class VisualMapEntity {
    
    /**
     * 主键
     */
    @TableId("id")
    private String id;
    
    /**
     * 地图名称
     */
    @TableField("name")
    private String name;
    
    /**
     * 地图数据
     */
    @TableField("data")
    private String data;
    
    /**
     * 地图编码
     */
    @TableField("code")
    private String code;
    
    /**
     * 地图级别 0:国家 1:省份 2:城市 3:区县
     */
    @TableField("map_level")
    @JSONField(name = "level")
    private Integer mapLevel;
    
    /**
     * 上级ID
     */
    @TableField("parent_id")
    private String parentId;
    
    /**
     * 上级编码
     */
    @TableField("parent_code")
    private String parentCode;
    
    /**
     * 祖编码
     */
    @TableField("ancestors")
    private String ancestors;
    
    /**
     * 租户id
     */
    @TableField(value = "f_tenant_id", fill = FieldFill.INSERT)
    private String tenantId;
    
}
