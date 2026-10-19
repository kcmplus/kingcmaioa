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

import cn.hutool.core.collection.CollUtil;
import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import io.swagger.v3.oas.annotations.media.Schema;
import com.kingcmaioa.base.model.enums.DataItfTypeEnum;
import com.kingcmaioa.constant.KeyConst;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/**
 * 数据集fieldJson字段模型
 *
 * @author KINGCMAIOA开发平台组
 * @version v7.0.0
 * @copyright 高玥贸易有限公司
 * @date 2026/3/27 15:57:29
 */
@Slf4j
@Data
@Schema(description = "返回对象")
public class FieldJsonModel {
    
    @Schema(description = "固定格式字段")
    private List<DataFieldModel> formatFields;
    
    @Schema(description = "配置字段")
    private List<DataFieldModel> fields;
    
    @Schema(description = "数据字段(取值位置)")
    private String dataKey;
    
    @Schema(description = "总数字段(取值位置)")
    private String totalKey;
    
    @Schema(description = "返回结果是否数组：1-是，0（其他）-否")
    private Integer isList;
    
    public static FieldJsonModel getInstance(boolean isList, boolean hasPage) {
        FieldJsonModel model = new FieldJsonModel();
        List<DataFieldModel> responseData = new ArrayList<>();
        responseData.add(new DataFieldModel(KeyConst.CODE, DataItfTypeEnum.INT.getName(), "运行结果的代码"));
        responseData.add(new DataFieldModel(KeyConst.MSG, DataItfTypeEnum.VARCHAR.getName(), "运行结果的信息输出"));
        DataFieldModel dataModel = new DataFieldModel(KeyConst.DATA, DataItfTypeEnum.OBJECT.getName(), "返回数据");
        if (isList) {
            List<DataFieldModel> dataList = new ArrayList<>();
            DataFieldModel listModel = new DataFieldModel("list", DataItfTypeEnum.LIST.getName(), "数组数据");
            listModel.setDataMark(true);
            dataList.add(listModel);
            //分页对象
            if (hasPage) {
                DataFieldModel pageModel = new DataFieldModel("pagination", DataItfTypeEnum.OBJECT.getName(),
                        "分页属性");
                List<DataFieldModel> pageList = new ArrayList<>();
                pageList.add(new DataFieldModel("currentPage", DataItfTypeEnum.INT.getName(), "分页-页码"));
                pageList.add(new DataFieldModel("pageSize", DataItfTypeEnum.INT.getName(), "分页-每页条数"));
                DataFieldModel totalModel = new DataFieldModel("total", DataItfTypeEnum.INT.getName(), "分页-总数");
                totalModel.setTotalMark(true);
                pageList.add(totalModel);
                pageModel.setChildren(pageList);
                dataList.add(pageModel);
                model.setTotalKey("data,pagination");
            }
            
            dataModel.setChildren(dataList);
            model.setDataKey("data,list");
        } else {
            dataModel.setDataMark(true);
            model.setDataKey("data");
        }
        responseData.add(dataModel);
        model.setFormatFields(responseData);
        return model;
    }
    
    /**
     * 数组返回对象
     *
     * @param dataStr 数据json字符串
     * @param isList  返回数据：true-数组，false-map
     */
    public static FieldJsonModel getResListOrMap(String dataStr, boolean isList) {
        FieldJsonModel model = getInstance(isList, true);
        List<DataFieldModel> fieldList = new ArrayList<>();
        if (isList) {
            try {
                JSONObject obj = JSON.parseObject(dataStr);
                JSONArray arr = obj.getJSONArray("list");
                if (CollUtil.isNotEmpty(arr)) {
                    arr.getJSONObject(0).keySet().forEach(t -> fieldList.add(new DataFieldModel(t)));
                }
            } catch (Exception e) {
                log.debug("list返回对象解析异常：{}", e.getMessage());
            }
            model.setDataKey("data.list");
            model.setTotalKey("data.pagination");
        } else {
            try {
                JSONObject data = JSON.parseObject(dataStr);
                if (!data.isEmpty()) {
                    data.keySet().forEach(t -> fieldList.add(new DataFieldModel(t)));
                }
            } catch (Exception e) {
                log.debug("map返回对象解析异常：{}", e.getMessage());
            }
            model.setDataKey("data");
        }
        model.setFields(fieldList);
        return model;
    }
    
    /**
     * 获取数据接口返回结果
     *
     * @param res
     * @return
     */
    public static FieldJsonModel getApiRes(Object res) {
        FieldJsonModel model = new FieldJsonModel();
        model.setFormatFields(parseToTree(res));
        if (Objects.nonNull(res) && res instanceof List) {
            model.setIsList(1);
        }
        return model;
    }
    
    /**
     * 递归组装树形
     *
     * @param rootObj
     * @return
     */
    private static List<DataFieldModel> parseToTree(JSONObject rootObj) {
        if (rootObj == null || rootObj.isEmpty()) {
            return new ArrayList<>();
        }
        
        List<DataFieldModel> result = new ArrayList<>();
        Set<String> keys = rootObj.keySet();
        for (String key : keys) {
            if (key == null) {
                continue;
            }
            DataFieldModel node = new DataFieldModel(key);
            Object value = rootObj.get(key);
            
            // 只有遇到 JSONObject 才递归解析
            if (value instanceof JSONObject) {
                node.setFieldName("对象数据");
                List<DataFieldModel> children = parseToTree((JSONObject) value);
                if (!children.isEmpty()) {
                    node.setChildren(children);
                }
            }
            // 只有遇到 JSONArray 解析一组数据不再递归
            if (value instanceof JSONArray) {
                node.setFieldName("数组数据");
                List<DataFieldModel> childList = new ArrayList<>();
                JSONArray childArr = rootObj.getJSONArray(key);
                if (!childArr.isEmpty()) {
                    JSONObject childJson = childArr.getJSONObject(0);
                    if (!childJson.isEmpty()) {
                        Set<String> childKeys = childJson.keySet();
                        for (String childKey : childKeys) {
                            DataFieldModel child = new DataFieldModel(childKey, DataItfTypeEnum.VARCHAR.getCode(),
                                    null);
                            childList.add(child);
                        }
                    }
                }
                if (!childList.isEmpty()) {
                    node.setChildren(childList);
                }
            }
            // 遇到数组或其他类型，不处理 children
            result.add(node);
        }
        return result;
    }
    
    /**
     * 递归组装树形
     *
     * @param obj
     * @return
     */
    private static List<DataFieldModel> parseToTree(Object obj) {
        if (Objects.isNull(obj)) {
            return new ArrayList<>();
        }
        List<DataFieldModel> result = new ArrayList<>();
        
        // 只有遇到 JSONObject 才递归解析
        if (obj instanceof JSONObject) {
            JSONObject rootObj = (JSONObject) obj;
            result.addAll(parseToTree(rootObj));
        }
        // 只有遇到 JSONArray 解析一组数据不再递归
        if (obj instanceof JSONArray) {
            JSONArray childArr = (JSONArray) obj;
            if (!childArr.isEmpty()) {
                JSONObject childJson = childArr.getJSONObject(0);
                if (!childJson.isEmpty()) {
                    Set<String> childKeys = childJson.keySet();
                    for (String childKey : childKeys) {
                        DataFieldModel child = new DataFieldModel(childKey, DataItfTypeEnum.VARCHAR.getCode(), null);
                        result.add(child);
                    }
                }
            }
        }
        return result;
    }
}
