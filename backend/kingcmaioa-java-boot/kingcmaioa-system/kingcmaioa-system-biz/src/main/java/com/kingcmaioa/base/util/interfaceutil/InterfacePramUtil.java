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
package com.kingcmaioa.base.util.interfaceutil;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import com.kingcmaioa.base.entity.DataInterfaceVariateEntity;
import com.kingcmaioa.base.mapper.DataInterfaceVariateMapper;
import com.kingcmaioa.base.model.datainterface.DataInterfaceModel;
import com.kingcmaioa.base.model.enums.DataItfTypeEnum;
import com.kingcmaioa.base.service.DbLinkService;
import com.kingcmaioa.config.ConfigValueUtil;
import com.kingcmaioa.constant.DataInterfaceVarConst;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.database.model.entity.DbLinkEntity;
import com.kingcmaioa.database.util.DataSourceUtil;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.model.SystemParamModel;
import com.kingcmaioa.permission.model.authorize.AuthorizeConditionEnum;
import com.kingcmaioa.permission.service.UserService;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.context.SpringContext;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * 数据接口参数处理工具类
 *
 * @author KINGCMAIOA开发平台组
 * @version v7.0.0
 * @copyright 高玥贸易有限公司
 * @date 2026/3/23 17:12:08
 */
public class InterfacePramUtil {
    
    //输入参数正则表达式
    public static final String REX_IN_PARAM = "\\$\\{([a-zA-Z_][a-zA-Z0-9_]*)}";
    
    //系统参数正则匹配
    public static final String REX_SYS_PARAM = "@([a-zA-Z_][a-zA-Z0-9_]*)";
    
    //变量参数正则匹配-变量全名(接口编码.变量名)
    public static final String REX_VAR_PARAM_FULL = "\\{@([a-zA-Z0-9][a-zA-Z0-9_.]*)}";
    
    private static final UserService USER_API = SpringContext.getBean(UserService.class);
    
    private static final DataSourceUtil DATASOURCE_UTILS = SpringContext.getBean(DataSourceUtil.class);
    
    private static final DbLinkService DBLINK_SERVICE = SpringContext.getBean(DbLinkService.class);
    
    private static final ConfigValueUtil CONFIG_UTIL = SpringContext.getBean(ConfigValueUtil.class);
    
    private static final DataInterfaceVariateMapper VARIATE_MAPPER = SpringContext.getBean(
            DataInterfaceVariateMapper.class);
    
    InterfacePramUtil() {
    }
    
    //获取用户相关系统变量
    public static Map<String, String> getSysValueMap(String str) {
        return USER_API.getSystemFieldValue(new SystemParamModel(str));
    }
    
    //获取数据连接
    public static DbLinkEntity getDbLinkEntity(String dbLinkId) {
        // SQL调用
        DbLinkEntity linkEntity = DBLINK_SERVICE.getInfo(dbLinkId);
        if (linkEntity == null) {
            linkEntity = BeanUtil.copyProperties(DATASOURCE_UTILS, DbLinkEntity.class);
        }
        return linkEntity;
    }
    
    //获取变量值
    public static DataInterfaceVariateEntity getVariateById(String vId) {
        return VARIATE_MAPPER.getInfo(vId);
    }
    
    //获取变量值
    public static DataInterfaceVariateEntity getVariateByFullCode(String fullCode) {
        return VARIATE_MAPPER.getVariateByFullCode(fullCode);
    }
    
    //获取后端路由
    public static String getApiDomain() {
        return CONFIG_UTIL.getApiDomain();
    }
    
