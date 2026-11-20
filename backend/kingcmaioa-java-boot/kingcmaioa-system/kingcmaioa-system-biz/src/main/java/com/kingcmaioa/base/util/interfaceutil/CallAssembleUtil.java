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

import cn.hutool.core.collection.CollUtil;
import com.alibaba.fastjson2.JSONObject;
import com.github.pagehelper.page.PageMethod;
import com.github.vertical_blank.sqlformatter.SqlFormatter;
import com.kingcmaioa.base.entity.DataSetEntity;
import com.kingcmaioa.base.model.datainterface.DataConfigJsonModel;
import com.kingcmaioa.base.model.datainterface.SqlDateModel;
import com.kingcmaioa.base.model.dataset.DsConfigFields;
import com.kingcmaioa.base.model.dataset.DsConfigModel;
import com.kingcmaioa.base.model.dataset.DsParamModel;
import com.kingcmaioa.base.model.dataset.fieldmodel.DataFieldModel;
import com.kingcmaioa.base.model.enums.DataItfTypeEnum;
import com.kingcmaioa.base.util.dataset.DataSetConfigUtil;
import com.kingcmaioa.base.vo.PaginationVO;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.database.model.entity.DbLinkEntity;
import com.kingcmaioa.database.source.DbBase;
import com.kingcmaioa.database.util.ConnUtil;
import com.kingcmaioa.database.util.DbTypeUtil;
import com.kingcmaioa.emnus.DsJoinTypeEnum;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.StringUtil;
import lombok.Cleanup;
import lombok.extern.slf4j.Slf4j;

import java.sql.Connection;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * 数据接口调用配置式
 *
 * @author KINGCMAIOA开发平台组
 * @version v7.0.0
 * @copyright 高玥贸易有限公司
 * @date 2026/3/24 10:55:45
 */
@Slf4j
public class CallAssembleUtil {
    
    CallAssembleUtil() {
    }
    
    /**
     * 获取数据
     *
     * @param entity sql参数模型
     */
    public static JSONObject callSearchSql(DataSetEntity entity, Map<String, Object> map, PaginationVO page) {
        JSONObject res = new JSONObject();
        try {
            boolean returnList = Objects.equals(entity.getReturnType(), 1);
            boolean hasPage = Objects.equals(entity.getHasPage(), 1);
            DataConfigJsonModel config = JsonUtil.getJsonToBean(entity.getDataConfigJson(), DataConfigJsonModel.class);
            SqlDateModel sqlDateModel = config.getSqlData();
            List<DsConfigModel> configSql = sqlDateModel.getConfigSql();
            List<Object> values = new ArrayList<>();
            // 接口变量里+添加系统参数
            map.putAll(InterfacePramUtil.getSysValueMap(JsonUtil.getObjectToString(configSql)));
            
            DbLinkEntity linkEntity = InterfacePramUtil.getDbLinkEntity(sqlDateModel.getDbLinkId());
            @Cleanup Connection connection = ConnUtil.getConnOrDefault(linkEntity);
            String dbType = DbTypeUtil.getDbEncodeByProductName(
                    connection.getMetaData().getDatabaseProductName().trim());
            List<DsConfigModel> dsConfigModels = DataSetConfigUtil.analyzeJson(configSql, dbType);
            
            String sql = DataSetConfigUtil.assembleSql(dsConfigModels,
                    DsParamModel.builder().dbType(dbType).values(values).systemParam(map).build());
            if (StringUtil.isNotEmpty(sql)) {
                if (DbBase.MYSQL.equals(dbType) && sql.contains(DsJoinTypeEnum.FULL_JOIN.getCode())) {
                    throw new DataException(MsgCode.SYS129.get());
                }
                
                // 添加查询参数
                sql = CallSqlUtil.addSearchSql(map, sql, values);
                
                //分页查询
                if (hasPage) {
                    PageMethod.startPage(page.getCurrentPage().intValue(), page.getPageSize().intValue(), false);
                }
                log.info("当前执行SQL：{}", sql);
                //执行语句
                res = CallSqlUtil.executeSql(page, sql, values, linkEntity, returnList, hasPage);
            }
        } catch (DataException dataE) {
            throw new DataException(dataE.getMessage());
        } catch (Exception e) {
            log.error("sql语句执行失败:{}", e.getMessage(), e);
            throw new DataException("sql语句执行失败");
        } finally {
            // 5. 核心：无论是否发生异常，都立即清理ThreadLocal
            PageMethod.clearPage();
        }
        return res;
    }
    
