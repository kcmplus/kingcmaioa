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
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class EmployeeCrForm {
    
    @NotBlank(message = "必填")
    @Schema(description = "姓名")
    private String fullName;
    
    @NotBlank(message = "必填")
    @Schema(description = "工号")
    private String enCode;
    
    @NotBlank(message = "必填")
    @Schema(description = "性别")
    private String gender;
    
    @NotBlank(message = "必填")
    @Schema(description = "部门")
    private String departmentName;
    
    @NotBlank(message = "必填")
    @Schema(description = "岗位")
    private String positionName;
    
    @Schema(description = "用工性质")
    private String workingNature;
    
    @NotBlank(message = "必填")
    @Schema(description = "身份证号")
    private String idNumber;
    
    @NotBlank(message = "必填")
    @Schema(description = "联系电话")
    private String telephone;
    
    @Schema(description = "参加工作")
    private long attendWorkTime;
    
    @Schema(description = "出生年月")
    private long birthday;
    
    @Schema(description = "最高学历")
    private String education;
    
    @Schema(description = "所学专业")
    private String major;
    
    @Schema(description = "毕业院校")
    private String graduationAcademy;
    
    @Schema(description = "毕业时间")
    private long graduationTime;
}
