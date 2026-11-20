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

package com.kingcmaioa.univer.properties;

import com.kingcmaioa.univer.style.UniverStyle;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author ：KINGCMAIOA开发平台组
 * @version: V3.1.0
 * @copyright 高玥贸易有限公司
 * @date ：2024/11/5 下午4:08
 */
@Data
public class UniverBodyConfig {
    //customRanges
    private String rangeId;
    private Integer rangeType;
    private String url;
    private String refId;
    private Boolean wholeEntity;
    private UniverBodyConfig properties;

    //paragraphs
    private UniverBodyConfig paragraphStyle;

    //textRuns
    private Integer st;
    private Integer ed;
    private UniverStyle ts;

    //documentStyle
    private BigDecimal width;
    private BigDecimal height;
    private UniverBodyConfig pageSize;
    private Integer marginTop;
    private Integer marginBottom;
    private Integer marginLeft;
    private Integer marginRight;
    private UniverBodyConfig renderConfig;
    private Integer verticalAlign;
    private Integer centerAngle;
    private Integer vertexAngle;
    private Integer wrapStrategy;
    private Integer zeroWidthParagraphBreak;

    //settings
    private Integer zoomRatio;

    //customDecorations
    private String id;
    private UniverBodyConfig type;
    private UniverBodyConfig customDecorations;

    //paragraphs、documentStyle
    private Integer horizontalAlign;

    //sectionBreaks、customRanges、paragraphs、customDecorations、customBlocks
    private Integer startIndex;

    //customDecorations.customRanges
    private Integer endIndex;

    //customBlocks
    private String blockId;
}
