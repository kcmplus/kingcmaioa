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
package com.kingcmaioa.ureport.utils;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.Date;
import java.util.Map;

/**
 * @author ：KINGCMAIOA开发平台组
 * @version: V3.1.0
 * @copyright 高玥贸易有限公司
 * @date ：2024/12/16 下午3:26
 */
@Setter
@Getter
public class DataComparator implements Comparator<Map<String, Object>> {

    private String order;

    @Override
    public int compare(Map<String, Object> data1, Map<String, Object> data2) {
        if (order == null) {
            return 0;
        }
        Object object1 = data1.get(order);
        Object object2 = data2.get(order);
        if (object1 == null && object2 == null) {
            return 0;
        }
        int comparison = comparison(object1, object2);
        return comparison;
    }

    private int comparison(Object object1, Object object2) {
        Date date1 = null;
        Date date2 = null;
        BigDecimal bigDecimal1 = null;
        BigDecimal bigDecimal2 = null;
        String string1 = null;
        String string2 = null;
        if (object1 instanceof Date && object2 instanceof Date) {
            date1 = (Date) object1;
            date2 = (Date) object2;
        } else if (object1 instanceof Number && object2 instanceof Number) {
            bigDecimal1 = DataUtils.toBigDecimal(object1);
            bigDecimal2 = DataUtils.toBigDecimal(object2);
        } else {
            string1 = String.valueOf(object1);
            string2 = String.valueOf(object2);
        }
        if (date1 != null) {
            return date1.compareTo(date2);
        } else if (bigDecimal1 != null && bigDecimal2 != null) {
            return bigDecimal1.compareTo(bigDecimal2);
        } else {
            if (string1 == null) {
                if (string2 == null) {
                    return 0;
                }
                return 1;
            }
            if (string2 == null) {
                return -1;
            }
            return string1.compareTo(string2);
        }
    }


}
