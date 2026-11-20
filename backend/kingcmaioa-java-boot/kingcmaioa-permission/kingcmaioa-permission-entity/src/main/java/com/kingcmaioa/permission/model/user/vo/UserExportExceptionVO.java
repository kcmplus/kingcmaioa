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
package com.kingcmaioa.permission.model.user.vo;

import cn.afterturn.easypoi.excel.annotation.Excel;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2024-12-18
 */
@Data
public class UserExportExceptionVO implements Serializable {
    
    @Excel(name = "账号", isImportField = "true")
    private String account;
    
    @Excel(name = "姓名", isImportField = "true")
    private String realName;
    
    /**
     * 性别
     */
    @Excel(name = "性别", isImportField = "true")
    private String gender;
    
    @Excel(name = "电子邮箱", isImportField = "true")
    private String email;
    
    /**
     * 组织
     */
    @Excel(name = "所属组织", isImportField = "true")
    private String organizeId;
    
    /**
     * 主管
     */
    @Excel(name = "直属主管", isImportField = "true")
    private String managerId;
    
    /**
     * 岗位
     */
    @Excel(name = "岗位", isImportField = "true")
    private String positionId;
    
    /**
     * 角色
     */
    @Excel(name = "角色", isImportField = "true")
    private String roleId;
    
    @Excel(name = "排序", isImportField = "true")
    private Long sortCode;
    
    @Excel(name = "状态", isImportField = "true")
    private String enabledMark;
    
    @Excel(name = "说明", isImportField = "true")
    private String description;
    
    @Excel(name = "民族", isImportField = "true")
    private String nation;
    
    @Excel(name = "籍贯", isImportField = "true")
    private String nativePlace;
    
    /**
     * 入职时间
     */
    @Excel(name = "入职时间", isImportField = "true")
    private String entryDate;
    
    @Excel(name = "证件类型", isImportField = "true")
    private String certificatesType;
    
    @Excel(name = "证件号码", isImportField = "true")
    private String certificatesNumber;
    
    @Excel(name = "文化程度", isImportField = "true")
    private String education;
    
    @Excel(name = "出生年月", isImportField = "true")
    private String birthday;
    
    @Excel(name = "办公电话", isImportField = "true")
    private String telePhone;
    
    @Excel(name = "办公座机", isImportField = "true")
    private String landline;
    
    @Excel(name = "手机号码", isImportField = "true")
    private String mobilePhone;
    
    @Excel(name = "紧急联系", isImportField = "true")
    private String urgentContacts;
    
    @Excel(name = "紧急电话", isImportField = "true")
    private String urgentTelePhone;
    
    @Excel(name = "通讯地址", isImportField = "true")
    private String postalAddress;
    
    @Excel(name = "职级", isImportField = "true")
    private String ranks;
    
    @Excel(name = "异常原因")
    private String errorsInfo;
    
    private List<UserExportExceptionVO> list;
}
