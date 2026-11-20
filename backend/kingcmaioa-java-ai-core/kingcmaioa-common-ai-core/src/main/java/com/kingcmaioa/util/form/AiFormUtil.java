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
package com.kingcmaioa.util.form;

import cn.hutool.core.collection.CollUtil;
import com.kingcmaioa.constant.GenerateConstant;
import com.kingcmaioa.constants.AiConstants;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.model.ai.AiFormFieldModel;
import com.kingcmaioa.model.ai.AiFormFieldOptionModel;
import com.kingcmaioa.model.ai.AiFormModel;
import com.kingcmaioa.model.ai.VisualAiModel;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.visiual.KingcmaioaKeyConsts;
import lombok.Data;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Data
public class AiFormUtil {
    
    public static VisualAiModel formUtil(List<AiFormModel> list, String category, boolean isRandom) {
        return form(list, category, isRandom);
    }
    
    public static VisualAiModel formUtil(String content, String category, boolean isRandom) {
        try {
            int startIndex = content.indexOf("[");
            int endIndex = content.lastIndexOf("]");
            if (startIndex != -1 && endIndex != -1 && startIndex < endIndex) {
                content = content.substring(startIndex, endIndex + 1).trim();
            }
            List<AiFormModel> list = JsonUtil.getJsonToList(content, AiFormModel.class);
            return form(list, category, isRandom);
        } catch (Exception e) {
            e.getStackTrace();
        }
        return null;
    }
    
    private static List<AiFormFieldModel> getAiFormFieldModels(AiFormModel aiFormModel) {
        List<AiFormFieldModel> fields = new ArrayList<>();
        List<AiFormFieldModel> fieldList = aiFormModel.getFields();
        if (CollectionUtils.isNotEmpty(fieldList)) {
            int index = 1;
            for (AiFormFieldModel aiFormFieldModel : fieldList) {
                String fieldName = aiFormFieldModel.getFieldName();
                String kingcmaioaKey = aiFormFieldModel.getFieldComponent();
                List<AiFormFieldOptionModel> optionsList = new ArrayList<>();
                List<AiFormFieldOptionModel> fieldOptions = aiFormFieldModel.getFieldOptions();
                if (CollUtil.isNotEmpty(fieldOptions)) {
                    int num = 1;
                    for (AiFormFieldOptionModel fieldOption : fieldOptions) {
                        if (StringUtils.isNotEmpty(fieldOption.getFullName())) {
                            AiFormFieldOptionModel model = new AiFormFieldOptionModel();
                            model.setId(num + "");
                            model.setFullName(fieldOption.getFullName());
                            num++;
                            optionsList.add(model);
                        }
                    }
                }
                aiFormFieldModel.setFieldOptions(optionsList.isEmpty() ? null : optionsList);
                if (containsChinese(fieldName) || GenerateConstant.containKeyword(fieldName)) {
                    String formatIndex = String.format("%03d", index);
                    String suffix = "_num" + formatIndex;
                    aiFormFieldModel.setFieldName(kingcmaioaKey + suffix);
                    index++;
                }
                List<String> kingcmaioaKeyList = new ArrayList<>();
                for (String s : AiConstants.GEN_MODEL_COMPNENT.split("-")) {
                    if (StringUtils.isNotBlank(s)) {
                        kingcmaioaKeyList.add(s.trim());
                    }
                }
                if (!kingcmaioaKeyList.contains(kingcmaioaKey)) {
                    aiFormFieldModel.setFieldComponent(KingcmaioaKeyConsts.COM_INPUT);
                }
                //子表控件处理
                if (!Boolean.TRUE.equals(aiFormModel.getIsMain())) {
                    //子表不能有单选框，多选框-调整成下拉框
                    List<String> childNotRadio = new ArrayList<>();
                    childNotRadio.add(KingcmaioaKeyConsts.RADIO);
                    childNotRadio.add(KingcmaioaKeyConsts.CHECKBOX);
                    //子表不能有的其他控件
                    List<String> childNotOther = new ArrayList<>();
                    childNotOther.add(KingcmaioaKeyConsts.TEXTAREA);
                    childNotOther.add(KingcmaioaKeyConsts.LINK);
                    childNotOther.add(KingcmaioaKeyConsts.BUTTON);
                    childNotOther.add(KingcmaioaKeyConsts.ALERT);
                    childNotOther.add(KingcmaioaKeyConsts.BARCODE);
                    childNotOther.add(KingcmaioaKeyConsts.QR_CODE);
                    childNotOther.add(KingcmaioaKeyConsts.EDITOR);
                    if (childNotRadio.contains(kingcmaioaKey)) {
                        aiFormFieldModel.setFieldComponent(KingcmaioaKeyConsts.SELECT);
                    } else if (childNotOther.contains(kingcmaioaKey)) {
                        aiFormFieldModel.setFieldComponent(KingcmaioaKeyConsts.COM_INPUT);
                    }
                }
                
                if (containsKeyWord(aiFormFieldModel.getFieldName())) {
                    fields.add(aiFormFieldModel);
                }
            }
        }
        return fields;
    }
    
    private static boolean containsChinese(String str) {
        if (StringUtil.isEmpty(str)) {
            return true;
        }
        Pattern pattern = Pattern.compile("[\u4E00-\u9FA5]");
        Matcher matcher = pattern.matcher(str);
        return matcher.find();
    }
    
    private static boolean containsKeyWord(String str) {
        return !str.toLowerCase().endsWith("_fk");
    }
    
    private static VisualAiModel form(List<AiFormModel> list, String category, boolean isRandom) {
        if (CollectionUtils.isNotEmpty(list)) {
            VisualAiModel visualAiModel = new VisualAiModel();
            List<AiFormModel> aiModelList = new ArrayList<>();
            for (int i = 0; i < list.size(); i++) {
                AiFormModel aiFormModel = list.get(i);
                if (Objects.equals(0, i)) {
                    if (StringUtils.isEmpty(aiFormModel.getTableTitle())) {
                        throw new DataException("参数错误");
                    }
                    String copyNum = UUID.randomUUID().toString().substring(0, 5);
                    visualAiModel.setFullName(aiFormModel.getTableTitle() + (isRandom ? copyNum : ""));
                    aiFormModel.setIsMain(true);
                } else {
                    aiFormModel.setIsMain(false);
                }
                List<AiFormFieldModel> fields = getAiFormFieldModels(aiFormModel);
                aiFormModel.setFields(fields);
                aiModelList.add(aiFormModel);
            }
            visualAiModel.setCategory(category);
            visualAiModel.setAiModelList(aiModelList);
            return visualAiModel;
        }
        return null;
    }
    
}
