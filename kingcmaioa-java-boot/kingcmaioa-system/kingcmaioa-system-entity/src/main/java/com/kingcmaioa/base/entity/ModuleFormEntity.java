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
 *
 * 表单权限 版本： V3.1.0 版权： 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>） 作者： KINGCMAIOA开发平台组 日期： 2021-09-14
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName("base_module_form")
public class ModuleFormEntity extends SuperExtendEntity.SuperExtendDEEntity<String> {
    
    /**
     * 表单上级
     */
    @TableField("f_parent_id")
    private String parentId;
    
    /**
     * 表单名称
     */
    @TableField("f_full_name")
    private String fullName;
    
    /**
     * 表单编码
     */
    @TableField("f_en_code")
    private String enCode;
    
    /**
     * 扩展属性
     */
    @TableField("f_property_json")
    private String propertyJson;
    
    /**
     * 功能主键
     */
    @TableField("f_module_id")
    private String moduleId;
    
    /**
     * 字段规则 主从
     */
    @TableField("f_field_rule")
    private Integer fieldRule;
    
    /**
     * 绑定表格Id
     */
    @TableField("f_bind_table")
    private String bindTable;
    
    /**
     * 子表规则key
     */
    @TableField("f_child_table_key")
    private String childTableKey;
    
}
