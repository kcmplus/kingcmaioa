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

import com.baomidou.mybatisplus.annotation.FieldStrategy;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 岗位信息
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024-09-26 上午9:18
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName("base_position")
public class PositionEntity extends PermissionEntityBase {
    
    /**
     * 是否默认岗位（0-否，1-是）
     */
    @TableField("F_DEFAULT_MARK")
    private Integer defaultMark;
    
    /**
     * 责任人
     */
    @TableField(value = "F_DUTY_USER", updateStrategy = FieldStrategy.ALWAYS)
    private String dutyUser;
    
    /**
     * 岗位类型
     */
    @TableField("F_TYPE")
    private String type;
    
    /**
     * 机构主键
     */
    @TableField("F_ORGANIZE_ID")
    private String organizeId;
    
    /**
     * 父级岗位
     */
    @TableField(value = "F_PARENT_ID", updateStrategy = FieldStrategy.ALWAYS)
    private String parentId;
    
    /**
     * 岗位树形
     */
    @TableField("F_POSITION_ID_TREE")
    private String positionIdTree;
    
    /**
     * 岗位约束(0-关闭，1启用)
     */
    @TableField("F_IS_CONDITION")
    private Integer isCondition;
    
    /**
     * 约束内容
     */
    @TableField("F_CONDITION_JSON")
    private String conditionJson;
}
