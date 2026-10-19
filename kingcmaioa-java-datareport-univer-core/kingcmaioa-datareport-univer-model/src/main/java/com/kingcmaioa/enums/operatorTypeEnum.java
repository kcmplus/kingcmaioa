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
package com.kingcmaioa.enums;

import lombok.Getter;

import java.util.Objects;

/**
 * @author ：KINGCMAIOA开发平台组
 * @version: V3.1.0
 * @copyright 高玥贸易有限公司
 * @date ：2024/12/11 下午3:15
 */
@Getter
public enum operatorTypeEnum {

    none("none", -1),
    between("between", 0),
    notBetween("notBetween", 1),
    equal("equal", 2),
    NOT_EQUAL("notEqual", 3),
    greaterThan("greaterThan", 4),
    lessThan("lessThan", 5),
    greaterThanOrEqual("greaterThanOrEqual", 6),
    lessThanOrEqual("lessThanOrEqual", 7);

    private String operatorType;
    private Integer operator;

    operatorTypeEnum(String operatorType, Integer operator) {
        this.operatorType = operatorType;
        this.operator = operator;
    }

    public static operatorTypeEnum getOperator(String operatorType) {
        for (operatorTypeEnum status : operatorTypeEnum.values()) {
            if (Objects.equals(status.getOperatorType(), operatorType)) {
                return status;
            }
        }
        return operatorTypeEnum.none;
    }

    public static operatorTypeEnum getOperator(Integer operator) {
        for (operatorTypeEnum status : operatorTypeEnum.values()) {
            if (Objects.equals(status.getOperator(), operator)) {
                return status;
            }
        }
        return null;
    }
}
