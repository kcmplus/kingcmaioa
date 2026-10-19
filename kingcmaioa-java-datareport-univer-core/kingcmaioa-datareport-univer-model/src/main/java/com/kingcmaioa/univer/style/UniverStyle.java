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
package com.kingcmaioa.univer.style;

import lombok.Data;

import java.io.Serializable;

/**
 * @author ：KINGCMAIOA开发平台组
 * @version: V3.1.0
 * @copyright 高玥贸易有限公司
 * @date ：2024/5/11 下午4:35
 */
@Data
public class UniverStyle implements Serializable {
    /**
     * fontFamily
     */
    private String ff;
    /**
     * fontSize
     * <p>
     * pt
     */
    private Integer fs;
    /**
     * italic
     * 0: false
     * 1: true
     */
    private Integer it;
    /**
     * bold
     * 0: false
     * 1: true
     */
    private Integer bl;

    /**
     * underline
     */
    private UniverStyleTextDecoration ul;
    /**
     * strikethrough
     */
    private UniverStyleTextDecoration st;
    /**
     * overline
     */
    private UniverStyleTextDecoration ol;

    /**
     * background
     */
    private UniverStyleColor bg;

    /**
     * border
     */
    private UniverStyleBorder bd;

    /**
     * foreground
     */
    private UniverStyleColor cl;

    /**
     * (1.正常 2.Subscript 下标 3.Superscript上标 )
     */
    private Integer va;
    /**
     * textRotation
     */
    private UniverStyleTextRotation tr;
    /**
     * textDirection
     */
    private Integer td;
    /**
     * horizontalAlignment
     */
    private Integer ht;
    /**
     * verticalAlignment
     */
    private Integer vt;
    /**
     * wrapStrategy
     */
    private Integer tb;
    /**
     * padding
     */
    private UniverStylePadding pd;
    /**
     * dataFormat
     */
    private UniverStylePattern n;
}
