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
package com.kingcmaioa.ureport.expression.util;


import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.kingcmaioa.ureport.expression.antlr.ReportLexer;
import com.kingcmaioa.ureport.expression.antlr.ReportListener;
import com.kingcmaioa.ureport.expression.antlr.ReportParser;
import com.kingcmaioa.ureport.expression.assertor.*;
import com.kingcmaioa.ureport.expression.builder.*;
import com.kingcmaioa.ureport.expression.expr.Expression;
import lombok.Getter;
import lombok.Setter;
import org.antlr.v4.runtime.ANTLRInputStream;
import org.antlr.v4.runtime.CommonTokenStream;

import java.util.List;
import java.util.Map;

/**
 * @author
 * @since 2016年12月24日
 */
@Getter
@Setter
public class ExpressionUtils {
    public static final String EXPR_PREFIX = "${";
    public static final String EXPR_SUFFIX = "}";
    private static ExpressionVisitor exprVisitor;
    private static Map<Op, Assertor> assertorsMap = ImmutableMap.of(
            Op.Equals, new EqualsAssertor(),
            Op.EqualsGreatThen, new EqualsGreatThenAssertor(),
            Op.EqualsLessThen, new EqualsLessThenAssertor(),
            Op.GreatThen, new GreatThenAssertor(),
            Op.LessThen, new LessThenAssertor(),
            Op.NotEquals, new NotEqualsAssertor(),
            Op.In, new InAssertor(),
            Op.NotIn, new NotInAssertor(),
            Op.Like, new LikeAssertor()
    );
    private static List<ExpressionBuilder> expressionBuilders = ImmutableList.of(
            new StringExpressionBuilder(),
            new VariableExpressionBuilder(),
            new BooleanExpressionBuilder(),
            new IntegerExpressionBuilder(),
            new FunctionExpressionBuilder(),
            new NumberExpressionBuilder(),
            new CellPositionExpressionBuilder(),
            new RelativeCellExpressionBuilder(),
            new SetExpressionBuilder(),
            new CellObjectExpressionBuilder(),
            new NullExpressionBuilder(),
            new CurrentCellValueExpressionBuilder(),
            new CurrentCellDataExpressionBuilder()
    );

    public static boolean conditionEval(Op op, Object left, Object right) {
        Assertor assertor = assertorsMap.get(op);
        boolean result = assertor.eval(left, right);
        return result;
    }

    public static Expression parseExpression(String text) {
        ANTLRInputStream antlrInputStream = new ANTLRInputStream(text);
        ReportLexer lexer = new ReportLexer(antlrInputStream);
        CommonTokenStream tokenStream = new CommonTokenStream(lexer);
        ReportParser parser = new ReportParser(tokenStream);
        ReportListener errorListener = new ReportListener();
        parser.addErrorListener(errorListener);
        exprVisitor = new ExpressionVisitor(expressionBuilders);
        Expression expression = exprVisitor.visitEntry(parser.entry());
        String error = errorListener.getErrorMessage();
        return error == null ? expression : null;
    }

    public static ExpressionVisitor getExprVisitor() {
        return exprVisitor;
    }

}
