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
package com.kingcmaioa.flowable.util;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.lang.PatternPool;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.ReUtil;
import com.google.common.collect.ImmutableList;
import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.base.entity.CommonVariate;
import com.kingcmaioa.emnus.SearchMethodEnum;
import com.kingcmaioa.flowable.entity.RecordEntity;
import com.kingcmaioa.flowable.entity.TaskEntity;
import com.kingcmaioa.flowable.enums.FieldEnum;
import com.kingcmaioa.flowable.model.task.FlowMethod;
import com.kingcmaioa.flowable.model.task.FlowModel;
import com.kingcmaioa.flowable.model.templatenode.nodejson.GroupsModel;
import com.kingcmaioa.flowable.model.templatenode.nodejson.ProperCond;
import com.kingcmaioa.flowable.model.templatenode.nodejson.TemplateJsonModel;
import com.kingcmaioa.permission.entity.UserEntity;
import com.kingcmaioa.util.JScriptUtil;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.visiual.KingcmaioaKeyConsts;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.text.StringSubstitutor;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.StringJoiner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * 类的描述
 *
 * @author KINGCMAIOAKINGCMAIOA开发组
 * @version 5.0.x
 * @since 2024/4/18 20:22
 */

@Component
@RequiredArgsConstructor
public class FlowJsonUtil {
    
    private static final String FALSE = Boolean.FALSE.toString();
    
    private final ServiceUtil serviceUtil;
    
    /**
     * 解析文本
     *
     * @param content 内容
     */
    private static Matcher matcher(String content) {
        String pattern = "\\{([^}]+)}";
        Pattern patternList = Pattern.compile(pattern);
        return patternList.matcher(content);
    }
    
    /**
     * 替换文本值
     *
     * @param content 内容
     * @param data    数据
     */
    public static String field(String content, Map<String, Object> data) {
        Matcher matcher = matcher(content);
        Map<String, List<String>> parameterMap = data(matcher, data);
        Map<String, Object> result = new HashMap<>();
        for (Map.Entry<String, List<String>> object : parameterMap.entrySet()) {
            String key = object.getKey();
            List<String> value = object.getValue();
            result.put(key, String.join(",", value));
        }
        StringSubstitutor strSubstitutor = new StringSubstitutor(result, "{", "}");
        return strSubstitutor.replace(content);
    }
    
    /**
     * 赋值
     *
     * @param matcher 表达式
     * @param dataAll 数据
     */
    private static Map<String, List<String>> data(Matcher matcher, Map<String, Object> dataAll) {
        Map<String, List<String>> map = new HashMap<>();
        Map<String, String> keyAll = new HashMap<>();
        while (matcher.find()) {
            String group = matcher.group().replace("{", "").replace("}", "");
            keyAll.put(group, group);
        }
        for (String id : keyAll.keySet()) {
            List<String> valueData = new ArrayList<>();
            String[] valueAll = id.split("-");
            String key = valueAll[0];
            Object childDataAll = dataAll.get(key) != null ? dataAll.get(key) : "";
            if (valueAll.length > 1) {
                String data = valueAll[1];
                if (childDataAll instanceof List) {
                    List<Map<String, Object>> childData = (List<Map<String, Object>>) childDataAll;
                    for (Map<String, Object> childDatum : childData) {
                        Object childDatas = childDatum.get(data);
                        valueData.add(childDatas + "");
                    }
                }
            } else {
                valueData.add(childDataAll + "");
            }
            map.put(id, valueData);
        }
        return map;
    }
    
