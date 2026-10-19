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

@Data
public class EmployeeListVO {
    
    @Schema(description = "主鍵")
    private String id;
    
    @Schema(description = "工号")
    private String enCode;
    
    @Schema(description = "姓名")
    private String fullName;
    
    @Schema(description = "性别ID")
    private String gender;
    
    @Schema(description = "部门")
    private String departmentName;
    
    @Schema(description = "岗位")
    private String positionName;
    
    @Schema(description = "用工性质")
    private String workingNature;
    
    @Schema(description = "身份证")
    private String idNumber;
    
    @Schema(description = "联系电话")
    private String telephone;
    
    @Schema(description = "生日")
    private long birthday;
    
    @Schema(description = "参加工作时间")
    private long attendWorkTime;
    
    @Schema(description = "学历")
    private String education;
    
    @Schema(description = "所学专业")
    private String major;
    
    @Schema(description = "毕业院校")
    private String graduationAcademy;
    
    @Schema(description = "毕业时间")
    private long graduationTime;
    
    @Schema(description = "创建时间")
    private long creatorTime;
    
}
