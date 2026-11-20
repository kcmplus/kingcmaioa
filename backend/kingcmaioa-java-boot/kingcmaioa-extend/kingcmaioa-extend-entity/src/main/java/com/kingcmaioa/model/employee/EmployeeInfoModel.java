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

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Date;

/**
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 *
 */
@Data
public class EmployeeInfoModel {
    
    @Schema(description = "出生年月")
    private Date birthday;
    
    @Schema(description = "参加工作")
    private String attendWorkTime;
    
    @Schema(description = "创建时间")
    private Date creatorTime;
    
    @Schema(description = "创建用户")
    private String creatorUserId;
    
    @Schema(description = "删除标志")
    private String deleteMark;
    
    @Schema(description = "删除时间")
    private Date deleteTime;
    
    @Schema(description = "删除用户")
    private String deleteUserId;
    
    @Schema(description = "部门")
    private String departmentName;
    
    @Schema(description = "描述")
    private String description;
    
    @Schema(description = "最高学历")
    private String education;
    
    @Schema(description = "工号")
    private String enCode;
    
    @Schema(description = "有效标志")
    private Integer enabledMark;
    
    @Schema(description = "姓名")
    private String fullName;
    
    @Schema(description = "性别")
    private String gender;
    
    @Schema(description = "毕业院校")
    private String graduationAcademy;
    
    @Schema(description = "毕业时间")
    private Date graduationTime;
    
    @Schema(description = "自然主键")
    private String id;
    
    @Schema(description = "身份证号")
    private String idNumber;
    
    @Schema(description = "修改时间")
    private Date lastModifyTime;
    
    @Schema(description = "修改用户")
    private String lastModifyUserId;
    
    @Schema(description = "所学专业")
    private String major;
    
    @Schema(description = "岗位")
    private String positionName;
    
    @Schema(description = "排序")
    private String sortCode;
    
    @Schema(description = "联系电话")
    private String telephone;
    
    @Schema(description = "用工性质")
    private String workingNature;
}
