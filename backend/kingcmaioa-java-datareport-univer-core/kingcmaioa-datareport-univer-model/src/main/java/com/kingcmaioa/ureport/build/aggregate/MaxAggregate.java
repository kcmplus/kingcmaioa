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

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;


public class MaxAggregate extends Aggregate {

    @Override
    public List<BindData> aggregate(DatasetValue expr, Cell cell, Context context) {
        List<Map<String, Object>> objList = DataUtils.fetchData(cell, context, expr.getDatasetName());
        return doAggregate(expr, cell, context, objList);
    }

    protected List<BindData> doAggregate(DatasetValue expr, Cell cell, Context context, List<Map<String, Object>> objList) {
        List<BigDecimal> bindDataList = DataUtils.dataList(expr, objList);
        if (bindDataList.isEmpty()) {
            bindDataList.add(new BigDecimal(0));
        }
        BigDecimal result = bindDataList.stream().reduce(bindDataList.get(0), BigDecimal::max);
        BindData bindData = new BindData();
        bindData.setDataList(objList);
        bindData.setValue(result.doubleValue());
        List<BindData> list = new ArrayList<>();
        list.add(bindData);
        return list;
    }

}
