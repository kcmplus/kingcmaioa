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
package com.kingcmaioa.model.report;

import io.swagger.v3.oas.annotations.media.Schema;
import com.kingcmaioa.model.data.DataSetInfo;
import lombok.Data;

import java.util.List;

/**
 * @author ：KINGCMAIOA开发平台组
 * @version: V3.1.0
 * @copyright 高玥贸易有限公司
 * @date ：2024/5/11 下午4:35
 */
@Data
@Schema(description = "基础信息")
public class ReportCrForm {

    @Schema(description = "主键id")
    private String id;

    @Schema(description = "应用编码")
    private String systemId;


    @Schema(description = "名称")
    private String fullName;

    @Schema(description = "编码")
    private String enCode;

    @Schema(description = "分类")
    private String category;

    @Schema(description = "排序")
    private Long sortCode;

    @Schema(description = "说明")
    private String description;

    @Schema(description = "模板内容")
    private String cells;

    @Schema(description = "模板内容")
    private String snapshot;

    @Schema(description = "模板内容")
    private String queryList;

    @Schema(description = "模板内容")
    private String convertConfig;

    @Schema(description = "模板内容")
    private String sortList;

    @Schema(description = "导出")
    private Integer allowExport;

    @Schema(description = "打印")
    private Integer allowPrint;

    @Schema(description = "是否支持水印")
    private Integer allowWatermark;

    @Schema(description = "水印配置")
    private String watermarkConfig;

    @Schema(description = "分栏配置")
    private String columnList;

    @Schema(description = "数据集")
    private List<String> dataSetList;
}
