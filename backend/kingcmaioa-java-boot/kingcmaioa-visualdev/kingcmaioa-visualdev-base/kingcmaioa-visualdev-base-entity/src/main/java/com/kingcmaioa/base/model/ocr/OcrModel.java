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
package com.kingcmaioa.base.model.ocr;

import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.v3.oas.annotations.media.Schema;
import com.kingcmaioa.base.model.ocr.model.BankCardModel;
import com.kingcmaioa.base.model.ocr.model.BusinessLicModel;
import com.kingcmaioa.base.model.ocr.model.DrivingLicModel;
import com.kingcmaioa.base.model.ocr.model.IdCardModel;
import com.kingcmaioa.base.model.ocr.model.InvoiceLicModel;
import com.kingcmaioa.base.model.ocr.model.TrainTicketModel;
import com.kingcmaioa.base.model.ocr.model.VehicleLicModel;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.util.wxutil.HttpUtil;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

/**
 * ocr解析模型父类
 *
 * @author KINGCMAIOA开发平台组
 * @version v6.1.0
 * @copyright 高玥贸易有限公司
 * @date 2025/7/29 16:58:47
 */
@Data
@Schema(description = "ocr解析模型父类")
@NoArgsConstructor
public class OcrModel {
    
    @JsonIgnore
    private String type;
    
    @JsonIgnore
    private List<String> strList;
    
    private String content;
    
    public static OcrModel get(String type) {
        OcrModel ocrModel = new OcrModel();
        if (OcrConstant.TEXT_OCR.equals(type)) {
            return ocrModel;
        }
        if (OcrConstant.BANK_CARD.equals(type)) {
            ocrModel = new BankCardModel();
        }
        if (OcrConstant.IDCARD_FRONT.equals(type) || OcrConstant.IDCARD_BACK.equals(type)) {
            ocrModel = new IdCardModel();
            ocrModel.setType(type);
            return ocrModel;
        }
        if (OcrConstant.BUSINESS_LICENSE.equals(type)) {
            ocrModel = new BusinessLicModel();
        }
        if (OcrConstant.INVOICE.equals(type)) {
            ocrModel = new InvoiceLicModel();
        }
        if (OcrConstant.DRIVING_LICENSE.equals(type)) {
            ocrModel = new DrivingLicModel();
        }
        if (OcrConstant.VEHICLE_LICENSE.equals(type)) {
            ocrModel = new VehicleLicModel();
        }
        if (OcrConstant.TRAIN_TICKET.equals(type)) {
            ocrModel = new TrainTicketModel();
        }
        return ocrModel;
    }
    
    public void getStrList(JSONObject obj) {
        List<String> list = new ArrayList<>();
        if (obj != null && obj.containsKey("status")) {
            JSONArray results = obj.getJSONArray("results");
            for (Object result : results) {
                JSONArray m = (JSONArray) result;
                for (Object n : m) {
                    JSONObject o = (JSONObject) n;
                    list.add(o.getString("text"));
                }
            }
        }
        strList = list;
    }
    
    public void extract(String url, JSONObject body) {
        JSONObject systemJson = this.getSystemJson(url, body);
        getStrList(systemJson);
        this.content = String.join("", strList);
    }
    
    public JSONObject getSystemJson(String url, JSONObject body) {
        JSONObject jsonObject = HttpUtil.httpRequest(url + "/predict/ocr_system", "POST", body.toJSONString());
        if (jsonObject == null) {
            throw new DataException("OCR服务器连接失败！");
        }
        return jsonObject;
    }
    
    public JSONObject getTableJson(String url, JSONObject body) {
        //structure_layout
        return HttpUtil.httpRequest(url + "/predict/structure_table", "POST", body.toJSONString());
    }
}
