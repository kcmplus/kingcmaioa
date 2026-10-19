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
package com.kingcmaioa.flowable.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.kingcmaioa.base.entity.SuperExtendEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 流程发起用户信息
 *
 * @author KINGCMAIOAKINGCMAIOA开发组
 * @version 5.0.x
 * @since 2024/4/18 9:36
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName("workflow_launch_user")
public class LaunchUserEntity extends SuperExtendEntity<String> {
    
    /**
     * 组织主键
     */
    @TableField("f_organize_id")
    private String organizeId;
    
    /**
     * 岗位主键
     */
    @TableField("f_position_id")
    private String positionId;
    
    /**
     * 主管主键
     */
    @TableField("f_manager_id")
    private String managerId;
    
    /**
     * 下属用户
     */
    @TableField("f_subordinate")
    private String subordinate;
    
    /**
     * 任务主键
     */
    @TableField("f_task_id")
    private String taskId;
    
    /**
     * 公司下所有部门
     */
    @TableField("f_department")
    private String department;
    
    /**
     * 节点编码
     */
    @TableField("f_node_code")
    private String nodeCode;
    
    /**
     * 发起类型 1-任务发起 2-逐级发起
     */
    @TableField("f_type")
    private Integer type;
}
