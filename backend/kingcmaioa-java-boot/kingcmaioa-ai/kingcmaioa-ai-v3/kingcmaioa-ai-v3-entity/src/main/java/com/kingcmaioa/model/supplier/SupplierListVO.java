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
package com.kingcmaioa.model.supplier;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.Date;

@Data
@Schema(description = "模型")
public class SupplierListVO {
    
    /**
     * 主键
     */
    @Schema(description = "主键")
    private String id;
    
    /**
     * 名称
     */
    @Schema(description = "名称")
    private String fullName;
    
    /**
     * 编码
     */
    @Schema(description = "编码")
    private String enCode;
    
    /**
     * 图标
     */
    @Schema(description = "图标")
    private String icon;
    
    /**
     * 创建人
     */
    @Schema(description = "创建人")
    private String creatorUserId;
    
    /**
     * 创建时间
     */
    @Schema(description = "创建时间")
    private Date creatorTime;
    
}
