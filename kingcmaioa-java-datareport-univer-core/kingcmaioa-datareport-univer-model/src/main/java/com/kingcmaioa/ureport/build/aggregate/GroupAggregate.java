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
package com.kingcmaioa.ureport.build.aggregate;

import com.kingcmaioa.enums.UniverDataEnum;
import com.kingcmaioa.ureport.build.BindData;
import com.kingcmaioa.ureport.build.Context;
import com.kingcmaioa.ureport.definition.value.DatasetValue;
import com.kingcmaioa.ureport.model.Cell;
import com.kingcmaioa.ureport.utils.DataUtils;

import java.text.Collator;
import java.util.*;
import java.util.stream.Collectors;


public class GroupAggregate extends Aggregate {
    @Override
    public List<BindData> aggregate(DatasetValue expr, Cell cell, Context context) {
        List<Map<String, Object>> objList = DataUtils.fetchData(cell, context, expr.getDatasetName());
        return aggregate(expr, objList);
    }

    protected List<BindData> aggregate(DatasetValue expr, List<Map<String, Object>> dataList) {
        String groupType = expr.getGroupType();
        String property = expr.getProperty();
//        List<Map<String, Object>> dataList = expr.getSort()==null?objList:DataUtils.orderDataList(objList, expr.getSort());
        List<BindData> list = Objects.equals(UniverDataEnum.adjacent.getName(), groupType) ? doAdjacentAggregate(expr, dataList) : doAggregate(expr, dataList);
        if (list.isEmpty()) {
            List<Map<String, Object>> rowList = new ArrayList<>();
            rowList.add(new HashMap<>());
            BindData bindData = new BindData();
            bindData.setValue("");
            bindData.setDataList(rowList);
            list.add(bindData);
        }
        return list;
    }

    protected List<BindData> doAggregate(DatasetValue expr, List<Map<String, Object>> dataList) {
        List<BindData> list = new ArrayList<>();
        String property = expr.getProperty();
        Map<Object, List<Map<String, Object>>> map = new LinkedHashMap<>();
        for (Map<String, Object> obj : dataList) {
            List<Map<String, Object>> rowList = new ArrayList<>();
            Object value = obj.get(property) != null ? obj.get(property) : "";
            if (map.containsKey(value)) {
                rowList = map.get(value);
            }
            rowList.add(obj);
            map.put(value, rowList);
        }
        for (Object key : map.keySet()) {
            BindData bindData = new BindData();
            bindData.setValue(key);
            bindData.setDataList(map.get(key));
            list.add(bindData);
        }
        return list;
    }

    protected List<BindData> doAdjacentAggregate(DatasetValue expr, List<Map<String, Object>> objList) {
        List<BindData> list = new ArrayList<>();
        String property = expr.getProperty();
        Map<Integer, List<Map<String, Object>>> map = new HashMap<>();
        Map<Integer, Object> mapValue = new HashMap<>();
        int num = 0;
        Object data = "";
        for (int i = 0; i < objList.size(); i++) {
            Map<String, Object> obj = objList.get(i);
            Object value = obj.get(property) != null ? obj.get(property) : "";
            if (!Objects.equals(value, data)) {
                data = value;
                num = i;
            }
            List<Map<String, Object>> rowList = map.get(num) != null ? map.get(num) : new ArrayList<>();
            rowList.add(obj);
            map.put(num, rowList);
            mapValue.put(num, value);
        }
        List<Integer> numList = new ArrayList<>(mapValue.keySet()).stream().sorted(Comparator.naturalOrder()).collect(Collectors.toList());
        for (Integer key : numList) {
            BindData bindData = new BindData();
            bindData.setValue(mapValue.get(key));
            bindData.setDataList(map.get(key));
            list.add(bindData);
        }
        return list;
    }

}
