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
package com.kingcmaioa.onlinedev.model;

import lombok.Data;

import java.util.List;

/**
 *
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.4.3
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2024/9/21
 */
@Data
public class ExcelImFieldModel {
    
    private String id;
    
    private String fullName;
    
    private String kingcmaioaKey;
    
    private List<ExcelImFieldModel> children;
    
    public ExcelImFieldModel(String id, String fullName, List<ExcelImFieldModel> children) {
        this.id = id;
        this.fullName = fullName;
        this.children = children;
    }
    
    public ExcelImFieldModel(String id, String fullName) {
        this.id = id;
        this.fullName = fullName;
    }
    
    public ExcelImFieldModel(String id, String fullName, String kingcmaioaKey, List<ExcelImFieldModel> children) {
        this.id = id;
        this.fullName = fullName;
        this.kingcmaioaKey = kingcmaioaKey;
        this.children = children;
    }
    
    public ExcelImFieldModel(String id, String fullName, String kingcmaioaKey) {
        this.id = id;
        this.fullName = fullName;
        this.kingcmaioaKey = kingcmaioaKey;
    }
}
