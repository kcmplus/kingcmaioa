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
 * @date ：2024/12/11 上午9:41
 */
@Getter
public enum ValidationType {

    none("any", 0),
    whole("whole", 1),
    decimal("decimal", 2),
    list("list", 3),
    checkbox("checkbox", 3),
    listMultiple("listMultiple", 3),
    date("date", 4),
    textLength("textLength", 6),
    custom("custom", 7);

    private String type;
    private Integer validationType;

    ValidationType(String type, Integer validationType) {
        this.type = type;
        this.validationType = validationType;
    }

    public static ValidationType getValidationType(String type) {
        for (ValidationType status : ValidationType.values()) {
            if (Objects.equals(status.getType(), type)) {
                return status;
            }
        }
        return ValidationType.none;
    }

    public static ValidationType getType(Integer validationType) {
        for (ValidationType status : ValidationType.values()) {
            if (Objects.equals(status.getValidationType(), validationType)) {
                return status;
            }
        }
        return ValidationType.none;
    }

}
