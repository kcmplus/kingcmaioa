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
package com.kingcmaioa.model.visualjson.config;

import com.kingcmaioa.model.visualjson.FieLdsModel;
import lombok.Data;

@Data
public class TabConfigModel {
    
    /**
     * 是否开启标签面板
     */
    private boolean on;
    
    /**
     * 标签面板关联字段
     */
    private String relationField;
    
    /**
     * 是否有：全部标签
     */
    private boolean hasAllTab;
    
    /**
     * 标签面板关联字段-属性
     */
    private FieLdsModel fieldsModel;
    
    /**
     * 标签面板是否生成代码
     */
    private boolean createTab;
}
