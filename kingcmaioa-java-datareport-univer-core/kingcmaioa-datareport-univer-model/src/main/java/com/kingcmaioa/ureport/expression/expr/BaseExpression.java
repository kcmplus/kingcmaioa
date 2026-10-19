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

import com.kingcmaioa.ureport.build.Context;
import com.kingcmaioa.ureport.expression.condition.Condition;
import com.kingcmaioa.ureport.expression.data.ExpressionData;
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
@Getter
@Setter
public abstract class BaseExpression implements Expression {
    protected String expr;

    @Override
    public ExpressionData execute(Cell cell, Cell currentCell, Context context) {
        ExpressionData data = compute(cell, currentCell, context);
        return data;
    }

    protected abstract ExpressionData compute(Cell cell, Cell currentCell, Context context);

    protected List<Cell> filterCells(Cell cell, Context context, Condition condition, List<Cell> targetCells) {
        if (condition == null) {
            return targetCells;
        }
        List<Cell> list = new ArrayList<>();
        for (Cell targetCell : targetCells) {
            boolean conditionResult = true;
            List<Map<String, Object>> dataList = targetCell.getBindData();
            if (dataList == null) {
                conditionResult = false;
            } else {
                for (Map<String, Object> obj : dataList) {
                    boolean result = condition.filter(cell, targetCell, obj, context);
                    if (!result) {
                        conditionResult = false;
                        break;
                    }
                }
            }
            if (!conditionResult) {
                continue;
            }
            list.add(targetCell);
        }
        return list;
    }

}
