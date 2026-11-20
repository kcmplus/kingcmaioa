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
import org.apache.poi.ss.usermodel.HorizontalAlignment;

import java.util.Objects;

/**
 * @author ：KINGCMAIOA开发平台组
 * @version: V3.1.0
 * @copyright 高玥贸易有限公司
 * @date ：2025/1/6 下午6:00
 */
@Getter
public enum HorizontalEnum {
    GENERAL(0, HorizontalAlignment.GENERAL),
    LEFT(1, HorizontalAlignment.LEFT),
    CENTER(2, HorizontalAlignment.CENTER),
    RIGHT(3, HorizontalAlignment.RIGHT);

    private Integer code;
    private HorizontalAlignment horizontal;

    HorizontalEnum(Integer code, HorizontalAlignment horizontal) {
        this.code = code;
        this.horizontal = horizontal;
    }

    public static HorizontalAlignment getHorizontalValue(Integer code) {
        for (HorizontalEnum status : HorizontalEnum.values()) {
            if (Objects.equals(status.getCode(), code)) {
                return status.getHorizontal();
            }
        }
        return HorizontalAlignment.GENERAL;
    }

    public static Integer getHorizontalCode(HorizontalAlignment horizontal) {
        for (HorizontalEnum status : HorizontalEnum.values()) {
            if (Objects.equals(status.getHorizontal(), horizontal)) {
                return status.getCode();
            }
        }
        return null;
    }
}
