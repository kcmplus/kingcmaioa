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

import com.kingcmaioa.univer.data.resource.UniverDrawing;
import lombok.Data;

import java.util.List;
import java.util.Map;

/**
 * @author ：KINGCMAIOA开发平台组
 * @version: V3.1.0
 * @copyright 高玥贸易有限公司
 * @date ：2024/11/5 下午5:54
 */
@Data
public class UniverProperties {
    private UniverBody body;
    private Boolean disabled;
    private UniverDocumentStyle documentStyle;
    private Map<String, UniverDrawing> drawings;
    private List<String> drawingsOrder;
    private Map<String,Object> footers;
    private List<String> headerFooterDrawingsOrder;
    private Map<String,Object> headers;
    private String id;
    private Map<String,Object> lists;
    private String locale;
    private Map<String,Object> resources;
    private Integer rev;
    private UniverBodyConfig settings;
    private Map<String,Object> tableSource;
    private String title;
}
