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

import lombok.Data;

/**
 * 解析引擎
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/3/15 9:19
 */
@Data
public class FormAllModel {
    
    /**
     * 所有模板的标签 row(栅格)、card(卡片)、table(子表)、mast(主表)、mastTable(主表)、groupTitle(分组标题)
     **/
    private String kingcmaioaKey;
    
    /**
     * 是否是结束标签 0.不是 1.是
     **/
    private String isEnd = "0";
    
    /**
     * 主表数据
     **/
    private FormColumnModel formColumnModel;
    
    /**
     * 子表的数据
     **/
    private FormColumnTableModel childList;
    
    /**
     * 栅格和卡片等数据
     **/
    private FormModel formModel;
    
    /**
     * 主表中有子表数据
     **/
    private FormMastTableModel formMastTableModel;
}
