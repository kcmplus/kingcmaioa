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
package com.kingcmaioa.base.model.print;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.util.List;

/**
 * 打印模板-数据传输对象
 *
 * @author KINGCMAIOA开发平台组 YY
 * @version V3.2.0
 * @copyright 高玥贸易有限公司
 * @date 2024-09-30
 */
@Data
@Schema(description = "打印表单基础信息")
public class PrintDevFormDTO {
    
    @Schema(description = "主键id")
    private String id;
    
    @NotBlank(message = "打印名称必填")
    @Schema(description = "打印名称")
    private String fullName;
    
    @Schema(description = "打印编码")
    private String enCode;
    
    @NotBlank(message = "打印分类必填")
    @Schema(description = "打印分类")
    private String category;
    
    @Schema(description = "打印排序")
    private Long sortCode;
    
    @Schema(description = "打印说明")
    private String description;
    
    @Schema(description = "模板内容")
    private String printTemplate;
    
    @Schema(description = "数据集id列表")
    private List<String> dataSetList;
    
    @Schema(description = "转换配置")
    private String convertConfig;
    
    @Schema(description = "全局配置")
    private String globalConfig;
    
    @Schema(description = "通用-将该模板设为通用(0-表单用，1-业务打印模板用)")
    private Integer commonUse;
    
    @Schema(description = "发布范围：1-公开，2-权限设置")
    private Integer visibleType;
    
    @Schema(description = "图标")
    private String icon;
    
    @Schema(description = "图标颜色")
    private String iconBackground;
    
    @Schema(description = "系统id")
    private String systemId;
    
    @Schema(description = "模板查询json")
    private String queryList;
}
