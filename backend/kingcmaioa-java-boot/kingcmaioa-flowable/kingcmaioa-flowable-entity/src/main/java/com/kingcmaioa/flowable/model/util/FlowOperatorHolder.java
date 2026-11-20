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

import com.kingcmaioa.util.JsonUtil;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FlowOperatorHolder {
    
    // 审批人
    private static final ThreadLocal<List<FlowOperatorModel>> LIST = new ThreadLocal<>();
    
    private FlowOperatorHolder() {
    }
    
    /**
     * 获取审批人
     */
    public static List<FlowOperatorModel> getOperatorList() {
        return LIST.get() != null ? LIST.get() : new ArrayList<>();
    }
    
    /**
     * 添加审批人
     */
    public static void addOperator(FlowOperatorModel model, Map<String, Map<String, Object>> allData) {
        Map<String, Map<String, Object>> data = new HashMap<>();
        for (Map.Entry<String, Map<String, Object>> stringMapEntry : allData.entrySet()) {
            String key = stringMapEntry.getKey();
            Map<String, Object> dataValue = JsonUtil.entityToMap(allData.get(key));
            data.put(key, dataValue);
        }
        
        model.setAllData(data);
        List<FlowOperatorModel> list = LIST.get() != null ? LIST.get() : new ArrayList<>();
        list.add(model);
        LIST.set(list);
    }
    
    /**
     * 清除数据
     */
    public static void clear() {
        LIST.remove();
    }
    
}
