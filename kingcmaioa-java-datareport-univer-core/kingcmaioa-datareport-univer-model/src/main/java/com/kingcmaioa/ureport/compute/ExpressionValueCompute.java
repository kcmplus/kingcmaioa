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
package com.kingcmaioa.ureport.compute;

import com.kingcmaioa.ureport.build.BindData;
import com.kingcmaioa.ureport.build.Context;
import com.kingcmaioa.ureport.definition.value.ExpressionValue;
import com.kingcmaioa.ureport.expression.data.BindDataListExpressionData;
import com.kingcmaioa.ureport.expression.data.ExpressionData;
import com.kingcmaioa.ureport.expression.expr.Expression;
import com.kingcmaioa.ureport.model.Cell;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author
 * @since 2016年12月27日
 */
public class ExpressionValueCompute implements ValueCompute {
    @Override
    public List<BindData> compute(Cell cell, Context context) {
        ExpressionValue exprValue = (ExpressionValue) cell.getValue();
        Expression expr = exprValue.getExpression();
        List<BindData> list = new ArrayList<>();
        if (expr != null) {
            ExpressionData data = expr.execute(cell, cell, context);
            if (data instanceof BindDataListExpressionData) {
                BindDataListExpressionData exprData = (BindDataListExpressionData) data;
                list.addAll(exprData.getData());
            }
            Object obj = data.getData();
            if (obj instanceof List) {
                List<Object> listData = (List<Object>) obj;
                for (Object o : listData) {
                    BindData bindData = new BindData();
                    bindData.setValue(o);
                    list.add(bindData);
                }
            } else {
                if (obj != null) {
                    BindData bindData = new BindData();
                    bindData.setValue(obj);
                    list.add(bindData);
                }
            }
        }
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

}
