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
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 组织机构
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024-09-26 上午9:18
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName("base_organize")
public class OrganizeEntity extends PermissionEntityBase {
    
    /**
     * 机构上级
     */
    @TableField("F_PARENT_ID")
    private String parentId;
    
    /**
     * 机构分类
     */
    @TableField("F_CATEGORY")
    private String category;
    
    /**
     * 机构编号
     */
    @TableField("F_EN_CODE")
    private String enCode;
    
    /**
     * 机构名称
     */
    @TableField("F_FULL_NAME")
    private String fullName;
    
    /**
     * 责任岗位
     */
    @TableField("F_DUTY_POSITION")
    private String dutyPosition;
    
    /**
     * 机构主管
     */
    @TableField("F_MANAGER_ID")
    private String managerId;
    
    /**
     * 扩展属性
     */
    @TableField("F_PROPERTY_JSON")
    private String propertyJson;
    
    /**
     * 父级组织
     */
    @TableField("F_ORGANIZE_ID_TREE")
    private String organizeIdTree;
    
    /**
     * 机构路径全名
     */
    @TableField("F_ORG_NAME_TREE")
    private String orgNameTree;
}
