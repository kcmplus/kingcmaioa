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
package com.kingcmaioa.univer.data.resource;

import lombok.Data;

/**
 * @author ：KINGCMAIOA开发平台组
 * @version: V3.1.0
 * @copyright 高玥贸易有限公司
 * @date ：2024/9/10 下午6:09
 */
@Data
public class UniverTransform {
    //悬浮图片
    private Boolean flipY;
    private Boolean flipX;
    private Integer skewX;
    private Integer skewY;
    private UniverOffset from;
    private UniverOffset to;

    //单元格图片
    private Integer relativeFrom;
    private Integer posOffset;
    private UniverTransform size;
    private UniverTransform positionH;
    private UniverTransform positionV;

    //图片公共
    private Integer angle;
    private Integer left;
    private Integer top;
    private Integer width;
    private Integer height;
}