    /**
     * 节点条件判断
     *
     * @param flowMethod 参数
     **/
    public boolean nodeConditionDecide(FlowMethod flowMethod) {
        List<ProperCond> conditionList = flowMethod.getConditions();
        String matchLogic = flowMethod.getMatchLogic();
        boolean flag = false;
        Map<String, Object> map = flowMethod.getFormData();
        List<String> expressionAll = new ArrayList<>();
        StringBuilder condition = new StringBuilder();
        for (ProperCond cond : conditionList) {
            StringBuilder expression = new StringBuilder();
            expression.append("(");
            String logic = cond.getLogic();
            List<GroupsModel> groups = cond.getGroups();
            for (int i = 0; i < groups.size(); i++) {
                GroupsModel groupsModel = groups.get(i);
                String contain = "!=-1";
                String field = groupsModel.getField();
                String kingcmaioaKey = groupsModel.getKingcmaioaKey();
                int fieldType = groupsModel.getFieldType();
                String symbol = groupsModel.getSymbol();
                boolean inLike = "like".equals(symbol) || "notLike".equals(symbol);
                boolean includes = "in".equals(symbol) || "notIn".equals(symbol);
                List<Object> formIncludeValue = new ArrayList<>();
                Object form = Objects.equals(FieldEnum.FIELD.getCode(), fieldType) ? formValue(flowMethod, kingcmaioaKey,
                        map.get(field), formIncludeValue) : formula(groupsModel, map, formIncludeValue);
                Object formValue = form;
                if ("<>".equals(symbol)) {
                    symbol = "!=";
                }
                int fieldValueType = groupsModel.getFieldValueType();
                String valueKingcmaioaKey =
                        StringUtil.isNotEmpty(groupsModel.getFieldValueKingcmaioaKey()) ? groupsModel.getFieldValueKingcmaioaKey()
                                : kingcmaioaKey;
                Object object = groupsModel.getFieldValue();
                
                List<Integer> valueType = ImmutableList.of(FieldEnum.CONDITION.getCode(),
                        FieldEnum.SOURCE_SYSTEM.getCode());
                Object value = null;
                List<Object> fieldIncludeValue = new ArrayList<>();
                if (valueType.contains(fieldValueType)) {
                    
                    TemplateJsonModel templateJsonModel = new TemplateJsonModel();
                    templateJsonModel.setField(String.valueOf(groupsModel.getFieldValue()));
                    templateJsonModel.setSourceType(Objects.equals(FieldEnum.CONDITION.getCode(), fieldValueType)
                            ? FieldEnum.SOURCE_SYSTEM.getCode() : FieldEnum.FIELD.getCode());
                    templateJsonModel.setRelationField(String.valueOf(groupsModel.getFieldValue()));
                    
                    TaskEntity taskEntity = flowMethod.getTaskEntity();
                    
                    Map<String, Object> mapData = new HashMap<>();
                    if (null != taskEntity && StringUtils.isNotEmpty(taskEntity.getGlobalParameter())) {
                        mapData = JsonUtil.stringToMap(taskEntity.getGlobalParameter());
                    }
                    
                    List<TemplateJsonModel> list = new ArrayList<>();
                    list.add(templateJsonModel);
                    RecordEntity recordEntity = new RecordEntity();
                    recordEntity.setNodeCode(flowMethod.getNodeCode());
                    UserEntity createUser = flowMethod.getCreateUser();
                    UserEntity delegate = flowMethod.getDelegate();
                    
                    FlowModel parameterModel = new FlowModel();
                    parameterModel.setFormData(mapData);
                    parameterModel.setRecordEntity(recordEntity);
                    parameterModel.setTaskEntity(taskEntity);
                    Map<String, String> resMap = FlowUtil.parameterMap(parameterModel, list, createUser, delegate);
                    if (includes) {
                        if (object instanceof List) {
                            try {
                                List<List<String>> dataAll = (List<List<String>>) object;
                                for (List<String> data : dataAll) {
                                    for (int s = 0; s < data.size(); s++) {
                                        if (s == data.size() - 1) {
                                            fieldIncludeValue.add("'" + data.get(s) + "'");
                                        }
                                    }
                                }
                            } catch (Exception e) {
                                List<String> fieldList = (List<String>) object;
                                for (String id : fieldList) {
                                    fieldIncludeValue.add("'" + resMap.get(id) + "'");
                                }
                            }
                        }
                    } else {
                        value = resMap.get(object);
                        if (value != null) {
                            value = "'" + value + "'";
                        }
                    }
                } else {
                    if (includes) {
                        if (object instanceof List) {
                            List<String> fieldList = new ArrayList<>();
                            try {
                                List<List<String>> dataAll = JsonUtil.getJsonToBean(object, List.class);
                                for (List<String> data : dataAll) {
                                    for (int s = 0; s < data.size(); s++) {
                                        if (s == data.size() - 1) {
                                            fieldList.add(data.get(s));
                                        }
                                    }
                                }
                            } catch (Exception e) {
                                List<String> dataAll = JsonUtil.getJsonToBean(object, List.class);
                                fieldList.addAll(dataAll);
                            }
                            for (String id : fieldList) {
                                List<Object> includeValue = new ArrayList<>();
                                if (Objects.equals(FieldEnum.CUSTOM.getCode(), fieldValueType)) {
                                    fieldValue(flowMethod, id, valueKingcmaioaKey, form, includeValue);
                                } else {
                                    fieldData(flowMethod, id, valueKingcmaioaKey, form, includeValue);
                                }
                                fieldIncludeValue.addAll(includeValue);
                            }
                        } else {
                            List<String> fieldList = ImmutableList.of(String.valueOf(object));
                            for (String id : fieldList) {
                                List<Object> includeValue = new ArrayList<>();
                                if (Objects.equals(FieldEnum.CUSTOM.getCode(), fieldValueType)) {
                                    fieldValue(flowMethod, id, valueKingcmaioaKey, form, includeValue);
                                } else {
                                    fieldData(flowMethod, id, valueKingcmaioaKey, form, includeValue);
                                }
                                fieldIncludeValue.addAll(includeValue);
                            }
                        }
                    } else {
                        value = Objects.equals(FieldEnum.CUSTOM.getCode(), fieldValueType) ? fieldValue(flowMethod,
                                object, valueKingcmaioaKey, form, fieldIncludeValue)
                                : fieldData(flowMethod, object, valueKingcmaioaKey, form, fieldIncludeValue);
                    }
                }
                Object fieldValue = value;
                String pression = formValue + symbol + fieldValue;
                // 比较的处理
                if ("<=".equals(symbol) || "<".equals(symbol) || ">".equals(symbol) || ">=".equals(symbol)) {
                    try {
                        String formValueStr = formValue == null ? "" : formValue.toString();
                        if (formValueStr.startsWith("'") && formValueStr.endsWith("'")) {
                            formValueStr = formValueStr.substring(1, formValueStr.length() - 1);
                        }
                        boolean time = ReUtil.isMatch(PatternPool.TIME, formValueStr);
                        if (time) {
                            formValueStr = DateUtil.parse(formValueStr).getTime() + "";
                        }
                        BigDecimal a = new BigDecimal(formValueStr);
                        String fieldValueStr = fieldValue == null ? "" : fieldValue.toString();
                        if (fieldValueStr.startsWith("'") && fieldValueStr.endsWith("'")) {
                            fieldValueStr = fieldValueStr.substring(1, fieldValueStr.length() - 1);
                        }
                        boolean valTime = ReUtil.isMatch(PatternPool.TIME, fieldValueStr);
                        if (valTime) {
                            fieldValueStr = DateUtil.parse(fieldValueStr).getTime() + "";
                        }
                        BigDecimal b = new BigDecimal(fieldValueStr);
                        boolean res = false;
                        if ("<=".equals(symbol)) {
                            res = a.compareTo(b) <= 0;
                        } else if ("<".equals(symbol)) {
                            res = a.compareTo(b) < 0;
                        } else if (">".equals(symbol)) {
                            res = a.compareTo(b) > 0;
                        } else if (">=".equals(symbol)) {
                            res = a.compareTo(b) >= 0;
                        }
                        pression = res + "";
                    } catch (Exception e) {
                        e.getStackTrace();
                        pression = FALSE;
                    }
                }
                if (Objects.equals(symbol, "between")) {
                    try {
                        String formValueStr = formValue == null ? "" : formValue.toString();
                        if (formValueStr.startsWith("'") && formValueStr.endsWith("'")) {
                            formValueStr = formValueStr.substring(1, formValueStr.length() - 1);
                        }
                        boolean time = ReUtil.isMatch(PatternPool.TIME, formValueStr);
                        if (time) {
                            formValueStr = DateUtil.parse(formValueStr).getTime() + "";
                        }
                        String fieldValueStr = fieldValue == null ? "" : fieldValue.toString();
                        if (fieldValueStr.startsWith("'") && fieldValueStr.endsWith("'")) {
                            fieldValueStr = fieldValueStr.substring(1, fieldValueStr.length() - 1);
                        }
                        String[] split = fieldValueStr.split(",");
                        StringBuilder json = new StringBuilder();
                        String searchModel = " && ";
                        StringJoiner joiner = new StringJoiner(searchModel);
                        json.append("(");
                        if (split.length > 1) {
                            BigDecimal a = new BigDecimal(formValueStr);
                            List<String> valueList = new ArrayList<>(Arrays.asList(fieldValueStr.split(",")));
                            for (int j = 0; j < valueList.size(); j++) {
                                String val = valueList.get(j);
                                if ("null".equals(val)) {
                                    val = "0";
                                }
                                boolean valTime = ReUtil.isMatch(PatternPool.TIME, val);
                                if (valTime) {
                                    val = DateUtil.parse(val).getTime() + "";
                                }
                                BigDecimal b = new BigDecimal(val);
                                if (j == 0) {
                                    joiner.add((a.compareTo(b) >= 0) + "");
                                } else {
                                    joiner.add((a.compareTo(b) <= 0) + "");
                                }
                            }
                            json.append(joiner);
                            json.append(")");
                            pression = json + "";
                        } else {
                            pression = formValue + "==" + fieldValue;
                        }
                    } catch (Exception e) {
                        e.getStackTrace();
                        pression = FALSE;
                    }
                }
                if (inLike) {
                    if ("notLike".equals(symbol)) {
                        contain = "==-1";
                    }
                    symbol = ".indexOf";
                    if (!(formValue instanceof CharSequence)) {
                        formValue = "'" + formValue + "'";
                    }
                    if (!(fieldValue instanceof CharSequence)) {
                        fieldValue = "'" + fieldValue + "'";
                    }
                    pression = formValue + symbol + "(" + fieldValue + ")" + contain;
                }
                if (includes) {
                    try {
                        boolean isNotIn = "notIn".equals(symbol);
                        String searchModel = isNotIn ? " && " : " || ";
                        symbol = !isNotIn ? " == " : " != ";
                        StringBuilder json = new StringBuilder();
                        json.append("(");
                        for (int formIndex = 0; formIndex < formIncludeValue.size(); formIndex++) {
                            Object formData = formIncludeValue.get(formIndex);
                            if (!(formData instanceof CharSequence)) {
                                formData = "'" + formData + "'";
                            }
                            for (int fieldIndex = 0; fieldIndex < fieldIncludeValue.size(); fieldIndex++) {
                                Object fieldData = fieldIncludeValue.get(fieldIndex);
                                if (!(fieldData instanceof CharSequence)) {
                                    fieldData = "'" + fieldData + "'";
                                }
                                json.append(formData).append(symbol).append(fieldData);
                                if (!(formIndex == formIncludeValue.size() - 1
                                        && fieldIndex == fieldIncludeValue.size() - 1)) {
                                    json.append(searchModel);
                                }
                            }
                        }
                        json.append(")");
                        pression = formIncludeValue.isEmpty() || fieldIncludeValue.isEmpty() ? FALSE : json.toString();
                    } catch (Exception e) {
                        e.getStackTrace();
                        pression = FALSE;
                    }
                }
                if (ObjectUtil.equals(symbol, "null")) {
                    pression = "(" + formValue + " == null || " + formValue + " == '')";
                }
                if (ObjectUtil.equals(symbol, "notNull")) {
                    pression = "(" + formValue + " != null && " + formValue + " != '')";
                }
                expression.append(pression);
                if (!StringUtils.isEmpty(logic) && i != groups.size() - 1) {
                    expression.append(" ").append(search(logic)).append(" ");
                }
            }
            expression.append(")");
            expressionAll.add(expression.toString());
        }
        for (int i = 0; i < expressionAll.size(); i++) {
            String script = expressionAll.get(i);
            String search = i != expressionAll.size() - 1 ? search(matchLogic) : "";
            condition.append(script).append(" ").append(search).append(" ");
        }
        try {
            flag = (Boolean) JScriptUtil.callJs(condition.toString());
        } catch (Exception e) {
            e.getStackTrace();
        }
        return flag;
    }
    
