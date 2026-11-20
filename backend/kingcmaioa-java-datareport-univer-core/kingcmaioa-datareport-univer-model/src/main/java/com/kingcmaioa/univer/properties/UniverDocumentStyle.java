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

/**
 * @author ：KINGCMAIOA开发平台组
 * @version: V3.1.0
 * @copyright 高玥贸易有限公司
 * @date ：2024/11/5 下午3:55
 */
@Data
public class UniverDocumentStyle {

    private Integer autoHyphenation;
    private Integer characterSpacingControl;
    private Integer consecutiveHyphenLimit;
    private String defaultFooterId;
    private String defaultHeaderId;
    private Integer defaultTabStop;
    private Integer doNotHyphenateCaps;
    private Integer documentFlavor;
    private Integer evenAndOddHeaders;
    private String evenPageFooterId;
    private String evenPageHeaderId;
    private String firstPageFooterId;
    private String firstPageHeaderId;
    private Integer hyphenationZone;
    private Integer marginBottom;
    private Integer marginFooter;
    private Integer marginHeader;
    private Integer marginLeft;
    private Integer marginRight;
    private Integer marginTop;
    private Integer pageNumberStart;
    private Integer pageOrient;
    private UniverDocumentStyleConfig pageSize;
    private Integer paragraphLineGapDefault;
    private UniverDocumentStyleConfig renderConfig;
    private Boolean spaceWidthEastAsian;
    private UniverStyle textStyle;
    private Boolean useFirstPageHeaderFooter;
}
