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
import com.kingcmaioa.ureport.expression.data.*;
import com.kingcmaioa.ureport.expression.util.ExpressionUtils;
import com.kingcmaioa.ureport.expression.util.Op;
import com.kingcmaioa.ureport.model.Cell;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

/**
 * @author
 * @since 1月16日
 */
@Getter
@Setter
public class ExpressionCondition {
    private Expression left;
    private Op op;
    private Expression right;

    public ExpressionCondition(Expression left, Op op, Expression right) {
        this.left = left;
        this.op = op;
        this.right = right;
    }

    public boolean eval(Context context, Cell cell, Cell currentCell) {
        ExpressionData leftData = left.execute(cell, currentCell, context);
        ExpressionData rightData = right.execute(cell, currentCell, context);
        Object leftObj = getData(leftData);
        Object rightObj = getData(rightData);
        return ExpressionUtils.conditionEval(op, leftObj, rightObj);
    }

    private Object getData(ExpressionData data) {
        if (data instanceof ObjectExpressionData) {
            ObjectExpressionData objData = (ObjectExpressionData) data;
            return objData.getData();
        } else if (data instanceof ObjectListExpressionData) {
            ObjectListExpressionData exprData = (ObjectListExpressionData) data;
            List<Object> list = exprData.getData();
            StringBuffer sb = new StringBuffer();
            for (Object obj : list) {
                if (sb.length() > 0) {
                    sb.append(",");
                }
                sb.append(obj);
            }
            return sb.toString();
        } else if (data instanceof NoneExpressionData) {
            NoneExpressionData noneData = (NoneExpressionData) data;
            return noneData.getData();
        } else if (data instanceof BindDataListExpressionData) {
            BindDataListExpressionData bindDataList = (BindDataListExpressionData) data;
            List<BindData> list = bindDataList.getData();
            if (list.size() == 1) {
                return list.get(0).getValue();
            } else {
                StringBuffer sb = new StringBuffer();
                for (BindData bindData : list) {
                    if (sb.length() > 0) {
                        sb.append(",");
                    }
                    sb.append(bindData.getValue());
                }
                return sb.toString();
            }
        }
        return "";
    }

}
