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
package com.kingcmaioa.univer.zxing;

import lombok.Data;

/**
 * @author ：KINGCMAIOA开发平台组
 * @version: V3.1.0
 * @copyright 高玥贸易有限公司
 * @date ：2024/9/10 下午1:26
 */
@Data
public class UniverZxingModel {

    private String text;
    private Integer height;
    private String displayType;

    //条形码
    private String dark;
    private String light;
    private UniverZxingModel color;
    private String errorCorrectionLevel;

    //二维码
    private String format;
    private Boolean displayValue;
    private String lineColor;
    private String background;
    private Integer width;
    private Integer margin;
    private String font;
    private Integer fontSize;
    private String textAlign;
    private String textPosition;

    private Integer univerWidth;
    private Integer univerHeight;


}
