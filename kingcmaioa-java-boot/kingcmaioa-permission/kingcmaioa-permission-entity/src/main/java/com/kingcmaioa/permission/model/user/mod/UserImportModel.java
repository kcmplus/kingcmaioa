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
package com.kingcmaioa.permission.model.user.mod;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 导入模型
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2024-12-20
 */
@Data
public class UserImportModel implements Serializable {
    
    private String account;
    
    private String realName;
    
    private String organizeId;
    
    private String managerId;
    
    private String positionId;
    
    private String roleId;
    
    private String description;
    
    private String gender;
    
    private String nation;
    
    private String nativePlace;
    
    private String certificatesType;
    
    private String certificatesNumber;
    
    private String education;
    
    private Date birthday;
    
    private String telePhone;
    
    private String landline;
    
    private String mobilePhone;
    
    private String email;
    
    private String urgentContacts;
    
    private String urgentTelePhone;
    
    private String postalAddress;
    
    private Long sortCode;
    
    private Date entryDate;
    
    private Integer enabledMark;
    
    private String ranks;
}
