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
package com.kingcmaioa.base.model.ocr.model;

import io.swagger.v3.oas.annotations.media.Schema;
import com.kingcmaioa.base.model.ocr.OcrResModel;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Data
@Schema(description = "ocr解析发票模型（项目详情）")
@NoArgsConstructor
public class InvoiceDetail {
    
    @Schema(description = "发票明细-货物或应税劳务/服务名称")
    private String itemName;
    
    @Schema(description = "发票明细-规格型号")
    private String itemSpec;
    
    @Schema(description = "发票明细-单位")
    private String itemUnit;
    
    @Schema(description = "发票明细-数量")
    private String itemQuantity;
    
    @Schema(description = "发票明细-单价")
    private String itemUnitPrice;
    
    @Schema(description = "发票明细-金额")
    private String itemAmount;
    
    @Schema(description = "发票明细-税率")
    private String itemTaxRate;
    
    @Schema(description = "发票明细-税额")
    private String itemTaxAmount;
    
    public static List<InvoiceDetail> getList(Map<String, List<OcrResModel>> map) {
        List<OcrResModel> nameList = map.get("nameList") != null ? map.get("nameList") : new ArrayList<>();
        List<OcrResModel> typeList = map.get("typeList") != null ? map.get("typeList") : new ArrayList<>();
        List<OcrResModel> unitList = map.get("unitList") != null ? map.get("unitList") : new ArrayList<>();
        List<OcrResModel> numList = map.get("numList") != null ? map.get("numList") : new ArrayList<>();
        List<OcrResModel> priceList = map.get("priceList") != null ? map.get("priceList") : new ArrayList<>();
        List<OcrResModel> amountList = map.get("amountList") != null ? map.get("amountList") : new ArrayList<>();
        List<OcrResModel> rateList = map.get("rateList") != null ? map.get("rateList") : new ArrayList<>();
        List<OcrResModel> taxAmountList =
                map.get("taxAmountList") != null ? map.get("taxAmountList") : new ArrayList<>();
        List<InvoiceDetail> list = new ArrayList<>();
        if (priceList.size() == 1) {
            InvoiceDetail invoiceDetail = new InvoiceDetail();
            invoiceDetail.setItemName(nameList.stream().map(OcrResModel::getText).collect(Collectors.joining("")));
            invoiceDetail.setItemSpec(typeList.stream().map(OcrResModel::getText).collect(Collectors.joining("")));
            invoiceDetail.setItemUnit(unitList.stream().map(OcrResModel::getText).collect(Collectors.joining("")));
            invoiceDetail.setItemQuantity(numList.stream().map(OcrResModel::getText).collect(Collectors.joining("")));
            invoiceDetail.setItemUnitPrice(
                    priceList.stream().map(OcrResModel::getText).collect(Collectors.joining("")));
            invoiceDetail.setItemAmount(amountList.stream().map(OcrResModel::getText).collect(Collectors.joining("")));
            invoiceDetail.setItemTaxRate(rateList.stream().map(OcrResModel::getText).collect(Collectors.joining("")));
            invoiceDetail.setItemTaxAmount(
                    taxAmountList.stream().map(OcrResModel::getText).collect(Collectors.joining("")));
            list.add(invoiceDetail);
        } else if (priceList.size() > 1) {
            for (int i = 0; i < priceList.size(); i++) {
                OcrResModel ocrResModel = priceList.get(i);
                int y1 = ocrResModel.getY1() - 8;
                int y2;
                InvoiceDetail invoiceDetail = new InvoiceDetail();
                if (i + 1 < priceList.size()) {
                    OcrResModel nextModel = priceList.get(i + 1);
                    y2 = nextModel.getY1() - 8;
                } else {
                    y2 = 0;
                }
                invoiceDetail.setItemName(nameList.stream()
                        .filter(t -> y2 == 0 ? t.getY1() > y1 : (t.getY1() > y1 && t.getY1() < y2))
                        .map(OcrResModel::getText)
                        .collect(Collectors.joining("")));
                invoiceDetail.setItemSpec(typeList.stream()
                        .filter(t -> y2 == 0 ? t.getY1() > y1 : (t.getY1() > y1 && t.getY1() < y2))
                        .map(OcrResModel::getText)
                        .collect(Collectors.joining("")));
                invoiceDetail.setItemUnit(unitList.stream()
                        .filter(t -> y2 == 0 ? t.getY1() > y1 : (t.getY1() > y1 && t.getY1() < y2))
                        .map(OcrResModel::getText)
                        .collect(Collectors.joining("")));
                invoiceDetail.setItemQuantity(numList.stream()
                        .filter(t -> y2 == 0 ? t.getY1() > y1 : (t.getY1() > y1 && t.getY1() < y2))
                        .map(OcrResModel::getText)
                        .collect(Collectors.joining("")));
                invoiceDetail.setItemUnitPrice(priceList.stream()
                        .filter(t -> y2 == 0 ? t.getY1() > y1 : (t.getY1() > y1 && t.getY1() < y2))
                        .map(OcrResModel::getText)
                        .collect(Collectors.joining("")));
                invoiceDetail.setItemAmount(amountList.stream()
                        .filter(t -> y2 == 0 ? t.getY1() > y1 : (t.getY1() > y1 && t.getY1() < y2))
                        .map(OcrResModel::getText)
                        .collect(Collectors.joining("")));
                invoiceDetail.setItemTaxRate(rateList.stream()
                        .filter(t -> y2 == 0 ? t.getY1() > y1 : (t.getY1() > y1 && t.getY1() < y2))
                        .map(OcrResModel::getText)
                        .collect(Collectors.joining("")));
                invoiceDetail.setItemTaxAmount(taxAmountList.stream()
                        .filter(t -> y2 == 0 ? t.getY1() > y1 : (t.getY1() > y1 && t.getY1() < y2))
                        .map(OcrResModel::getText)
                        .collect(Collectors.joining("")));
                list.add(invoiceDetail);
            }
        }
        return list;
    }
}

