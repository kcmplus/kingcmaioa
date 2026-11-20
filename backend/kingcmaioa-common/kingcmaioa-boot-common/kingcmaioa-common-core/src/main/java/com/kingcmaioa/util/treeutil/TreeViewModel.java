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
package com.kingcmaioa.util.treeutil;

import lombok.Data;

import java.util.List;
import java.util.Map;

/**
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/3/16 10:56
 */
@Data
public class TreeViewModel {
    
    private String id;
    
    private String code;
    
    private String text;
    
    private String title;
    
    private String parentId;
    
    private Integer checkstate;
    
    private Boolean showcheck = true;
    
    private Boolean isexpand = true;
    
    private Boolean complete = true;
    
    private String img;
    
    private String cssClass;
    
    private Boolean hasChildren;
    
    private Map<String, Object> ht;
    
    private Boolean click;
    
    private List<TreeViewModel> childNodes;
}
