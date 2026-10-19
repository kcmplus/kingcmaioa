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
import com.kingcmaioa.ureport.build.aggregate.*;
import com.kingcmaioa.ureport.definition.value.AggregateType;
import com.kingcmaioa.ureport.definition.value.DatasetValue;
import com.kingcmaioa.ureport.model.Cell;

import java.util.List;
import java.util.Map;

public class DatasetUtils {

    private static final Map<AggregateType, Aggregate> aggregates = ImmutableMap.of(
            AggregateType.group, new GroupAggregate(),
            AggregateType.select, new SelectAggregate(),
            AggregateType.avg, new AvgAggregate(),
            AggregateType.count, new CountAggregate(),
            AggregateType.sum, new SumAggregate(),
            AggregateType.min, new MinAggregate(),
            AggregateType.max, new MaxAggregate(),
            AggregateType.none, new NoneAggregate()
    );


    public static List<BindData> computeDatasetExpression(DatasetValue datasetValue, Cell cell, Context context) {
        AggregateType type = datasetValue.getAggregate();
        Aggregate aggregate = aggregates.get(type);
        if (aggregate == null) {
            aggregate = aggregates.get(AggregateType.select);
        }
        return aggregate.aggregate(datasetValue, cell, context);
    }
}
