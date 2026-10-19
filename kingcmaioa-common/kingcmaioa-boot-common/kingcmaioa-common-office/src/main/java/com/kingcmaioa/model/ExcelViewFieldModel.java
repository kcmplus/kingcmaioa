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
package com.kingcmaioa.model;

import lombok.Data;

import java.util.List;

/**
 * 导入预览表头对象
 *
 * @author KINGCMAIOA开发平台组
 * @version v5.0.0
 * @copyright 高玥贸易有限公司
 * @date 2024/5/18 11:38:15
 */
@Data
public class ExcelViewFieldModel {
    
    private String id;
    
    private String fullName;
    
    private String kingcmaioaKey;
    
    private List<ExcelViewFieldModel> children;
    
    public ExcelViewFieldModel(String id, String fullName, List<ExcelViewFieldModel> children) {
        this.id = id;
        this.fullName = fullName;
        this.children = children;
    }
    
    public ExcelViewFieldModel(String id, String fullName) {
        this.id = id;
        this.fullName = fullName;
    }
    
    public ExcelViewFieldModel(String id, String fullName, String kingcmaioaKey, List<ExcelViewFieldModel> children) {
        this.id = id;
        this.fullName = fullName;
        this.kingcmaioaKey = kingcmaioaKey;
        this.children = children;
    }
    
    public ExcelViewFieldModel(String id, String fullName, String kingcmaioaKey) {
        this.id = id;
        this.fullName = fullName;
        this.kingcmaioaKey = kingcmaioaKey;
    }
}
