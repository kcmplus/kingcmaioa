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

import com.kingcmaioa.ureport.build.BindData;
import com.kingcmaioa.ureport.build.Context;
import com.kingcmaioa.ureport.definition.value.DatasetValue;
import com.kingcmaioa.ureport.model.Cell;
import com.kingcmaioa.ureport.utils.DataUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * @author ：KINGCMAIOA开发平台组
 * @version: V3.1.0
 * @copyright 高玥贸易有限公司
 * @date ：2024/9/13 下午5:17
 */
public class NoneAggregate extends Aggregate {

    @Override
    public List<BindData> aggregate(DatasetValue expr, Cell cell, Context context) {
        List<Map<String, Object>> objList = DataUtils.fetchData(cell, context, expr.getDatasetName());
        return doAggregate(expr, cell, context, objList);
    }

    protected List<BindData> doAggregate(DatasetValue expr, Cell cell, Context context, List<Map<String, Object>> objList) {
        List<String> dataList = new ArrayList<>();
        String property = expr.getProperty();
        List<Map<String, Object>> newObjList = DataUtils.orderDataList(objList, property);
        for (Map<String, Object> o : objList) {
            Object data = o.get(property);
            dataList.add(data != null ? data.toString() : "");
        }
        BindData bindData = new BindData();
        bindData.setDataList(newObjList);
        bindData.setValue(String.join(",", dataList));
        List<BindData> list = new ArrayList<>();
        list.add(bindData);
        return list;
    }


}
