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
package com.kingcmaioa.ureport.expression.assertor;

import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;

import java.sql.Time;
import java.util.Date;
import java.util.List;

/**
 * @author
 * @since 1月12日
 */
public class InAssertor implements Assertor {

    @Override
    public boolean eval(Object left, Object right) {
        if (left == null || right == null) {
            return false;
        }
        if (right instanceof List) {
            List<Object> list = (List<Object>) right;
            for (Object obj : list) {
                if (left.equals(obj)) {
                    return true;
                }
            }
            return false;
        } else if (right instanceof Object[]) {
            Object[] objs = (Object[]) right;
            for (Object obj : objs) {
                if (left.equals(obj)) {
                    return true;
                }
            }
            return false;
        } else if (right instanceof String) {
            String[] array = right.toString().split(",");
            for (String str : array) {
                if (left instanceof Time) {
                    DateTime datetime = DateUtil.parse(str);
                    if (((Time) left).compareTo(new Time(datetime.hour(true), datetime.minute(), datetime.second())) == 0) {
                        return true;
                    }
                } else if (left instanceof Date) {
                    if (((Date) left).compareTo(DateUtil.parse(str)) == 0) {
                        return true;
                    }
                } else if (left.equals(str)) {
                    return true;
                }
            }
            return false;
        }
        return left.equals(right);
    }
}
