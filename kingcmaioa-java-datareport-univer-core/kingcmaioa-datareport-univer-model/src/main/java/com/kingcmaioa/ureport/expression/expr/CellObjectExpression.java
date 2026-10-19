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
import com.kingcmaioa.ureport.expression.data.ObjectExpressionData;
import com.kingcmaioa.ureport.model.Cell;
import org.apache.commons.lang3.StringUtils;

import java.util.List;
import java.util.Map;

/**
 * @author
 * @since 1月20日
 */
public class CellObjectExpression extends BaseExpression {
    private String property;

    public CellObjectExpression(String property) {
        this.property = property;
    }

    @Override
    protected ExpressionData compute(Cell cell, Cell currentCell, Context context) {
        while (!context.isCellPocessed(cell.getName())) {
            context.getReportBuilder().buildCell(context, null);
        }
        if (StringUtils.isNotBlank(property)) {
            List<Map<String, Object>> bindData = cell.getBindData();
            Object obj = null;
            if (bindData != null && bindData.size() > 0) {
                obj = bindData.get(0).get(property);
            }
            return new ObjectExpressionData(obj);
        }
        return new ObjectExpressionData(cell);
    }


}
