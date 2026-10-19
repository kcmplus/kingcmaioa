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
package com.kingcmaioa.model.visualjson.analysis;

import com.google.common.collect.ImmutableList;

import java.util.List;

/**
 * 引擎模板
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024-09-29 上午9:18
 */
public enum FormEnum {
    
    //子表
    TABLE("table"),
    //主表
    MAST("mast"),
    //表单子表
    MAST_TABLE("mastTable"),
    
    //栅格
    ROW("row"),
    //折叠
    COLLAPSE("collapse"),
    COLLAPSE_ITEM("collapseItem"),
    //标签
    TAB("tab"),
    TAB_ITEM("tabItem"),
    //表格
    TABLE_GRID("tableGrid"),
    //表格
    TABLE_GRID_TR("tableGridTr"),
    //表格
    TABLE_GRID_TD("tableGridTd"),
    //卡片
    CARD("card"),
    
    //分组标题
    GROUP_TITLE("groupTitle"),
    //分割线
    DIVIDER("divider"),
    //文本
    KINGCMAIOA_TEXT("text"),
    //按钮
    BUTTON("button"),
    //关联表单属性
    RELATION_FORM_ATTR("relationFormAttr"),
    //关联表单属性
    POPUP_ATTR("popupAttr"),
    // 条形码
    BARCODE("barcode"),
    // 连接
    LINK("link"),
    // 提示语
    ALERT("alert"),
    //二维码
    QR_CODE("qrcode"),
    
    STEPS("steps"),
    
    STEP_ITEM("stepItem"),
    
    //轮播图
    CAROUSEL("carousel");
    
    //布局控件
    private static final List<String> IS_NODE_LIST = ImmutableList.of(FormEnum.GROUP_TITLE.getMessage(),
            FormEnum.DIVIDER.getMessage(), FormEnum.KINGCMAIOA_TEXT.getMessage(), FormEnum.BUTTON.getMessage(),
            FormEnum.BARCODE.getMessage(), FormEnum.QR_CODE.getMessage(), FormEnum.ALERT.getMessage(),
            FormEnum.LINK.getMessage(), FormEnum.CAROUSEL.getMessage());
    
    private final String message;
    
    FormEnum(String message) {
        this.message = message;
    }
    
    public static boolean isModel(String value) {
        return IS_NODE_LIST.contains(value);
    }
    
    public String getMessage() {
        return message;
    }
    
}
