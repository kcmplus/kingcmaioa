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
import com.kingcmaioa.ureport.expression.data.ExpressionData;
import com.kingcmaioa.ureport.expression.data.NoneExpressionData;
import com.kingcmaioa.ureport.expression.data.ObjectExpressionData;
import com.kingcmaioa.ureport.model.Cell;

import java.util.List;
import java.util.Map;

/**
 * @author
 * @since 7月11日
 */
public class CellDataExpression extends BaseExpression {
    private String property;

    @Override
    protected ExpressionData compute(Cell cell, Cell currentCell, Context context) {
        List<Map<String, Object>> bindDataList = cell.getBindData();
        if (bindDataList == null || bindDataList.size() == 0) {
            return new NoneExpressionData();
        }
        Map<String, Object> obj = bindDataList.get(0);
        Object data = obj.get(property);
        return new ObjectExpressionData(data);
    }

    public void setProperty(String property) {
        this.property = property;
    }
}
