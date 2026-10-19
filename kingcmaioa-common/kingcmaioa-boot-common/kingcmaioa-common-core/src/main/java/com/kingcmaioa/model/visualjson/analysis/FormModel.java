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

import com.kingcmaioa.model.visualjson.FieLdsModel;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

/**
 * 解析引擎
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/3/15 9:19
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class FormModel extends FieLdsModel {
    
    /**
     * 栅格
     */
    private Integer span;
    
    /**
     * 标签页
     */
    private String model;
    
    /**
     * 折叠、标签公用
     */
    private String active;
    
    private String activeIndex;
    
    /**
     * 判断折叠、标签是否最外层 0.不是 1.是
     **/
    private String outermost;
    
    /**
     * 折叠、标签公用的子节点
     */
    private List<FieLdsModel> children;
    
    /**
     * app代码生成器
     */
    private int childNum;
    
    private String visibility;
    
    private boolean merged;
    
    private String colspan;
    
    private String rowspan;
    
    private String rowType;
    
}
