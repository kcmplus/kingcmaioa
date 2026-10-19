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


@Data
public class TenantListVO {
    @Schema(description ="主键")
    private String id;
    @Schema(description ="姓名")
    private String fullName;
    @Schema(description ="租户号")
    private String enCode;
    @Schema(description ="域名")
    private String domainName;
    @Schema(description ="类型")
    private Integer type;
    @Schema(description ="起始时间")
    private Long startTime;
    @Schema(description ="过期时间")
    private Long endTime;
    @Schema(description ="注册时间")
    private Long creatorTime;
    @Schema(description ="最后修改时间")
    private Long lastModifyTime;
    @Schema(description ="排序")
    private Long sortCode;
    @Schema(description ="状态")
    private Integer enabledMark;
}
