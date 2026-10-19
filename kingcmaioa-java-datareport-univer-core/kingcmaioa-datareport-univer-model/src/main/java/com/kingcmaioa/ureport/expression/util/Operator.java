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

/**
 * @author
 * @since 2016年11月18日
 */
public enum Operator {
    Add, Subtract, Multiply, Divide, Complementation;

    public static Operator parse(String op) {
        if (op.equals("+")) {
            return Add;
        } else if (op.equals("-")) {
            return Subtract;
        } else if (op.equals("*")) {
            return Multiply;
        } else if (op.equals("/")) {
            return Divide;
        } else if (op.equals("%")) {
            return Complementation;
        }
        return Add;
    }

    @Override
    public String toString() {
        switch (this) {
            case Add:
                return "+";
            case Divide:
                return "/";
            case Multiply:
                return "*";
            case Subtract:
                return "-";
            case Complementation:
                return "%";
            default:
                return "+";
        }
    }

}
