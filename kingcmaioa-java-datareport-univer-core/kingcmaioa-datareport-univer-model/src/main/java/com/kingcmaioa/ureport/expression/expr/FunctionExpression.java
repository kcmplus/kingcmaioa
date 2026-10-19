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
package com.kingcmaioa.ureport.expression.expr;


import com.google.common.collect.ImmutableMap;
import com.kingcmaioa.ureport.build.Context;
import com.kingcmaioa.ureport.expression.data.ExpressionData;
import com.kingcmaioa.ureport.expression.data.ObjectExpressionData;
import com.kingcmaioa.ureport.expression.data.ObjectListExpressionData;
import com.kingcmaioa.ureport.expression.function.*;
import com.kingcmaioa.ureport.model.Cell;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * @author
 * @since 2016年11月18日
 */
@Setter
@Getter
public class FunctionExpression extends BaseExpression {
    private String name;
    private List<BaseExpression> expressions;

    @Override
    public ExpressionData compute(Cell cell, Cell currentCell, Context context) {
        Map<String, Function> functions = ImmutableMap.of(
                FunctionType.avg.name(), new AvgFunction(),
                FunctionType.column.name(), new ColumnFunction(),
                FunctionType.count.name(), new CountFunction(),
                FunctionType.max.name(), new MaxFunction(),
                FunctionType.min.name(), new MinFunction(),
                FunctionType.row.name(), new RowFunction(),
                FunctionType.sum.name(), new SumFunction()
        );
        Function targetFunction = functions.get(name);
        if (targetFunction == null) {
            return new ObjectExpressionData("");
        }
        List<ExpressionData> dataList = new ArrayList<>();
        if (expressions != null) {
            for (BaseExpression expr : expressions) {
                ExpressionData data = expr.execute(cell, currentCell, context);
                dataList.add(data);
            }
        }
        Object obj = targetFunction.execute(dataList, context, currentCell);
        if (obj instanceof List) {
            return new ObjectListExpressionData((List) obj);
        }
        return new ObjectExpressionData(obj);
    }

}
