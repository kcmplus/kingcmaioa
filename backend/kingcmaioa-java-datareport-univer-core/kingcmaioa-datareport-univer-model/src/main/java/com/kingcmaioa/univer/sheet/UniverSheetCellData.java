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
package com.kingcmaioa.univer.sheet;

import com.kingcmaioa.ureport.model.Formula;
import lombok.Data;

import java.io.Serializable;

/**
 * @author ：KINGCMAIOA开发平台组
 * @version: V3.1.0
 * @copyright 高玥贸易有限公司
 * @date ：2024/5/11 下午4:35
 */
@Data
public class UniverSheetCellData implements Serializable {
    /**
     * The unique key, a random string, is used for the plug-in to associate the cell. When the cell information changes,
     * the plug-in does not need to change the data, reducing the pressure on the back-end interface id?: string.
     */
    private Object p;

    /**
     * style id
     * UniverStyle | String
     */
    private Object s;

    /**
     * Origin value
     * String | Integer | Boolean
     */
    private Object v;

    // Usually the type is automatically determined based on the data, or the user directly specifies
    // 1 string, 2 number, 3 boolean, 4 force string, green icon, set null for cell clear all
    private Integer t;

    /**
     * Raw formula string. For example `=SUM(A1:B4)`.
     */
    private String f;

}
