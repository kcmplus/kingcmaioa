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
package com.kingcmaioa.base.model.template;

import com.kingcmaioa.model.visualjson.FieLdsModel;
import com.kingcmaioa.util.treeutil.SumTree;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

@EqualsAndHashCode(callSuper = true)
@Data
public class HtmlModel extends SumTree<HtmlModel> {
    
    //类型 栅格row,卡片card,子表table,主表mast
    private String kingcmaioakey;
    
    //json原始名称
    private String vmodel;
    
    //主表属性
    private FieLdsModel fieLdsModel;
    
    //子表list属性
    private List<FieLdsModel> tablFieLdsModel;
    
    //控件宽度
    private String span;
    
    //结束
    private String end = "0";
    
}
