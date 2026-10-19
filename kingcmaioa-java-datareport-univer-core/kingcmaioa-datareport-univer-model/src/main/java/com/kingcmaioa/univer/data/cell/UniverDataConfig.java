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
package com.kingcmaioa.univer.data.cell;

import com.kingcmaioa.enums.CellDataEnum;
import com.kingcmaioa.enums.UniverDataEnum;
import com.kingcmaioa.enums.ZxingEnum;
import com.kingcmaioa.univer.zxing.UniverZxingModel;
import com.kingcmaioa.ureport.definition.value.AggregateType;
import lombok.Data;

/**
 * @author ：KINGCMAIOA开发平台组
 * @version: V3.1.0
 * @copyright 高玥贸易有限公司
 * @date ：2024/5/11 下午4:35
 */
@Data
public class UniverDataConfig {
    //dataSource
    private Integer col;
    private Integer row;
    private String sheet;
    private String type = CellDataEnum.text.name();
    private UniverDataConfig custom;
    private String field;
    //0.无 1.列表 2. 分组 3.汇总
    private Integer polymerizationType = 1;
    //汇总方式
    private String summaryType = AggregateType.sum.name();
    private String fillDirection = UniverDataEnum.cellDirection.getName();
    private String leftParentCellType = UniverDataEnum.cellNone.getName();
    private String leftParentCellCustomRowName;
    private String leftParentCellCustomColName;
    private String topParentCellType = UniverDataEnum.cellNone.getName();
    private String topParentCellCustomRowName;
    private String topParentCellCustomColName;
    //补充空白行
    private Boolean fillEmptyRows = false;
    private Integer fillEmptyNum = 1;
    //相邻连续分组
    private String groupType = UniverDataEnum.cellDefault.getName();
    //显示类型
    private String displayType = ZxingEnum.DEFAULT.getType();
    private UniverZxingModel qrCodeOption;
    private UniverZxingModel jsbarCodeOption;


    //echarts
    private String drawingId;
    private String unitId;
    private String subUnitId;
    private UniverDataConfig option;
    private String classifyNameField;
    private String seriesNameField;
    private String seriesDataField;
    private String maxField;

}
