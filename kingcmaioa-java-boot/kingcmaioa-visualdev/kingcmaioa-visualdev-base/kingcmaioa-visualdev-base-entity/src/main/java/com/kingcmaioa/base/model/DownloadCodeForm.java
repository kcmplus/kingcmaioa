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
package com.kingcmaioa.base.model;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(description = "下载代码表单")
public class DownloadCodeForm {
    
    @Schema(description = "所属模块")
    private String module;
    
    @Schema(description = "模块包名")
    private String modulePackageName;
    
    @Schema(description = "主功能备注")
    private String description;
    
    @Schema(description = "数据源id")
    private String dataSourceId;
    
    @Schema(description = "主表表名：用于文件夹创建")
    private String mainClassName;
    
    @Schema(description = "是否流程：0否，1-是")
    private Integer enableFlow;
    
    @Schema(description = "是否对比：-true,false")
    private boolean contrast = false;
}


