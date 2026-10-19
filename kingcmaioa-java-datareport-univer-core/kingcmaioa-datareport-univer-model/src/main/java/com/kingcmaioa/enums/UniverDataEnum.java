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
 * @date ：2024/11/21 下午3:15
 */
@Getter
public enum UniverDataEnum {

    //汇总方式
    none(0, "无"),
    select(1, "列表"),
    group(2, "分组"),
    summary(3, "汇总"),

    //填充方向
    cellDirection(4, "portrait"),
    cellDefault(5, "default"),
    cellNone(6, "none"),
    cellCustom(7, "custom"),
    cellRoot(8, "root"),

    //相邻连续分组
    adjacent(9, "adjacent"),

    ;

    private Integer code;
    private String name;

    UniverDataEnum(Integer code, String name) {
        this.code = code;
        this.name = name;
    }

    public static UniverDataEnum getData(String name) {
        for (UniverDataEnum status : UniverDataEnum.values()) {
            if (Objects.equals(status.getName(), name)) {
                return status;
            }
        }
        return null;
    }
}
