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
package com.kingcmaioa.base.util;

import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.exception.WorkFlowException;
import com.kingcmaioa.util.visiual.KingcmaioaKeyConsts;
import org.apache.commons.collections4.MapUtils;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

public class FormExecelUtils {
    
    FormExecelUtils() {
    }
    
    /**
     * 合并子表数据
     *
     */
    public static List<Map<String, Object>> dataMergeChildTable(List<Map<String, Object>> excelDataList,
            List<String> selectKey) throws WorkFlowException {
        List<Map<String, Object>> results = new ArrayList<>();
        Set<String> tablefield1 = selectKey.stream()
                .filter(s -> s.toLowerCase().startsWith(KingcmaioaKeyConsts.CHILD_TABLE_PREFIX))
                .map(s -> s.substring(0, s.indexOf("-")))
                .collect(Collectors.toSet());
        List<Map<String, Object>> allDataList = new ArrayList<>();
        
        for (int z = 0; z < excelDataList.size(); z++) {
            Map<String, Object> dataMap = new HashMap<>(16);
            Map<String, Object> m = excelDataList.get(z);
            Set<String> keySet = m.keySet();
            //取出的数据最后一行 不带行标签
            int resultsize;
            if (z == excelDataList.size() - 1) {
                resultsize = keySet.size();
            } else {
                resultsize = m.containsKey("excelRowNum") ? keySet.size() - 1 : keySet.size();
            }
            if (resultsize < selectKey.size()) {
                throw new WorkFlowException(MsgCode.VS407.get());
            }
            for (Map.Entry<String, Object> item : m.entrySet()) {
                String entryKey = item.getKey();
                Object o = item.getValue();
                if (entryKey.contains("excelRowNum")) {
                    continue;
                }
                String substring = entryKey.substring(entryKey.lastIndexOf("(") + 1, entryKey.lastIndexOf(")"));
                boolean contains = selectKey.contains(substring);
                if (!contains) {
                    throw new WorkFlowException(MsgCode.VS407.get());
                }
                dataMap.put(substring, o);
            }
            allDataList.add(dataMap);
        }
        
        //存放在主表数据的下标位置
        List<Map<String, List<Map<String, Object>>>> indexMap = new ArrayList<>();
        Map<String, List<Map<String, Object>>> childrenTabMap = new HashMap<>();
        for (String tab : tablefield1) {
            childrenTabMap.put(tab, new ArrayList<>());
        }
        
        for (int t = 0; t < allDataList.size(); t++) {
            boolean isLast = t == allDataList.size() - 1;
            //是否需要合并
            boolean needTogether = true;
            //这条数据是否需要添加
            boolean needAdd = true;
            Map<String, Object> dataMap = allDataList.get(t);
            //首条数据不合并
            if (t > 0) {
                List<Map.Entry<String, Object>> tablefield2 = dataMap.entrySet()
                        .stream()
                        .filter(e -> !e.getKey().toLowerCase().startsWith(KingcmaioaKeyConsts.CHILD_TABLE_PREFIX))
                        .collect(Collectors.toList());
                //如果除子表外都为空 则需要合并
                Map.Entry<String, Object> entry = tablefield2.stream()
                        .filter(ta -> ta.getValue() != null)
                        .findFirst()
                        .orElse(null);
                if (entry == null) {
                    needTogether = false;
                    needAdd = false;
                }
            }
            
            //合并子表里的字段
            for (String tab : tablefield1) {
                Map<String, Object> childObjMap = new HashMap<>(16);
                //该条数据下的子表字段
                List<Map.Entry<String, Object>> childList = dataMap.entrySet()
                        .stream()
                        .filter(e -> e.getKey().startsWith(tab))
                        .collect(Collectors.toList());
                for (Map.Entry<String, Object> entry : childList) {
                    String childFieldName = entry.getKey().replace(tab + "-", "");
                    childObjMap.put(childFieldName, entry.getValue());
                }
                List<Map<String, Object>> mapList = childrenTabMap.get(tab);
                if (MapUtils.isEmpty(childObjMap)) {
                    childObjMap = new HashMap<>();
                }
                mapList.add(childObjMap);
            }
            if (needTogether && t != 0) {
                Map<String, List<Map<String, Object>>> c = new HashMap<>(childrenTabMap);
                Map<String, List<Map<String, Object>>> b = new HashMap<>();
                
                for (String tab : tablefield1) {
                    //去掉最后一个 放到下条数据里
                    List<Map<String, Object>> mapList = c.get(tab);
                    if (mapList.isEmpty()) {
                        continue;
                    }
                    Map<String, Object> map = mapList.get(mapList.size() - 1);
                    List<Map<String, Object>> aList = new ArrayList<>();
                    aList.add(map);
                    childrenTabMap.put(tab, aList);
                    List<Map<String, Object>> newList = new ArrayList<>(mapList.subList(0, mapList.size() - 1));
                    b.put(tab, newList);
                }
                indexMap.add(b);
            }
            if (isLast) {
                indexMap.add(childrenTabMap);
            }
            if (needAdd) {
                Map<String, Object> m = new HashMap<>();
                for (Map.Entry<String, Object> entry : dataMap.entrySet()) {
                    if (!entry.getKey().contains("-")) {
                        m.put(entry.getKey(), entry.getValue());
                    }
                }
                results.add(m);
            }
        }
        
        //处理结果
        for (int r = 0; r < results.size(); r++) {
            Map<String, List<Map<String, Object>>> entry = indexMap.get(r);
            Map<String, Object> map = results.get(r);
            for (Map.Entry<String, List<Map<String, Object>>> entry1 : entry.entrySet()) {
                String tableField = entry1.getKey();
                List<Map<String, Object>> value1 = entry1.getValue();
                //子表移除空行
                List<Map<String, Object>> newChildList = new ArrayList<>();
                if (value1 != null && !value1.isEmpty()) {
                    for (Map<String, Object> item : value1) {
                        if (MapUtils.isNotEmpty(item) && item.values().stream().anyMatch(Objects::nonNull)) {
                            newChildList.add(item);
                        }
                    }
                }
                map.put(tableField, newChildList);
            }
            results.set(r, map);
        }
        return results;
    }
}
