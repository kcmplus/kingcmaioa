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
 * @author KINGCMAIOA开发平台组
 * @version V3.4.2
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2024/6/7
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName("base_module_link")
public class ModuleDataAuthorizeLinkEntity extends SuperExtendEntity<String> {
    
    /**
     * 菜单主键
     */
    @TableField("f_module_id")
    private String moduleId;
    
    /**
     * 数据源连接
     */
    @TableField("f_link_id")
    private String linkId;
    
    /**
     * 连接表名
     */
    @TableField("f_link_tables")
    private String linkTables;
    
    /**
     * 权限类型（表单权限，数据权限，列表权限）
     */
    @TableField("f_type")
    private Integer dataType;
    
}
