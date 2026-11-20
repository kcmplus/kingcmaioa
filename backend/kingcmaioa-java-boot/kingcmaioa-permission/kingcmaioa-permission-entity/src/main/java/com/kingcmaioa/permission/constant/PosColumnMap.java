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
package com.kingcmaioa.permission.constant;

import com.kingcmaioa.constant.KeyConst;
import com.kingcmaioa.model.ExcelColumnAttr;
import lombok.Getter;
import org.apache.poi.ss.usermodel.IndexedColors;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class PosColumnMap {
    
    //岗位约束类型
    private static final Map<Integer, String> CONSTRAINT_TYPE_MAP = new LinkedHashMap<>();
    
    public static final Map<Integer, String> CONSTRAINT_TYPE = Collections.unmodifiableMap(CONSTRAINT_TYPE_MAP);
    
    private static final Map<String, String> KEY_MAP = new LinkedHashMap<>();
    
    static {
        CONSTRAINT_TYPE_MAP.put(0, "互斥约束");
        CONSTRAINT_TYPE_MAP.put(1, "基数约束");
        CONSTRAINT_TYPE_MAP.put(2, "先决约束");
        
        KEY_MAP.put(KeyConst.ORGANIZE_ID, "所属组织");
        KEY_MAP.put(KeyConst.PARENT_ID, "上级岗位");
        KEY_MAP.put(KeyConst.FULL_NAME, "岗位名称");
        KEY_MAP.put(KeyConst.EN_CODE, "岗位编码");
        KEY_MAP.put(KeyConst.IS_CONDITION, "岗位约束");
        KEY_MAP.put(KeyConst.CERTIFICATES_TYPE, "约束类型");
        KEY_MAP.put(KeyConst.MUTUAL_EXCLUSION, "互斥岗位");
        KEY_MAP.put(KeyConst.USER_NUM, "用户基数");
        KEY_MAP.put(KeyConst.PERMISSION_NUM, "权限基数");
        KEY_MAP.put(KeyConst.PREREQUISITE, "先决岗位");
        KEY_MAP.put(KeyConst.SORT_CODE, "排序");
        KEY_MAP.put(KeyConst.DESCRIPTION, "说明");
    }
    
    @Getter
    private final String excelName = "岗位信息";
    
    /**
     * 根据类型获取excel表头字段
     *
     */
    public Map<String, String> getColumnByType(Integer type) {
        return type == null || type == 0 ? KEY_MAP : new LinkedHashMap<>();
    }
    
    /**
     * 获取字段列表
     *
     */
    public List<ExcelColumnAttr> getFieldsModel(boolean isError) {
        List<ExcelColumnAttr> models = new ArrayList<>();
        //异常原因
        if (isError) {
            ExcelColumnAttr attr = ExcelColumnAttr.builder().key("errorsInfo").name("异常原因").build();
            models.add(attr);
        }
        List<String> requireFields = Arrays.asList(KeyConst.ORGANIZE_ID, KeyConst.FULL_NAME);
        for (Map.Entry<String, String> keyItem : KEY_MAP.entrySet()) {
            String key = keyItem.getKey();
            ExcelColumnAttr attr = ExcelColumnAttr.builder().key(key).name(keyItem.getValue()).build();
            if (requireFields.contains(key)) {
                attr.setRequire(true);
                attr.setFontColor(IndexedColors.RED.getIndex());
            }
            models.add(attr);
        }
        return models;
    }
    
    /**
     * 获取默认值
     */
    public List<Map<String, Object>> getDefaultList() {
        List<Map<String, Object>> list = new ArrayList<>();
        Map<String, Object> map = new HashMap<>();
        //所属组织
        map.put(KeyConst.ORGANIZE_ID, "组织名称/编码");
        map.put(KeyConst.PARENT_ID, "岗位名称/编码");
        //约束类型
        String constraintType = String.join(",", PosColumnMap.CONSTRAINT_TYPE.values());
        map.put(KeyConst.CONSTRAINT_TYPE, constraintType + "：多选组合");
        map.put(KeyConst.MUTUAL_EXCLUSION, "岗位名称1/编码1,岗位名称2/编码2");
        map.put(KeyConst.PREREQUISITE, "岗位名称1/编码1,岗位名称2/编码2");
        list.add(map);
        return list;
    }
    
}
