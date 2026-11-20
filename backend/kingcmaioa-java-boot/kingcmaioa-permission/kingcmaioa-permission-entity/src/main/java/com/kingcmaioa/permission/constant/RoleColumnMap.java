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
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class RoleColumnMap {
    
    private static final Map<String, String> KEY_MAP = new LinkedHashMap<>();
    
    static {
        KEY_MAP.put(KeyConst.FULL_NAME, "角色名称");
        KEY_MAP.put(KeyConst.EN_CODE, "角色编码");
        KEY_MAP.put(KeyConst.GLOBAL_MARK, "角色类型");
        KEY_MAP.put(KeyConst.ORGANIZE_ID, "所属组织");
        KEY_MAP.put(KeyConst.ENABLED_MARK, "状态");
        KEY_MAP.put(KeyConst.SORT_CODE, "排序");
        KEY_MAP.put(KeyConst.DESCRIPTION, "说明");
    }
    
    @Getter
    private final String excelName = "角色信息";
    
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
        List<String> requireFields = Arrays.asList(KeyConst.FULL_NAME, KeyConst.EN_CODE, KeyConst.GLOBAL_MARK,
                KeyConst.ENABLED_MARK);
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
        map.put(KeyConst.ORGANIZE_ID, "公司名称/公司名称1/部门名称");
        list.add(map);
        return list;
    }
    
}
