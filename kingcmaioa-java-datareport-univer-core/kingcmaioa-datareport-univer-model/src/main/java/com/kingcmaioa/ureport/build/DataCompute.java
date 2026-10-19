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
package com.kingcmaioa.ureport.build;

import com.google.common.collect.ImmutableMap;
import com.kingcmaioa.ureport.compute.DatasetValueCompute;
import com.kingcmaioa.ureport.compute.SimpleValueCompute;
import com.kingcmaioa.ureport.compute.ValueCompute;
import com.kingcmaioa.ureport.definition.value.Value;
import com.kingcmaioa.ureport.definition.value.ValueType;
import com.kingcmaioa.ureport.model.Cell;
import lombok.Data;

import java.util.List;
import java.util.Map;

@Data
public class DataCompute {

    private static Map<String, ValueCompute> valueComputesMap = ImmutableMap.of(
            ValueType.simple.name(), new SimpleValueCompute(),
            ValueType.dataset.name(), new DatasetValueCompute()
    );

    public static List<BindData> buildCellData(Cell cell, Context context) {
        Value value = cell.getValue();
        ValueCompute valueCompute = valueComputesMap.get(value.getType());
        if (valueCompute == null) {
            valueCompute = valueComputesMap.get(ValueType.simple);
        }
        return valueCompute.compute(cell, context);
    }
}
