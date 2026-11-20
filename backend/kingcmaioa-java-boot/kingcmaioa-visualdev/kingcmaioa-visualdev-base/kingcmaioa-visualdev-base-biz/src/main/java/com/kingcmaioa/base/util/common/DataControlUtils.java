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
package com.kingcmaioa.base.util.common;

import com.alibaba.fastjson2.JSON;
import com.google.common.base.Predicate;
import com.kingcmaioa.model.visualjson.FieLdsModel;
import com.kingcmaioa.model.visualjson.analysis.FormAllModel;
import com.kingcmaioa.model.visualjson.analysis.FormColumnModel;
import com.kingcmaioa.model.visualjson.analysis.FormColumnTableModel;
import com.kingcmaioa.model.visualjson.analysis.FormEnum;
import com.kingcmaioa.model.visualjson.config.RuleConfig;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.visiual.KingcmaioaKeyConsts;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

/**
 * 代码生成器数据处理工具类
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.2.0
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2024/8/26
 */
public class DataControlUtils {
    
    DataControlUtils() {
    }
    
    /**
     * 将字符串的首字母转大写
     *
     * @param name 需要转换的字符串
     */
    public static String captureName(String name) {
        char[] ch = name.toCharArray();
        for (int i = 0; i < ch.length; i++) {
            if (i == 0) {
                ch[0] = Character.toUpperCase(ch[0]);
            }
        }
        return String.valueOf(ch);
        
    }
    
    public static String initialLowercase(String name) {
        char[] ch = name.toCharArray();
        for (int i = 0; i < ch.length; i++) {
            if (i == 0) {
                ch[0] = Character.toLowerCase(ch[0]);
            }
        }
        return String.valueOf(ch);
    }
    
    public static String getPlaceholder(String kingcmaioaKey) {
        String placeholderName = "请选择";
        switch (kingcmaioaKey) {
            case KingcmaioaKeyConsts.BILLRULE:
            case KingcmaioaKeyConsts.MODIFYUSER:
            case KingcmaioaKeyConsts.CREATEUSER:
            case KingcmaioaKeyConsts.COM_INPUT:
            case KingcmaioaKeyConsts.TEXTAREA:
                placeholderName = "请输入";
                break;
            default:
                break;
        }
        return placeholderName;
    }
    
    /**
     * 去重
     *
     */
    public static <T> Predicate<T> distinctByKey(Function<? super T, ?> keyExtractor) {
        Map<Object, Boolean> seen = new ConcurrentHashMap<>();
        return t -> seen.putIfAbsent(keyExtractor.apply(t), Boolean.TRUE) == null;
    }
    
    public static FieLdsModel setAbleIDs(FieLdsModel fieLdsModel) {
        if (fieLdsModel.getAbleDepIds() != null) {
            fieLdsModel.setAbleDepIds(JSON.toJSONString(fieLdsModel.getAbleDepIds()));
        }
        if (fieLdsModel.getAblePosIds() != null) {
            fieLdsModel.setAblePosIds(JSON.toJSONString(fieLdsModel.getAblePosIds()));
        }
        if (fieLdsModel.getAbleUserIds() != null) {
            fieLdsModel.setAbleUserIds(JSON.toJSONString(fieLdsModel.getAbleUserIds()));
        }
        if (fieLdsModel.getAbleRoleIds() != null) {
            fieLdsModel.setAbleRoleIds(JSON.toJSONString(fieLdsModel.getAbleRoleIds()));
        }
        if (fieLdsModel.getAbleGroupIds() != null) {
            fieLdsModel.setAbleGroupIds(JSON.toJSONString(fieLdsModel.getAbleGroupIds()));
        }
        if (fieLdsModel.getAbleIds() != null) {
            fieLdsModel.setAbleIds(JSON.toJSONString(fieLdsModel.getAbleIds()));
        }
        //model字段验证reg转换
        if (fieLdsModel.getConfig().getRegList() != null) {
            String o1 = JSON.toJSONString(JsonUtil.getObjectToString(fieLdsModel.getConfig().getRegList()));
            fieLdsModel.getConfig().setReg(o1);
        }
        return fieLdsModel;
    }
    
    /**
     * 单据规则配置获取
     *
     */
    public static Map<String, Object> getBillRule(List<FormAllModel> formAllModel) {
        Map<String, Object> billRuleMap = new HashMap<>();
        for (FormAllModel t : formAllModel) {
            if (FormEnum.MAST.getMessage().equals(t.getKingcmaioaKey())) {
                FieLdsModel fieLdsModel = t.getFormColumnModel().getFieLdsModel();
                RuleConfig ruleJson = getRuleJson(fieLdsModel);
                if (Objects.nonNull(ruleJson)) {
                    billRuleMap.put(fieLdsModel.getVModel(), ruleJson);
                }
            }
            if (FormEnum.MAST_TABLE.getMessage().equals(t.getKingcmaioaKey())) {
                FieLdsModel fieLdsModel = t.getFormMastTableModel().getMastTable().getFieLdsModel();
                RuleConfig ruleJson = getRuleJson(fieLdsModel);
                if (Objects.nonNull(ruleJson)) {
                    billRuleMap.put(fieLdsModel.getVModel(), ruleJson);
                }
            }
            if (FormEnum.TABLE.getMessage().equals(t.getKingcmaioaKey())) {
                FormColumnTableModel childModel = t.getChildList();
                String aliasLowName = childModel.getAliasLowName();
                List<FormColumnModel> childList = childModel.getChildList();
                for (FormColumnModel child : childList) {
                    FieLdsModel fieLdsModel = child.getFieLdsModel();
                    RuleConfig ruleJson = getRuleJson(fieLdsModel);
                    if (Objects.nonNull(ruleJson)) {
                        billRuleMap.put(aliasLowName + "_" + fieLdsModel.getVModel(), ruleJson);
                    }
                }
            }
        }
        return billRuleMap;
    }
    
    private static RuleConfig getRuleJson(FieLdsModel fieLdsModel) {
        Integer ruleType = fieLdsModel.getConfig().getRuleType();
        if (Objects.equals(ruleType, 2)) {
            return fieLdsModel.getConfig().getRuleConfig();
        }
        return null;
    }
}