    /**
     * 按sourceType替换数据接口参数
     *
     * @param paramMap 参数对象
     */
    public static void paramValue(Map<String, Object> paramMap) {
        if (paramMap != null && paramMap.get("paramList") != null) {
            List<DataInterfaceModel> listJson = JsonUtil.getJsonToList(paramMap.get("paramList"),
                    DataInterfaceModel.class);
            if (CollUtil.isNotEmpty(listJson)) {
                //获取系统参数
                Map<String, String> systemFieldValue = getSysValueMap(JsonUtil.getObjectToString(listJson));
                Map<String, Object> map = new HashMap<>();
                for (DataInterfaceModel item : listJson) {
                    if (item.getSourceType() != null) {
                        switch (item.getSourceType()) {
                            //字段
                            case 1:
                                map.put(item.getField(), item.getDefaultValue());
                                break;
                            //自定义
                            case 2:
                                map.put(item.getField(), item.getRelationField());
                                break;
                            //为空
                            case 3:
                                map.put(item.getField(), "");
                                break;
                            //系统参数
                            case 4:
                                map.put(item.getField(), getSystemFieldValue(item, systemFieldValue));
                                break;
                            default:
                                map.put(item.getField(), item.getDefaultValue());
                                break;
                        }
                    } else {
                        map.put(item.getField(), item.getDefaultValue());
                    }
                }
                paramMap.putAll(map);
            }
        }
    }
    
    /**
     * 获取系统参数值
     *
     * @param templateJsonModel 参数模型
     */
    public static String getSystemFieldValue(DataInterfaceModel templateJsonModel,
            Map<String, String> systemFieldValue) {
        String relationField = templateJsonModel.getRelationField();
        String dataValue;
        if (AuthorizeConditionEnum.FORMID.getCondition().equals(relationField)) {
            dataValue = String.valueOf(templateJsonModel.getDefaultValue());
        } else if (AuthorizeConditionEnum.getResListType().contains(relationField)) {
            List<String> strings = StringUtil.isNotEmpty(systemFieldValue.get(relationField)) ? JsonUtil.getJsonToList(
                    systemFieldValue.get(relationField), String.class) : Collections.emptyList();
            dataValue = CollUtil.isEmpty(strings) ? "" : String.join(",", strings);
        } else if (systemFieldValue.containsKey(relationField)) {
            dataValue = systemFieldValue.get(relationField);
        } else {
            dataValue = String.valueOf(templateJsonModel.getDefaultValue());
        }
        return dataValue;
    }
    
    /**
     * 检查参数是够必填或类型是否正确
     *
     * @param parameterJson 参数json
     * @param map           参数map
     */
    public static void checkRequestParams(String parameterJson, Map<String, Object> map, boolean isApi) {
        List<DataInterfaceModel> dataInterfaceModelList = JsonUtil.getJsonToList(parameterJson,
                DataInterfaceModel.class);
        if (CollUtil.isEmpty(dataInterfaceModelList)) {
            return;
        }
        // 默认值填入
        for (DataInterfaceModel model : dataInterfaceModelList) {
            String field = model.getField();
            Object defaultValue = model.getDefaultValue();
            if (Objects.isNull(map.get(field)) || StringUtil.isEmpty(map.get(field).toString())) {
                map.put(field, defaultValue);
            }
            // 必填判断
            checkRequired(map, model, isApi);
        }
        // keyword替换避免null，没有值以空字符串替换，用于满足部分语法
        map.put(DataInterfaceVarConst.KEYWORD, map.get(DataInterfaceVarConst.KEYWORD) != null && StringUtil.isNotEmpty(
                map.get(DataInterfaceVarConst.KEYWORD).toString()) ? map.get(DataInterfaceVarConst.KEYWORD) : "");
    }
    
    /**
     * 验证必填
     */
    private static void checkRequired(Map<String, Object> map, DataInterfaceModel model, boolean isApi) {
        Object value = map.get(model.getField());
        // 验证是否必填
        if (model.getRequired() == 1 && (Objects.isNull(value) || StringUtil.isEmpty(value.toString()))) {
            throw new DataException(model.getField() + MsgCode.VS015.get());
        }
        DataItfTypeEnum typeEnum = DataItfTypeEnum.get(model.getDataType());
        //判断填写字段类型是否匹配
        if (!Objects.isNull(value) && !typeEnum.checkParam(map, model.getField(), isApi)) {
            throw new DataException("类型必须为" + typeEnum.getName());
        }
        
        // 非必填字符串给默认空白字符串
        if (Objects.isNull(map.get(model.getField())) && DataItfTypeEnum.VARCHAR.equals(typeEnum)) {
            map.put(model.getField(), "");
        }
    }
}
