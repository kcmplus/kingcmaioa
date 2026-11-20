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
package com.kingcmaioa.base.model.visualkit;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 表单套件列表信息
 *
 * @author KINGCMAIOA开发平台组
 * @version v5.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/8/22 11:20:49
 */
@Data
@Schema(description = "套件列表信息")
public class VisualKitVo {
    
    @Schema(description = "id")
    private String id;
    
    @Schema(description = "名称")
    private String fullName;
    
    @Schema(description = "编码")
    private String enCode;
    
    @Schema(description = "分类（数据字典）")
    private String category;
    
    @Schema(description = "图标")
    private String icon;
    
    @Schema(description = "创建时间")
    private Long creatorTime;
    
    @Schema(description = "创建人")
    private String creatorUser;
    
    @Schema(description = "创建人id")
    private String creatorUserId;
    
    @Schema(description = "修改时间")
    private Long lastModifyTime;
    
    @Schema(description = "修改人")
    private String lastModifyUser;
    
    @Schema(description = "修改人id")
    private String lastModifyUserId;
    
    @Schema(description = "排序")
    private Long sortCode;
    
    @Schema(description = "状态：0-禁用，1-启用")
    private Integer enabledMark;
}
