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
import com.baomidou.mybatisplus.annotation.TableName;
import com.kingcmaioa.base.entity.SuperEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 列表个性视图
 *
 * @author KINGCMAIOA开发平台组
 * @version v5.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/11/5 16:47:24
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName("base_visual_personal")
public class VisualPersonalEntity extends SuperEntity<String> {
    
    /**
     * 菜单id
     */
    @TableField("F_MENU_ID")
    private String menuId;
    
    /**
     * 个性视图名称
     */
    @TableField("F_full_name")
    private String fullName;
    
    /**
     * 类型：0-系统，1-其他
     */
    @TableField("F_TYPE")
    private Integer type;
    
    /**
     * 状态：0-其他，1-默认
     */
    @TableField("F_STATUS")
    private Integer status;
    
    /**
     * 查询字段
     */
    @TableField("F_SEARCH_LIST")
    private String searchList;
    
    /**
     * 列表字段
     */
    @TableField("F_COLUMN_LIST")
    private String columnList;
}