    /**
     * 条件表达式
     *
     * @param logic 条件
     */
    private String search(String logic) {
        return SearchMethodEnum.AND.getSymbol().equalsIgnoreCase(logic) ? "&&" : "||";
    }
    
    /**
     * 条件数据修改
     *
     * @param form         数据
     * @param value        数据
     * @param kingcmaioaKey      表单类型
     * @param flowMethod   参数
     * @param includeValue 包含数据
     */
    private Object fieldValue(FlowMethod flowMethod, Object value, String kingcmaioaKey, Object form,
            List<Object> includeValue) {
        UserInfo userInfo = flowMethod.getUserInfo();
        if ("currentUser".equals(value)) {
            value = userInfo.getUserId();
        }
        try {
            List<List<String>> dataAll = JsonUtil.getJsonToBean(value, List.class);
            List<String> id = new ArrayList<>();
            for (List<String> data : dataAll) {
                for (int i = 0; i < data.size(); i++) {
                    if (i == data.size() - 1) {
                        id.add(data.get(i));
                        includeValue.add("'" + data.get(i) + "'");
                    }
                }
            }
            value = String.join(",", id);
        } catch (Exception e) {
            try {
                List<String> id = new ArrayList<>();
                List<String> dataAll = JsonUtil.getJsonToList(value, String.class);
                if (KingcmaioaKeyConsts.CURRORGANIZE.equals(kingcmaioaKey)) {
                    value = dataAll.stream().filter(t -> ("'" + t + "'").equals(form)).findFirst().orElse(null);
                } else {
                    for (String data : dataAll) {
                        id.add(data);
                        includeValue.add("'" + data + "'");
                    }
                    value = String.join(",", id);
                }
            } catch (Exception ex) {
                ex.getStackTrace();
            }
        }
        if (value instanceof CharSequence) {
            value = "'" + value + "'";
        }
        if (value instanceof BigDecimal) {
            BigDecimal bigDecimal = (BigDecimal) value;
            value = new BigDecimal(bigDecimal.stripTrailingZeros().toPlainString());
        }
        if (includeValue.isEmpty()) {
            includeValue.add(value);
        }
        return value;
    }
    
