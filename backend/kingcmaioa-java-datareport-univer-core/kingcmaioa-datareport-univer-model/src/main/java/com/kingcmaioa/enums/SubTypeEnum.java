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
 * @date ：2024/11/27 上午11:46
 */
@Getter
public enum SubTypeEnum {

    cellIs("number", "cellIs"),
    equal("equal", "equal"),
    notEqual("notEqual", "notEqual"),
    top10("rank", "top10"),
    uniqueValues("uniqueValues", "uniqueValues"),
    duplicateValues("duplicateValues", "duplicateValues"),
    containsText("containsText", "containsText"),
    notContainsText("notContainsText", "notContainsText"),
    beginsWith("beginsWith", "beginsWith"),
    endsWith("endsWith", "endsWith"),
    containsBlanks("containsBlanks", "containsBlanks"),
    notContainsBlanks("notContainsBlanks", "notContainsBlanks"),
    containsErrors("containsErrors", "containsErrors"),
    notContainsErrors("notContainsErrors", "notContainsErrors"),
    expression("formula", "expression"),
    aboveAverage("average", "aboveAverage"),
    timePeriod("timePeriod", "timePeriod"),
    text("text", "text");


    private String code;
    private String type;

    SubTypeEnum(String code, String type) {
        this.code = code;
        this.type = type;
    }

    public static SubTypeEnum getType(String type) {
        for (SubTypeEnum status : SubTypeEnum.values()) {
            if (Objects.equals(status.getType(), type)) {
                return status;
            }
        }
        return null;
    }
}
