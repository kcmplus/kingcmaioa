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
import com.kingcmaioa.ureport.expression.data.ObjectListExpressionData;
import com.kingcmaioa.ureport.model.Cell;
import com.kingcmaioa.ureport.utils.DataUtils;

import java.util.ArrayList;
import java.util.List;

/**
 * @author
 * @since 1月21日
 */
public class RelativeCellExpression extends CellExpression {
    public RelativeCellExpression(String cellName) {
        super(cellName);
    }

    @Override
    public boolean supportPaging() {
        return false;
    }

    @Override
    protected ExpressionData compute(Cell cell, Cell currentCell, Context context) {
        List<Cell> targetCells = DataUtils.fetchTargetCells(currentCell, context, cellName);
        int size = targetCells.size();
        if (size == 0) {
            return new ObjectListExpressionData(new ArrayList<>());
        } else if (size == 1) {
            return new ObjectExpressionData(targetCells.get(0).getData());
        } else {
            Cell targetCell = null;
            for (Cell c : targetCells) {
                if (c.getRow() == currentCell.getRow() || c.getColumn() == currentCell.getColumn()) {
                    targetCell = c;
                    break;
                }
            }
            if (targetCell != null) {
                return new ObjectExpressionData(targetCell.getData());
            } else {
                List<Object> list = new ArrayList<>();
                for (Cell c : targetCells) {
                    list.add(c.getData());
                }
                return new ObjectListExpressionData(list);
            }
        }
    }
}
