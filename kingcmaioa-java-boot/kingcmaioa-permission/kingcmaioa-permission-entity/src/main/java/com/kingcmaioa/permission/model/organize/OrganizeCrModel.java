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
package com.kingcmaioa.permission.model.organize;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/3/12 15:31
 */
@Data
public class OrganizeCrModel {
    
    @NotBlank(message = "必填")
    @Schema(description = "公司简称")
    private String shortName;
    
    private String webSite;
    
    @NotBlank(message = "必填")
    @Schema(description = "所属行业")
    private String industry;
    
    private Long foundedTime;
    
    private String address;
    
    private String managerName;
    
    private String managerTelePhone;
    
    private String managerMobilePhone;
    
    private String manageEmail;
    
    private String bankName;
    
    private String bankAccount;
    
    private String businessscope;
    
    @NotBlank(message = "必填")
    @Schema(description = "公司性质")
    private String enterpriseNature;
    
    private String fax;
    
    private String telePhone;
    
}
