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

@Getter
public enum ZxingEnum {
    BARCODE("jsbarcode","jsbarcode"),
    QRCODE("qrCode", "qrCode"),
    DEFAULT("default","default"),

    CODE128("code128","CODE_128"),
    EAN13("ean13","EAN_13"),
    EAN8("ean8","EAN_8"),
    CODE39("code39","CODE_39"),
    ITF("itf14","ITF"),
    CODABAR("codabar","CODABAR"),

    ;

    private String type;
    private String value;
    ZxingEnum(String type, String value) {
        this.type = type;
        this.value = value;
    }

    public static ZxingEnum getType(String type) {
        for (ZxingEnum status : ZxingEnum.values()) {
            if (Objects.equals(status.getType(), type)) {
                return status;
            }
        }
        return ZxingEnum.DEFAULT;
    }
}
