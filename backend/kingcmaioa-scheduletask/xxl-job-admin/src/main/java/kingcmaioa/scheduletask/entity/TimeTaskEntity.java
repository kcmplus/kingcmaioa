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
package com.kingcmaioa.scheduletask.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

/**
 * 任务调度实体类
 *
 * @author ：KINGCMAIOA开发平台组
 * @version: V3.1.0
 * @copyright 高玥贸易有限公司
 * @date ：2022/3/23 9:51
 */
@Data
@TableName("base_timetask")
public class TimeTaskEntity {
    /**
     * 定时任务主键
     */
    @TableId(value = "F_ID", type = IdType.ASSIGN_ID)
    private String id;

    /**
     * 任务编码
     */
    @TableField("F_ENCODE")
    private String enCode;

    /**
     * 任务名称
     */
    @TableField("F_FULLNAME")
    private String fullName;

    /**
     * 执行类型 1.接口 2.存储过程
     */
    @TableField("F_EXECUTETYPE")
    private String executeType;

    /**
     * 执行内容
     */
    @TableField("F_EXECUTECONTENT")
    private String executeContent;

    /**
     * 执行周期
     */
    @TableField("F_EXECUTECYCLEJSON")
    private String executeCycleJson;

    /**
     * 最后运行时间
     */
    @TableField("F_LASTRUNTIME")
    private Date lastRunTime;

    /**
     * 下次运行时间
     */
    @TableField("F_NEXTRUNTIME")
    private Date nextRunTime;

    /**
     * 运行次数
     */
    @TableField("F_RUNCOUNT")
    private Integer runCount;

    /**
     * 描述
     */
    @TableField("F_DESCRIPTION")
    private String description;

    /**
     * 排序码
     */
    @TableField("F_SORTCODE")
    private Long sortCode;

    /**
     * 有效标志
     */
    @TableField("F_ENABLEDMARK")
    private Integer enabledMark;

    /**
     * 创建时间
     */
    @TableField(value = "F_CREATORTIME")
    private Date creatorTime;

    /**
     * 创建用户
     */
    @TableField(value = "F_CREATORUSERID")
    private String creatorUserId;

    /**
     * 修改时间
     */
    @TableField(value = "F_LASTMODIFYTIME")
    private Date lastModifyTime;

    /**
     * 修改用户
     */
    @TableField(value = "F_LASTMODIFYUSERID")
    private String lastModifyUserId;

    /**
     * 删除标志
     */
    @TableField("F_DELETEMARK")
    private Integer deleteMark;

    /**
     * 删除时间
     */
    @TableField("F_DELETETIME")
    private Date deleteTime;

    /**
     * 删除用户
     */
    @TableField("F_DELETEUSERID")
    private String deleteUserId;

    /**
     * 删除用户
     */
    @TableField("F_EXECUTORNAME")
    private String executorName;

    /**
     * 删除用户
     */
    @TableField("F_TenantId")
    private String tenantId;

}