    /**
     * 条件数据修改
     *
     * @param form         数据
     * @param value        数据
     * @param kingcmaioaKey      表单类型
     * @param flowMethod   参数
     * @param includeValue 包含数据
     */
    private Object fieldData(FlowMethod flowMethod, Object value, String kingcmaioaKey, Object form,
            List<Object> includeValue) {
        Map<String, Object> map = flowMethod.getFormData();
        value = map.get(value);
        UserEntity userEntity = flowMethod.getUserEntity();
        TaskEntity taskEntity = flowMethod.getTaskEntity();
        try {
            List<List<String>> dataAll = JsonUtil.getJsonToBean(value, List.class);
            List<String> id = new ArrayList<>();
            for (List<String> data : dataAll) {
                for (int i = 0; i < data.size(); i++) {
                    if (i == data.size() - 1) {
                        id.add(data.get(i));
                        includeValue.add("'" + data.get(i) + "'");
                    }
                }
            }
            value = String.join(",", id);
        } catch (Exception e) {
            try {
                List<String> id = new ArrayList<>();
                List<String> dataAll = JsonUtil.getJsonToList(value, String.class);
                if (KingcmaioaKeyConsts.CURRORGANIZE.equals(kingcmaioaKey) || KingcmaioaKeyConsts.COMSELECT.equals(kingcmaioaKey)) {
                    value = dataAll.stream().filter(t -> ("'" + t + "'").equals(form)).findFirst().orElse(null);
                } else {
                    for (String data : dataAll) {
                        id.add(data);
                        includeValue.add("'" + data + "'");
                    }
                    value = String.join(",", id);
                }
            } catch (Exception ex) {
                ex.getStackTrace();
            }
        }
        if (KingcmaioaKeyConsts.CREATETIME.equals(kingcmaioaKey)) {
            Date creatorTime = taskEntity.getCreatorTime();
            value = null == creatorTime ? null : creatorTime.getTime();
        } else if (KingcmaioaKeyConsts.CREATEUSER.equals(kingcmaioaKey)) {
            value = taskEntity.getCreatorUserId();
        } else if (KingcmaioaKeyConsts.CURRORGANIZE.equals(kingcmaioaKey)) {
            value = userEntity.getOrganizeId();
        } else if (KingcmaioaKeyConsts.CURRPOSITION.equals(kingcmaioaKey)) {
            value = userEntity.getPositionId();
        } else if (KingcmaioaKeyConsts.MODIFYTIME.equals(kingcmaioaKey)) {
            Date lastModifyTime = taskEntity.getLastModifyTime();
            value = null == lastModifyTime ? null : lastModifyTime.getTime();
        } else if (KingcmaioaKeyConsts.MODIFYUSER.equals(kingcmaioaKey)) {
            value = taskEntity.getLastModifyUserId();
        }
        if (value instanceof CharSequence) {
            value = "'" + value + "'";
        }
        if (value instanceof BigDecimal) {
            BigDecimal bigDecimal = (BigDecimal) value;
            value = new BigDecimal(bigDecimal.stripTrailingZeros().toPlainString());
        }
        if (includeValue.isEmpty()) {
            includeValue.add(value);
        }
        return value;
    }
    
