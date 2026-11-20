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


import com.kingcmaioa.ureport.build.BindData;
import com.kingcmaioa.ureport.build.Context;
import com.kingcmaioa.ureport.expression.data.BindDataListExpressionData;
import com.kingcmaioa.ureport.expression.data.ExpressionData;
import com.kingcmaioa.ureport.expression.data.ObjectExpressionData;
import com.kingcmaioa.ureport.expression.data.ObjectListExpressionData;
import com.kingcmaioa.ureport.expression.util.Operator;
import com.kingcmaioa.ureport.model.Cell;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

/**
 * @author
 * @since 1月15日
 */
@Getter
@Setter
public class JoinExpression extends BaseExpression {
    private List<Operator> operators;
    private List<BaseExpression> expressions;

    public JoinExpression(List<Operator> operators, List<BaseExpression> expressions) {
        this.operators = operators;
        this.expressions = expressions;
    }

    @Override
    protected ExpressionData compute(Cell cell, Cell currentCell, Context context) {
        if (expressions.size() == 1) {
            return expressions.get(0).compute(cell, currentCell, context);
        }
        List<Object> list = new ArrayList<>();
        for (int i = 0; i < expressions.size(); i++) {
            BaseExpression expression = expressions.get(i);
            ExpressionData data = expression.execute(cell, currentCell, context);
            Object obj = null;
            if (data instanceof ObjectExpressionData) {
                ObjectExpressionData d = (ObjectExpressionData) data;
                obj = d.getData();
            } else if (data instanceof ObjectListExpressionData) {
                ObjectListExpressionData d = (ObjectListExpressionData) data;
                obj = d.getData();
            } else if (data instanceof BindDataListExpressionData) {
                BindDataListExpressionData dataList = (BindDataListExpressionData) data;
                List<BindData> bindList = dataList.getData();
                if (bindList.size() == 1) {
                    BindData bindData = bindList.get(0);
                    obj = bindData.getValue();
                } else {
                    StringBuilder sb = new StringBuilder();
                    for (BindData bd : bindList) {
                        if (sb.length() > 0) {
                            sb.append(",");
                        }
                        sb.append(bd.getValue());
                    }
                    obj = sb.toString();
                }
            }

            list.add(obj);
        }
        String str = null;
        for (int i = 0; i < list.size(); i++) {
            Object data = list.get(i);
            if (str == null) {
                str = "" + data;
            } else {
                Operator op = operators.get(i - 1);
                str += "" + op + data;
            }
        }
        //todo
        Object obj = context.evalExpr(str);
        return new ObjectExpressionData(obj);
    }
}
