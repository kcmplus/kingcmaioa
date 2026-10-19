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
package com.kingcmaioa.ureport.expression.condition;

import com.kingcmaioa.ureport.build.BindData;
import com.kingcmaioa.ureport.build.Context;
import com.kingcmaioa.ureport.expression.data.*;
import com.kingcmaioa.ureport.expression.expr.Join;
import com.kingcmaioa.ureport.expression.util.ExpressionUtils;
import com.kingcmaioa.ureport.expression.util.Op;
import com.kingcmaioa.ureport.model.Cell;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

/**
 * @author
 * @since 2016年11月22日
 */
@Getter
@Setter
public abstract class BaseCondition implements Condition {
    private Op op;
    private String operation;
    private Join join;
    private Condition nextCondition;
    private String left;
    private String right;

    @Override
    public final boolean filter(Cell cell, Cell currentCell, Object obj, Context context) {
        Object left = computeLeft(cell, currentCell, obj, context);
        Object right = computeRight(cell, currentCell, obj, context);
        boolean result = ExpressionUtils.conditionEval(op, left, right);
        if (join != null && nextCondition != null) {
            if (result) {
                if (join.equals(Join.and)) {
                    return nextCondition.filter(cell, currentCell, obj, context);
                } else {
                    return result;
                }
            } else {
                if (join.equals(Join.and)) {
                    return result;
                } else {
                    return nextCondition.filter(cell, currentCell, obj, context);
                }
            }
        }
        return result;
    }

    abstract Object computeLeft(Cell cell, Cell currentCell, Object obj, Context context);

    abstract Object computeRight(Cell cell, Cell currentCell, Object obj, Context context);

    public abstract ConditionType getType();

    protected Object extractExpressionData(ExpressionData data) {
        if (data instanceof ObjectExpressionData) {
            return data.getData();
        } else if (data instanceof ObjectListExpressionData) {
            ObjectListExpressionData listData = (ObjectListExpressionData) data;
            List<Object> list = listData.getData();
            return list;
        } else if (data instanceof BindDataListExpressionData) {
            BindDataListExpressionData bindData = (BindDataListExpressionData) data;
            List<BindData> bindDataList = bindData.getData();
            List<Object> list = new ArrayList<>();
            for (BindData bd : bindDataList) {
                Object v = bd.getValue();
                list.add(v);
            }
            if (list.size() == 1) {
                return list.get(0);
            } else if (list.size() == 0) {
                return null;
            }
            return list;
        }
        return new NoneExpressionData().getData();
    }

}