    /**
     * 获取预览sql
     *
     * @param sqlDateModel sql参数模型
     */
    public static String getPreviewSql(SqlDateModel sqlDateModel) {
        try {
            List<DsConfigModel> configSql = sqlDateModel.getConfigSql();
            List<Object> values = new ArrayList<>();
            
            DbLinkEntity linkEntity = InterfacePramUtil.getDbLinkEntity(sqlDateModel.getDbLinkId());
            @Cleanup Connection connection = ConnUtil.getConnOrDefault(linkEntity);
            String dbType = DbTypeUtil.getDbEncodeByProductName(
                    connection.getMetaData().getDatabaseProductName().trim());
            List<DsConfigModel> dsConfigModels = DataSetConfigUtil.analyzeJson(configSql, dbType);
            if (CollUtil.isEmpty(dsConfigModels)) {
                return "";
            }
            String sql = DataSetConfigUtil.assembleSql(dsConfigModels,
                    DsParamModel.builder().dbType(dbType).values(values).systemParam(null).build());
            if (DbBase.MYSQL.equals(dbType) && sql.contains(DsJoinTypeEnum.FULL_JOIN.getCode())) {
                throw new DataException(MsgCode.SYS129.get());
            }
            
            Object[] valueArr = new Object[values.size()];
            for (int i = 0; i < values.size(); i++) {
                if (values.get(i) instanceof String) {
                    valueArr[i] = "'" + values.get(i) + "'";
                } else {
                    valueArr[i] = values.get(i);
                }
            }
            String replace = sql.replace("?", "%s");
            String sqlValue = String.format(replace, valueArr);
            return SqlFormatter.format(sqlValue);
        } catch (DataException dataE) {
            throw new DataException(dataE.getMessage());
        } catch (Exception e) {
            log.error(e.getMessage(), e);
        }
        return "";
    }
    
    /**
     * 获取预览字段
     *
     * @param sqlDateModel sql参数模型
     */
    public static List<DataFieldModel> getFields(SqlDateModel sqlDateModel) {
        List<DataFieldModel> list = new ArrayList<>();
        try {
            List<DsConfigModel> configSql = sqlDateModel.getConfigSql();
            DbLinkEntity linkEntity = InterfacePramUtil.getDbLinkEntity(sqlDateModel.getDbLinkId());
            @Cleanup Connection connection = ConnUtil.getConnOrDefault(linkEntity);
            String dbType = DbTypeUtil.getDbEncodeByProductName(
                    connection.getMetaData().getDatabaseProductName().trim());
            List<DsConfigModel> dsConfigModels = DataSetConfigUtil.analyzeJson(configSql, dbType);
            
            //字段配置
            List<DsConfigFields> listDF = new ArrayList<>();
            DataSetConfigUtil.getAllFields(dsConfigModels, listDF);
            
            for (DsConfigFields configFields : listDF) {
                DataFieldModel fieldModel = getDataFieldModel(configFields);
                list.add(fieldModel);
            }
        } catch (Exception e) {
            log.error(e.getMessage());
        }
        return list;
    }
    
    /**
     * 组装字段
     */
    private static DataFieldModel getDataFieldModel(DsConfigFields configFields) {
        String fieldAlias = configFields.getFieldAlias();
        String filed;
        String fieldName;
        if (StringUtil.isNotEmpty(fieldAlias)) {
            filed = fieldAlias;
            fieldName = configFields.getFieldName().replace(configFields.getField(), fieldAlias);
        } else {
            filed = configFields.getField();
            fieldName = configFields.getFieldName();
        }
        DataItfTypeEnum dataItfTypeEnum = DataItfTypeEnum.getByDbDataType(configFields.getDataType().toLowerCase());
        return new DataFieldModel(filed, dataItfTypeEnum.getCode(), fieldName);
    }
    
}