    /**
     * 表单数据修改
     *
     * @param form         数据
     * @param kingcmaioaKey      表单类型
     * @param flowMethod   参数
     * @param includeValue 包含数据
     */
    private Object formValue(FlowMethod flowMethod, String kingcmaioaKey, Object form, List<Object> includeValue) {
        Object result = form;
        UserEntity userEntity = flowMethod.getUserEntity();
        TaskEntity taskEntity = flowMethod.getTaskEntity();
        try {
            List<List<String>> dataAll = JsonUtil.getJsonToBean(form, List.class);
            List<String> id = new ArrayList<>();
            for (List<String> data : dataAll) {
                for (int i = 0; i < data.size(); i++) {
                    if (i == data.size() - 1) {
                        id.add(data.get(i));
                        includeValue.add("'" + data.get(i) + "'");
                    }
                }
            }
            result = String.join(",", id);
        } catch (Exception e) {
            try {
                List<String> id = new ArrayList<>();
                List<String> dataAll = JsonUtil.getJsonToList(form, String.class);
                for (String data : dataAll) {
                    id.add(data);
                    includeValue.add("'" + data + "'");
                }
                result = String.join(",", id);
            } catch (Exception ex) {
                ex.getStackTrace();
            }
        }
        if (KingcmaioaKeyConsts.CREATETIME.equals(kingcmaioaKey)) {
            Date creatorTime = taskEntity.getCreatorTime();
            result = null == creatorTime ? null : creatorTime.getTime();
        } else if (KingcmaioaKeyConsts.CREATEUSER.equals(kingcmaioaKey)) {
            result = StringUtil.isNotEmpty(taskEntity.getDelegateUserId()) ? taskEntity.getDelegateUserId()
                    : taskEntity.getCreatorUserId();
        } else if (KingcmaioaKeyConsts.CURRORGANIZE.equals(kingcmaioaKey)) {
            result = userEntity.getOrganizeId();
        } else if (KingcmaioaKeyConsts.CURRPOSITION.equals(kingcmaioaKey)) {
            result = userEntity.getPositionId();
        } else if (KingcmaioaKeyConsts.MODIFYTIME.equals(kingcmaioaKey)) {
            Date lastModifyTime = taskEntity.getLastModifyTime();
            result = null == lastModifyTime ? null : lastModifyTime.getTime();
        } else if (KingcmaioaKeyConsts.MODIFYUSER.equals(kingcmaioaKey)) {
            result = taskEntity.getLastModifyUserId();
        }
        if (result instanceof CharSequence) {
            result = "'" + result + "'";
        }
        if (result instanceof BigDecimal) {
            BigDecimal bigDecimal = (BigDecimal) result;
            result = new BigDecimal(bigDecimal.stripTrailingZeros().toPlainString());
        }
        if (includeValue.isEmpty()) {
            includeValue.add(result);
        }
        return result;
    }
    
    /**
     * 表达式
     *
     * @param data         数据
     * @param properCond   条件
     * @param includeValue 包含数据
     */
    private Object formula(GroupsModel properCond, Map<String, Object> data, List<Object> includeValue) {
        Object result = null;
        try {
            CommonVariate commonVariate = new CommonVariate();
            commonVariate.setExpression(properCond.getField());
            commonVariate.setField(commonVariate.getId());
            Map<String, Object> variableData = serviceUtil.getVariableData(ImmutableList.of(commonVariate), data);
            result = variableData.get(commonVariate.getField());
        } catch (Exception e) {
            e.getStackTrace();
        }
        if (result != null) {
            result = "'" + result + "'";
        }
        includeValue.add(result);
        return result;
    }
    
}
