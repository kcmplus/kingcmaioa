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
package com.kingcmaioa.base.model.dataset;

import io.swagger.v3.oas.annotations.media.Schema;
import com.kingcmaioa.base.model.dataset.fieldmodel.DataFieldModel;
import com.kingcmaioa.base.model.dataset.fieldmodel.FieldJsonModel;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.StringUtil;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

/**
 * 数据集弹窗控件列表
 *
 * @author KINGCMAIOA开发平台组
 * @version v7.0.0
 * @copyright 高玥贸易有限公司
 * @date 2026/3/30 11:16:58
 */
@Slf4j
@Data
@Schema(description = "数据集列表")
@AllArgsConstructor
@NoArgsConstructor
public class DataSetSelectVO {
    
    @Schema(description = "主键Id")
    private String id;
    
    @Schema(description = "分类")
    private String category;
    
    @Schema(description = "编码")
    private String enCode;
    
    @Schema(description = "接口名称")
    private String fullName;
    
    @Schema(description = "接口类型")
    private String type;
    
    @Schema(description = "返回类型")
    private String returnType;
    
    @Schema(description = "创建时间")
    private Long creatorTime;
    
    @Schema(description = "排序")
    private Long sortCode;
    
    @Schema(description = "状态(0-默认，禁用，1-启用)")
    private Integer enabledMark;
    
    @Schema(description = "分页字段")
    private Integer hasPage;
    
    @Schema(description = "请求参数")
    private String parameterJson;
    
    @Schema(description = "字段JSON")
    private String fieldJson;
    
    @Schema(description = "配置字段：fieldJson提取出的内容")
    private List<DataFieldModel> fields;
    
    public void initFileds() {
        if (StringUtil.isNotEmpty(fieldJson)) {
            try {
                FieldJsonModel fieldJsonModel = JsonUtil.getJsonToBean(fieldJson, FieldJsonModel.class);
                fields = fieldJsonModel.getFields();
            } catch (Exception e) {
                log.debug(e.getMessage());
            }
        }
    }
}
