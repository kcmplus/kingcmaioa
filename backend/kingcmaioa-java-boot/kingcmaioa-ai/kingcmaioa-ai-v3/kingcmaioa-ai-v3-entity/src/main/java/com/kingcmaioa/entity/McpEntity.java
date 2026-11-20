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
 * mcp
 *
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName("base_ai_mcp")
public class McpEntity extends SuperExtendEntity.SuperExtendDEEntity<String> {
    
    /**
     * 名称
     */
    @TableField("F_FULL_NAME")
    private String fullName;
    
    /**
     * 图标
     */
    @TableField("F_ICON")
    private String icon;
    
    /**
     * 类型 0.sse 1.http 2.stdio
     */
    @TableField("F_MCP_TYPE")
    private Integer mcpType;
    
    /**
     * JSON
     */
    @TableField("F_MCP_JSON")
    private String mcpJson;
    
    /**
     * 数量
     */
    @TableField("F_NUM")
    private Integer num;
    
    /**
     * 状态
     */
    @TableField("F_STATE")
    private Integer state;
    
}

