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
import com.kingcmaioa.base.entity.VisualdevEntity;
import com.kingcmaioa.database.model.entity.DbLinkEntity;
import com.kingcmaioa.model.visualjson.FieLdsModel;
import com.kingcmaioa.model.visualjson.TableModel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "验证参数模型")
public class CheckFormModel {
    
    @Schema(description = "表单字段")
    private List<FieLdsModel> formFieldList;
    
    @Schema(description = "数据")
    private Map<String, Object> dataMap;
    
    @Schema(description = "连接")
    private DbLinkEntity linkEntity;
    
    @Schema(description = "表列表")
    private List<TableModel> tableModelList;
    
    @Schema(description = "表单信息")
    private VisualdevEntity visualdevEntity;
    
    @Schema(description = "表单id值")
    private String id;
    
    @Schema(description = "是否数据传递")
    @Builder.Default
    private Boolean isTransfer = false;
    
    @Schema(description = "是否外链")
    @Builder.Default
    private Boolean isLink = false;
}
