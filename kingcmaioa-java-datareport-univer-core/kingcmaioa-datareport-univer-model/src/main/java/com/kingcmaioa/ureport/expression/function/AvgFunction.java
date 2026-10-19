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
package com.kingcmaioa.ureport.expression.function;

import com.kingcmaioa.ureport.build.BindData;
import com.kingcmaioa.ureport.build.Context;
import com.kingcmaioa.ureport.expression.data.BindDataListExpressionData;
import com.kingcmaioa.ureport.expression.data.ExpressionData;
import com.kingcmaioa.ureport.expression.data.ObjectExpressionData;
import com.kingcmaioa.ureport.expression.data.ObjectListExpressionData;
import com.kingcmaioa.ureport.model.Cell;
import com.kingcmaioa.ureport.utils.DataUtils;
import org.apache.commons.lang3.StringUtils;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * @author
 * @since 1月20日
 */
public class AvgFunction implements Function {

    @Override
    public Object execute(List<ExpressionData> dataList, Context context, Cell currentCell) {
        List<BigDecimal> list = new ArrayList<>();
        for (ExpressionData exprData : dataList) {
            if (exprData instanceof ObjectListExpressionData) {
                ObjectListExpressionData listExpr = (ObjectListExpressionData) exprData;
                List<Object> objectList = listExpr.getData() != null ? listExpr.getData() : new ArrayList<>();
                for (Object obj : objectList) {
                    if (obj == null || StringUtils.isBlank(obj.toString())) {
                        continue;
                    }
                    BigDecimal bigData = DataUtils.toBigDecimal(obj);
                    if (bigData != null) {
                        list.add(bigData);
                    }
                }
            } else if (exprData instanceof ObjectExpressionData) {
                Object obj = exprData.getData();
                if (obj != null && StringUtils.isNotBlank(obj.toString())) {
                    BigDecimal bigData = DataUtils.toBigDecimal(obj);
                    if (bigData != null) {
                        list.add(bigData);
                    }
                }
            } else if (exprData instanceof BindDataListExpressionData) {
                BindDataListExpressionData bindDataList = (BindDataListExpressionData) exprData;
                List<BindData> objectList = bindDataList.getData();
                for (BindData bindData : objectList) {
                    Object obj = bindData.getValue();
                    if (obj == null || StringUtils.isBlank(obj.toString())) {
                        continue;
                    }
                    BigDecimal bigData = DataUtils.toBigDecimal(obj);
                    if (bigData != null) {
                        list.add(bigData);
                    }
                }
            }
        }
        BigDecimal result = list.stream().reduce(BigDecimal.ZERO, BigDecimal::add);
        if (!list.isEmpty()) {
            result = result.divide(new BigDecimal(list.size()), 8, BigDecimal.ROUND_HALF_UP);
        }
        return result;
    }

    @Override
    public String name() {
        return FunctionType.avg.name();
    }
}
