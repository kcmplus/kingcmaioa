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
package com.kingcmaioa.model.employee;

import lombok.Data;

/**
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 *
 */
@Data
public class EmployeeExportVO {
    
    /**
     * 职员主键
     */
    private String id;
    
    /**
     * 工号
     */
    private String enCode;
    
    /**
     * 姓名
     */
    private String fullName;
    
    /**
     * 性别
     */
    private String gender;
    
    /**
     * 部门
     */
    private String departmentName;
    
    /**
     * 岗位
     */
    private String positionName;
    
    /**
     * 用工性质
     */
    private String workingNature;
    
    /**
     * 身份证号
     */
    private String idNumber;
    
    /**
     * 联系电话
     */
    private String telephone;
    
    /**
     * 参加工作
     */
    private String attendWorkTime;
    
    /**
     * 出生年月
     */
    private String birthday;
    
    /**
     * 最高学历
     */
    private String education;
    
    /**
     * 所学专业
     */
    private String major;
    
    /**
     * 毕业院校
     */
    private String graduationAcademy;
    
    /**
     * 毕业时间
     */
    private String graduationTime;
    
    /**
     * 描述
     */
    private String description;
    
    /**
     * 排序码
     */
    private Long sortCode;
    
    /**
     * 有效标志
     */
    private Integer enabledMark;
    
    /**
     * 创建时间
     */
    private String creatorTime;
    
    /**
     * 创建用户
     */
    private String creatorUserId;
    
    /**
     * 修改时间
     */
    private String lastModifyTime;
    
    /**
     * 修改用户
     */
    private String lastModifyUserId;
    
    /**
     * 删除标志
     */
    private Integer deleteMark;
    
    /**
     * 删除时间
     */
    private String deleteTime;
    
    /**
     * 删除用户
     */
    private String deleteUserId;
}
