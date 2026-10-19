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
package com.kingcmaioa.base.model.dataset.fieldmodel;

import io.swagger.v3.oas.annotations.media.Schema;
import com.kingcmaioa.util.RandomUtil;
import lombok.Data;

import java.util.List;

/**
 * 响应字段模型
 *
 * @author KINGCMAIOA开发平台组
 * @version v7.0.0
 * @copyright 高玥贸易有限公司
 * @date 2026/3/30 11:15:56
 */
@Data
public class DataFieldModel {
    
    @Schema(description = "主键id")
    private String id;
    
    @Schema(description = "参数名称")
    private String field;
    
    @Schema(description = "参数类型")
    private String dataType;
    
    @Schema(description = "列说明")
    private String fieldName;
    
    @Schema(description = "数据映射")
    private boolean dataMark = false;
    
    @Schema(description = "总数映射")
    private boolean totalMark = false;
    
    @Schema(description = "子数据")
    private List<DataFieldModel> children;
    
    public DataFieldModel(String field, String dataType, String fieldName) {
        this.id = RandomUtil.uuId();
        this.field = field;
        this.fieldName = fieldName;
        this.dataType = dataType;
    }
    
    public DataFieldModel(String field) {
        this.id = RandomUtil.uuId();
        this.field = field;
    }
}
