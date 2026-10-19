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
package com.kingcmaioa.base.model.monitor;

import com.alibaba.fastjson2.annotation.JSONField;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class CpuModel {
    
    @Schema(description = "cpu名称")
    private String name;
    
    @Schema(description = "物理CPU个数")
    @JSONField(name = "package")
    private String packageName;
    
    @Schema(description = "CPU内核个数")
    private String core;
    
    @Schema(description = "内核个数")
    private int coreNumber;
    
    @Schema(description = "逻辑CPU个数")
    private String logic;
    
    @Schema(description = "CPU已用百分比")
    private String used;
    
    @Schema(description = "未用百分比")
    private String idle;
}
