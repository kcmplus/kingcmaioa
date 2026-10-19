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
 * Style properties of top, bottom, left and right border
 * TLBR = 'tlbr', //START_TOP_LEFT_END_BOTTOM_RIGHT
 * TLBC = 'tlbc', // START_TOP_LEFT_END_BOTTOM_CENTER
 * TLMR = 'tlmr', // START_TOP_LEFT_END_MIDDLE_RIGHT
 * BLTR = 'bltr', // START_BOTTOM_LEFT_END_TOP_RIGHT
 * MLTR = 'mltr', // START_MIDDLE_LEFT_END_TOP_RIGHT
 * BCTR = 'bctr', // START_BOTTOM_CENTER_END_TOP_RIGHT
 *
 * @author ：KINGCMAIOA开发平台组
 * @version: V3.1.0
 * @copyright 高玥贸易有限公司
 * @date ：2024/5/11 下午4:35
 */
@Data
public class UniverStyleBorder implements Serializable {
    private UniverStyleBorderStyle t;
    private UniverStyleBorderStyle r;
    private UniverStyleBorderStyle b;
    private UniverStyleBorderStyle l;

    private UniverStyleBorderStyle tl_br;
    private UniverStyleBorderStyle tl_bc;
    private UniverStyleBorderStyle tl_mr;

    private UniverStyleBorderStyle bl_tr;
    private UniverStyleBorderStyle ml_tr;
    private UniverStyleBorderStyle bc_tr;
}
