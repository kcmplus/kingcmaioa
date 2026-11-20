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
package com.kingcmaioa.model;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.io.Serializable;
import java.util.List;


/**
 *
 * BaseTenant模型
 * @版本： V3.1.0
 * @版权： 高玥贸易有限公司（https://www.kcm123.com）
 * @作者： KINGCMAIOA开发平台组
 * @日期： 2020-12-17 16:09:07
 */
@Data
public class TenantCrForm implements Serializable {
    @NotNull(message = "租户号不能为空")
    @Schema(description ="租户号")
    private String enCode;

    @NotNull(message = "姓名不能为空")
    @Schema(description ="姓名")
    private String fullName;

    @NotNull(message = "账号额度不能为空")
    @Schema(description ="账号额度")
    private Long accountNum;
    @Schema(description ="类型")
    private Integer type;
    @Schema(description ="排序")
    private Long sortCode;
    @Schema(description ="状态")
    private Integer enabledMark;
    @Schema(description ="说明")
    private String description;
    @Schema(description ="连接驱动")
    private String dbType;
    @NotNull(message = "起始时间不能为空")
    @Schema(description ="起始时间")
    private Long startTime;
    @NotNull(message = "过期时间不能为空")
    @Schema(description ="过期时间")
    private Long endTime;
    @Schema(description ="连接配置")
    private List<TenantLinkModel> linkList;
    @Schema(description ="联系人信息")
    private UserInfoJsonModel userInfoJson;
    @Schema(description ="UnitInfoJsonModel")
    private UnitInfoJsonModel unitInfoJson;
}
