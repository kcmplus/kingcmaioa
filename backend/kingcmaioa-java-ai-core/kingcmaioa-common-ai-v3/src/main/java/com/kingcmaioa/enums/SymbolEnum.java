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
package com.kingcmaioa.enums;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import lombok.Getter;
import org.apache.commons.lang3.StringUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.StringJoiner;

@Getter
public enum SymbolEnum {
    TITLE_ONE("#", "#", "#"),
    
    TITLE_TWO("##", "##", "##"),
    
    TITLE_THREE("###", "###", "###"),
    
    TITLE_FOUR("####", "####", "####"),
    
    TITLE_FIVE("#####", "#####", "#####"),
    
    HYPHEN("-", "-", "横杠"),
    
    SPACE(" ", "　 ", "空格"),
    
    SEMICOLON(";", ";", "分号"),
    
    COMMA(",", ",", "逗号"),
    
    PERIOD(".", ".", "句号"),
    
    CH_SEMICOLON("；", "；", "分号"),
    
    CH_COMMA("，", "，", "逗号"),
    
    CH_PERIOD("。", "。", "句号"),
    
    ENTER("\n", "\n", "回车"),
    
    LINE("\r", "\r", "空行"),
    
    TAB("tab", "\t", "TAB");
    
    private final String value;
    
    private final String symbol;
    
    private final String message;
    
    SymbolEnum(String value, String symbol, String message) {
        this.value = value;
        this.symbol = symbol;
        this.message = message;
    }
    
    private static SymbolEnum getValue(String value) {
        for (SymbolEnum symbol : SymbolEnum.values()) {
            if (symbol.getValue().equals(value)) {
                return symbol;
            }
        }
        return null;
    }
    
    private static List<SymbolEnum> getList(List<String> symbolList) {
        List<SymbolEnum> list = new ArrayList<>();
        Map<SymbolEnum, SymbolEnum> chMap = ImmutableMap.of(SEMICOLON, CH_SEMICOLON, COMMA, CH_COMMA, PERIOD,
                CH_PERIOD);
        for (String text : symbolList) {
            SymbolEnum symbolEnum = getValue(text);
            if (symbolEnum != null) {
                list.add(symbolEnum);
                SymbolEnum ch = chMap.get(symbolEnum);
                if (ch != null) {
                    list.add(ch);
                }
            }
        }
        return list;
    }
    
    public static String regex(List<String> symbolList) {
        String title = "(?<!#)(%s)(?!#)";
        String symbolTitle = "[%s]";
        StringJoiner symbolTitleJson = new StringJoiner("|");
        StringBuilder symbolJson = new StringBuilder();
        List<SymbolEnum> titleList = ImmutableList.of(TITLE_ONE, TITLE_TWO, TITLE_THREE, TITLE_FOUR, TITLE_FIVE);
        List<SymbolEnum> list = ImmutableList.of(HYPHEN);
        List<SymbolEnum> bolList = getList(symbolList);
        
        StringJoiner regex = new StringJoiner("|");
        for (SymbolEnum symbolEnum : bolList) {
            String symbol = symbolEnum.getSymbol();
            if (titleList.contains(symbolEnum)) {
                symbolTitleJson.add(symbol);
            } else if (list.contains(symbolEnum)) {
                regex.add(symbol);
            } else {
                symbolJson.append(symbol);
            }
        }
        
        if (StringUtils.isNotEmpty(symbolTitleJson.toString())) {
            regex.add(String.format(title, symbolTitleJson));
        }
        if (StringUtils.isNotEmpty(symbolJson.toString())) {
            regex.add(String.format(symbolTitle, symbolJson));
        }
        return regex.toString();
    }
}
