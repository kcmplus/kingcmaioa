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
package com.kingcmaioa.util.model;
import lombok.Data;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Data
public class RuleModel implements Serializable {

    /**
     * 说明
     */
    private String description;

    /**
     * 规则集合
     */
    private List<RuleModelList> ruleList = new ArrayList<>();

    /**
     * 忽略表
     */
    private List<String> ignoreTable = new ArrayList<>();

    /**
     * 关键词, 全部转大写
     */
    private List<String> reservedWords = new ArrayList<>();

    public void setReservedWords(List<String> reservedWords) {
        if(reservedWords != null){
            reservedWords.replaceAll(String::toUpperCase);
        }
        this.reservedWords = reservedWords;
    }
    
    public void setIgnoreTable(List<String> ignoreTable) {
        if(ignoreTable != null){
            ignoreTable.replaceAll(String::toUpperCase);
        }
        this.ignoreTable = ignoreTable;
    }
}
