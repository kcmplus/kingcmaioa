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

import java.util.Date;

/**
 * 职员信息
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 *
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName("ext_employee")
public class EmployeeEntity extends SuperExtendEntity.SuperExtendDEEntity<String> {
    
    /**
     * 工号
     */
    @TableField("F_EN_CODE")
    private String enCode;
    
    /**
     * 姓名
     */
    @TableField("F_FULL_NAME")
    private String fullName;
    
    /**
     * 性别
     */
    @TableField("F_GENDER")
    private String gender;
    
    /**
     * 部门
     */
    @TableField("F_DEPARTMENT_NAME")
    private String departmentName;
    
    /**
     * 岗位
     */
    @TableField("F_POSITION_NAME")
    private String positionName;
    
    /**
     * 用工性质
     */
    @TableField("F_WORKING_NATURE")
    private String workingNature;
    
    /**
     * 身份证号
     */
    @TableField("F_ID_NUMBER")
    private String idNumber;
    
    /**
     * 联系电话
     */
    @TableField("F_TELEPHONE")
    private String telephone;
    
    /**
     * 参加工作
     */
    @TableField("F_ATTEND_WORK_TIME")
    private Date attendWorkTime;
    
    /**
     * 出生年月
     */
    @TableField("F_BIRTHDAY")
    private Date birthday;
    
    /**
     * 最高学历
     */
    @TableField("F_EDUCATION")
    private String education;
    
    /**
     * 所学专业
     */
    @TableField("F_MAJOR")
    private String major;
    
    /**
     * 毕业院校
     */
    @TableField("F_GRADUATION_ACADEMY")
    private String graduationAcademy;
    
    /**
     * 毕业时间
     */
    @TableField("F_GRADUATION_TIME")
    private Date graduationTime;
    
}
