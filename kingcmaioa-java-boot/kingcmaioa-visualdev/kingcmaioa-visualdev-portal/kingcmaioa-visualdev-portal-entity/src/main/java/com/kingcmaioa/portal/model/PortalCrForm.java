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
package com.kingcmaioa.portal.model;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2024-10-21 14:23:30
 */
@Data
@Schema(description = "门户创建表单")
public class PortalCrForm {
    
    @Schema(description = "名称")
    private String fullName;
    
    @Schema(description = "编码")
    private String enCode;
    
    @Schema(description = "是否启用")
    private Integer enabledMark;
    
    @Schema(description = "描述")
    private String description;
    
    @Schema(description = "表单数据json")
    private String formData;
    
    @Schema(description = "分类")
    private String category;
    
    @Schema(description = "排序")
    private Long sortCode;
    
    @Schema(description = "类型：0-门户设计,1-配置路径")
    private Integer type;
    
    @Schema(description = "配置路径")
    private String customUrl;
    
    @Schema(description = "链接路径")
    private String appCustomUrl;
    
    @Schema(description = "链接类型")
    private Integer linkType;
    
    @Schema(description = "锁定开关0-未锁定，1-锁定")
    private Integer enabledLock;
    
}
