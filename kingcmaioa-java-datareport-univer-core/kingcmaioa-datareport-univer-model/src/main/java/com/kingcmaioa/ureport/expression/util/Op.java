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

import java.util.Objects;

/**
 * @author
 * @since 2016年11月22日
 */
public enum Op {
    GreatThen, EqualsGreatThen, LessThen, EqualsLessThen, Equals, NotEquals, In, NotIn, Like;

    public static Op parse(String op) {
        return getOp(op);
    }

    public static Op getOp(String op) {
        for (Op status : Op.values()) {
            if (Objects.equals(status.name(), op.trim())) {
                return status;
            }
        }
        return Op.Equals;
    }

    @Override
    public String toString() {
        switch(this){
            case GreatThen:
                return ">";
            case EqualsGreatThen:
                return ">=";
            case LessThen:
                return "<";
            case EqualsLessThen:
                return "<=";
            case Equals:
                return "==";
            case NotEquals:
                return "!=";
            case In:
                return " in ";
            case NotIn:
                return " not in ";
            case Like:
                return " like ";
        }
        return super.toString();
    }

}
