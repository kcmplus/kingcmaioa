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

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Stack;

/**
 * @author
 * @since 2018年6月28日
 */
public class ElCompute {
    private Stack<Object> dataStack = new Stack<>();
    private Stack<Character> operateStack = new Stack<>();

    public Object doCompute(String expr) {
        init(expr);
        return dataStack.pop();
    }

    private void init(String expr) {
        StringBuilder dataSb = new StringBuilder();
        char prevChar = ' ';
        for (int i = 0; i < expr.length(); i++) {
            char c = expr.charAt(i);
            if (prevChar == '\\') {
                dataSb.append(c);
                prevChar = c;
                continue;
            }
            switch (c) {
                case '+':
                    doOp(dataSb, c, prevChar);
                    break;
                case '-':
                    doOp(dataSb, c, prevChar);
                    break;
                case '*':
                    doOp(dataSb, c, prevChar);
                    break;
                case '/':
                    doOp(dataSb, c, prevChar);
                    break;
                case '%':
                    doOp(dataSb, c, prevChar);
                    break;
                case '(':
                    operateStack.push(c);
                    break;
                case ')':
                    addDataStack(dataSb);
                    doCalculate(1);
                    break;
                default:
                    dataSb.append(c);
            }
            prevChar = c;
        }
        if (dataSb.length() > 0) {
            addDataStack(dataSb);
        }
        doCalculate(0);
    }

    private void doOp(StringBuilder dataSb, char op, char prevChar) {
        if (dataSb.length() == 0 && prevChar != ')' && prevChar != '\"') {
            dataSb.append(op);
        } else {
            addDataStack(dataSb);
            if (op == '+' || op == '-') {
                doCalculate(0);
            } else {
                doCalculate(2);
            }
            operateStack.push(op);
        }
    }

    private void doCalculate(int current) {
        if (operateStack.empty()) {
            return;
        }
        char prevOp = operateStack.peek();
        if (prevOp == '(') {
            operateStack.pop();
            return;
        }
        if (current == 0 || current == 1) {
            char op = operateStack.pop();
            do {
                Object right = dataStack.pop();
                Object left = dataStack.pop();
                Object result = calculate(left, op, right);
                dataStack.push(result);
                if (operateStack.isEmpty()) {
                    break;
                }
                op = operateStack.pop();
            } while (op != '(');
        } else if (current == 2) {
            while (prevOp == '*' || prevOp == '/' || prevOp == '%') {
                Object right = dataStack.pop();
                Object left = dataStack.pop();
                char op = operateStack.pop();
                Object result = calculate(left, op, right);
                dataStack.push(result);
                if (operateStack.isEmpty()) {
                    break;
                }
                prevOp = operateStack.peek();
                if (prevOp == '(') {
                    break;
                }
            }
        }
    }

    private Object calculate(Object left, char op, Object right) {
        if ((op == '*' || op == '/' || op == '%' || op == '-')) {
            if (right instanceof String || left instanceof String) {
                return left.toString() + op + right.toString();
            }
            BigDecimal b1 = (BigDecimal) left;
            BigDecimal b2 = (BigDecimal) right;
            if (op == '*') {
                return b1.multiply(b2);
            } else if (op == '/') {
                return b1.divide(b2, 10, RoundingMode.HALF_UP).stripTrailingZeros();
            } else if (op == '%') {
                return b1.divideAndRemainder(b2)[1];
            } else if (op == '-') {
                return b1.subtract(b2);
            }
        } else if (op == '+') {
            if (right instanceof String || left instanceof String) {
                return left.toString() + right.toString();
            } else {
                BigDecimal b1 = (BigDecimal) left;
                BigDecimal b2 = (BigDecimal) right;
                return b1.add(b2);
            }
        }
        return new BigDecimal(0);
    }


    private void addDataStack(StringBuilder dataSb) {
        if (dataSb.length() == 0) return;
        String data = dataSb.toString();
        dataSb.setLength(0);
        try {
            BigDecimal bd = new BigDecimal(data);
            dataStack.push(bd);
        } catch (Exception ex) {
            dataStack.push(data);
        }
    }
}
