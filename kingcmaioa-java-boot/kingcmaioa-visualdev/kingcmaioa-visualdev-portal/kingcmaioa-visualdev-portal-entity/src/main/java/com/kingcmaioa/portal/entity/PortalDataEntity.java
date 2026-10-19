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
package com.kingcmaioa.portal.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import com.kingcmaioa.base.entity.SuperEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * <p>
 *
 * </p>
 *
 * @author
 * @since 2023-04-19
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName("base_portal_data")
@Schema(description = "PortalData对象")
public class PortalDataEntity extends SuperEntity<String> implements Serializable {
    
    @Schema(description = "门户ID")
    @TableField("F_PORTAL_ID")
    private String portalId;
    
    @Schema(description = "PC:网页端 APP:手机端")
    @TableField("F_PLATFORM")
    private String platform;
    
    @Schema(description = "表单配置JSON")
    @TableField("F_FORM_DATA")
    private String formData;
    
    @Schema(description = "系统ID")
    @TableField("F_SYSTEM_ID")
    private String systemId;
    
    @Schema(description = "类型（mod：模型、custom：自定义）")
    @TableField("F_TYPE")
    private String type;
    
}
