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
package com.kingcmaioa.flowable.model.util;

import cn.hutool.core.util.ObjectUtil;
import com.kingcmaioa.constant.KingcmaioaConst;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.StringUtil;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 事件数据添加
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/8/20 8:49
 */
public class FlowContextHolder {
    
    // 子流程表单数据
    private static final ThreadLocal<Map<String, Map<String, Object>>> CHILD_DATA = new ThreadLocal<>();
    
    // 保存表单的Key集合
    private static final ThreadLocal<List<String>> WRITE_ID_LIST = new ThreadLocal<>();
    
    // 表单权限
    private static final ThreadLocal<Map<String, List<Map<String, Object>>>> FORM_OPERATES_DATA = new ThreadLocal<>();
    
    private FlowContextHolder() {
    }
    
    /**
     * 获取数据
     */
    public static Map<String, Map<String, Object>> getAllData() {
        return CHILD_DATA.get() != null ? CHILD_DATA.get() : new HashMap<>();
    }
    
    /**
     * 获取保存的Key集合
     */
    public static List<String> getWriteIdList() {
        return WRITE_ID_LIST.get() != null ? WRITE_ID_LIST.get() : new ArrayList<>();
    }
    
    /**
     * 清除数据
     */
    public static void clear() {
        CHILD_DATA.remove();
        WRITE_ID_LIST.remove();
        FORM_OPERATES_DATA.remove();
    }
    
    /**
     * 添加数据
     */
    public static void addChildData(String taskId, String formId, Map<String, Object> parameterMap,
            List<Map<String, Object>> formOperates, boolean isWrite) {
        if (StringUtil.isNotEmpty(taskId) && StringUtil.isNotEmpty(formId)) {
            Map<String, Map<String, Object>> map = CHILD_DATA.get() != null ? CHILD_DATA.get() : new HashMap<>();
            String key = taskId + KingcmaioaConst.SIDE_MARK + formId;
            map.put(key, JsonUtil.entityToMap(parameterMap));
            CHILD_DATA.set(map);
            Map<String, List<Map<String, Object>>> formMap =
                    FORM_OPERATES_DATA.get() != null ? FORM_OPERATES_DATA.get() : new HashMap<>();
            if (ObjectUtil.isEmpty(formMap.get(key))) {
                formMap.put(key, formOperates);
                FORM_OPERATES_DATA.set(formMap);
            }
            if (isWrite) {
                List<String> writeList = getWriteIdList();
                writeList.add(key);
                WRITE_ID_LIST.set(writeList);
            }
        }
    }
    
    /**
     * 获取权限
     */
    public static Map<String, List<Map<String, Object>>> getFormOperates() {
        return FORM_OPERATES_DATA.get() != null ? FORM_OPERATES_DATA.get() : new HashMap<>();
    }
    
    /**
     * 删除数据
     */
    public static void delete(String taskId, String formId) {
        Map<String, Map<String, Object>> data = CHILD_DATA.get() != null ? CHILD_DATA.get() : new HashMap<>();
        String key = taskId + KingcmaioaConst.SIDE_MARK + formId;
        data.remove(key);
        CHILD_DATA.set(data);
    }
    
    /**
     * 删除权限
     */
    public static void deleteFormOperator() {
        FORM_OPERATES_DATA.remove();
    }
    
}
