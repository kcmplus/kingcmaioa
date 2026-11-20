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
import com.kingcmaioa.base.entity.DataSetEntity;
import com.kingcmaioa.base.model.datainterface.DataConfigJsonModel;
import com.kingcmaioa.base.model.datainterface.SqlDateModel;
import com.kingcmaioa.base.model.dataset.fieldmodel.DataFieldModel;
import com.kingcmaioa.base.model.enums.DataItfTypeEnum;
import com.kingcmaioa.base.vo.PageListVO;
import com.kingcmaioa.base.vo.PaginationVO;
import com.kingcmaioa.constant.DataInterfaceVarConst;
import com.kingcmaioa.constant.DbSensitiveConstant;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.database.model.dbfield.DbFieldModel;
import com.kingcmaioa.database.model.dbfield.JdbcColumnModel;
import com.kingcmaioa.database.model.dto.PrepSqlDTO;
import com.kingcmaioa.database.model.entity.DbLinkEntity;
import com.kingcmaioa.database.sql.util.SqlFastUtil;
import com.kingcmaioa.database.util.ConnUtil;
import com.kingcmaioa.database.util.JdbcUtil;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.ParameterUtil;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.StringUtil;
import lombok.Cleanup;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;

import java.sql.Connection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/**
 * 数据接口调用sql
 *
 * @author KINGCMAIOA开发平台组
 * @version v7.0.0
 * @copyright 高玥贸易有限公司
 * @date 2026/3/24 10:55:45
 */
@Slf4j
public class CallSqlUtil {
    
    CallSqlUtil() {
    }
    
    /**
     * 调用查询sql
     *
     * @param entity 接口信息
     * @param map    参数
     */
    public static JSONObject callSearchSql(DataSetEntity entity, Map<String, Object> map, PaginationVO page) {
        JSONObject res;
        Map<String, Object> mapData = new HashMap<>(map);
        // 增删改调用
        if (entity.getAction() != null && !Objects.equals(entity.getAction(), 3)) {
            callSaveSql(entity.getDataConfigJson(), entity.getAction(), map);
            return null;
        }
        boolean returnList = Objects.equals(entity.getReturnType(), 1);
        boolean hasPage = Objects.equals(entity.getHasPage(), 1);
        // 配置
        DataConfigJsonModel config = JsonUtil.getJsonToBean(entity.getDataConfigJson(), DataConfigJsonModel.class);
        SqlDateModel sqlData = config.getSqlData();
        String sql = sqlData.getSql();
        // 语句验证
        if (StringUtil.isNotEmpty(ParameterUtil.checkContainsSensitive(sql, DbSensitiveConstant.PRINT_SENSITIVE))) {
            throw new DataException(MsgCode.SYS047.get());
        }
        List<Object> values = new ArrayList<>();
        
        //获取系统变量
        Map<String, Object> systemFieldValue = new HashMap<>(InterfacePramUtil.getSysValueMap(sql));
        //回显字段
        if (mapData.get(DataInterfaceVarConst.SHOWVALUE) != null) {
            systemFieldValue.put(DataInterfaceVarConst.SHOWVALUE, mapData.get(DataInterfaceVarConst.SHOWVALUE));
            String showKey = (String) mapData.get(DataInterfaceVarConst.SHOWKEY);
            // 回显sql手动拼接
            sql = "select * from (" + sql + ") as kingcmaioat where kingcmaioat." + showKey + " in (@showValue)";
        }
        mapData.putAll(systemFieldValue);
        
        // 1. 处理系统变量（@开头）
        sql = replaceParam(true, sql, mapData, values);
        
        // 2. 处理自定义变量（{xxx}格式）
        sql = replaceParam(false, sql, mapData, values);
        
        // 3.添加查询参数
        sql = addSearchSql(map, sql, values);
        
        log.info("当前执行SQL：{}", sql);
        try {
            // SQL调用
            DbLinkEntity linkEntity = InterfacePramUtil.getDbLinkEntity(config.getSqlData().getDbLinkId());
            //库兼容，json字符串
            @Cleanup Connection connection = ConnUtil.getConnOrDefault(linkEntity);
            String dbType = connection.getMetaData().getDatabaseProductName().trim();
            boolean isSqlServer = "Microsoft SQL Server".equalsIgnoreCase(dbType);
            if (isSqlServer) {
                values = values.stream().map(value -> {
                    if (value instanceof String && ((String) value).contains("[")) {
                        return ((String) value).replace("[", "[[]");
                    }
                    return value;
                }).collect(Collectors.toList());
            }
            
            //分页查询
            if (hasPage) {
                PageMethod.startPage(page.getCurrentPage().intValue(), page.getPageSize().intValue(), false);
            }
            //执行语句
            res = executeSql(page, sql, values, linkEntity, returnList, hasPage);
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
     * 执行sql
     */
    public static JSONObject executeSql(PaginationVO page, String sql, List<Object> values, DbLinkEntity linkEntity,
            boolean returnList, boolean hasPage) {
        JSONObject res = new JSONObject();
        if (StringUtil.isEmpty(sql)) {
            throw new DataException(MsgCode.DB015.get());
        }
        String sqlResStr = JsonUtil.getObjectToStringAsDate(
                JdbcUtil.queryList(new PrepSqlDTO(sql, values).withConn(linkEntity)).setIsAlias(true).get());
        
        List<Map<String, Object>> sqlResList = JsonUtil.getJsonToListMap(sqlResStr);
        if (returnList) {
            PageListVO<Map<String, Object>> pageListVO = new PageListVO<>();
            pageListVO.setList(sqlResList);
            if (hasPage) {
                List<Map<String, Object>> maps = JdbcUtil.queryList(
                        new PrepSqlDTO("SELECT COUNT(*) AS TOTAL_COUNT FROM (" + sql + ") kingcmaioac", values).withConn(
                                linkEntity)).setIsAlias(true).get();
                Object count = maps.get(0).getOrDefault("TOTAL_COUNT", maps.get(0).get("total_count"));
                page.setTotal(Integer.parseInt(count.toString()));
                pageListVO.setPagination(page);
            }
            res.putAll(JsonUtil.entityToMap(pageListVO));
        } else {
            if (CollUtil.isNotEmpty(sqlResList)) {
                res.putAll(sqlResList.get(0));
            }
        }
        return res;
    }
    
    /**
     * 添加外部查询条件
     */
    public static String addSearchSql(Map<String, Object> map, String sql, List<Object> values) {
        //封装sql---视图查询 -重新封装sql
        if (StringUtil.isNotEmpty(sql) && Objects.nonNull(map) && Objects.nonNull(map.get("searchSqlStr"))) {
            if (sql.trim().endsWith(";")) {
                sql = sql.trim();
                sql = sql.substring(0, sql.length() - 1);
            }
            sql = "select * from (" + sql + ") kingcmaioas where " + map.get("searchSqlStr");
            values.addAll(JsonUtil.getJsonToList(map.get("searchValues").toString(), Object.class));
        }
        //封装sql结束---
        return sql;
    }
    
    /**
     * 调用写入sql
     *
     * @param dataConfigJson 接口信息
     * @param action         动作(1-增加，2-修改，3-查询，4-删除)
     * @param map            参数
     */
    public static void callSaveSql(String dataConfigJson, Integer action, Map<String, Object> map) {
        Map<String, Object> mapData = new HashMap<>(map);
        // 数据配置
        DataConfigJsonModel config = JsonUtil.getJsonToBean(dataConfigJson, DataConfigJsonModel.class);
        SqlDateModel sqlData = config.getSqlData();
        String sql = sqlData.getSql();
        List<Object> values = new ArrayList<>();
        //语句验证
        checkSaveSql(action, sql);
        //获取系统变量
        Map<String, Object> systemFieldValue = new HashMap<>(InterfacePramUtil.getSysValueMap(sql));
        // 1. 处理系统变量（@开头）
        sql = replaceParam(true, sql, systemFieldValue, values);
        
        // 2. 处理自定义变量（{xxx}格式）
        sql = replaceParam(false, sql, mapData, values);
        
        log.info("当前执行SQL：{}", sql);
        try {
            // SQL调用
            DbLinkEntity linkEntity = InterfacePramUtil.getDbLinkEntity(config.getSqlData().getDbLinkId());
            JdbcUtil.creUpDe(new PrepSqlDTO(sql, values).withConn(linkEntity));
        } catch (Exception e) {
            log.error("sql语句执行失败:{}", e.getMessage(), e);
            throw new DataException("sql语句执行失败");
        }
    }
    
    /**
     * 语句验证
     */
    public static void checkSaveSql(Integer action, String sql) {
        String lsql = sql.toLowerCase();
        if (action == null) {
            return;
        }
        boolean b = (action == 1 && lsql.contains("insert")) || (action == 2 && lsql.contains("update")) || (action == 4
                && lsql.contains("delete"));
        if (!b) {
            throw new DataException(MsgCode.DB024.get());
        }
    }
    
    /**
     * 替换变量（{xxx}格式 或 @xxx）
     */
    private static String replaceParam(boolean isSys, String sql, Map<String, Object> paramMap, List<Object> values) {
        // 匹配 {xxx} 格式的自定义变量
        String regex = isSys ? InterfacePramUtil.REX_SYS_PARAM : InterfacePramUtil.REX_IN_PARAM;
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(sql);
        StringBuffer result = new StringBuffer();
        String snowId = RandomUtil.uuId();
        while (matcher.find()) {
            String allName = matcher.group(0);
            String varName = matcher.group(1);
            
            //雪花id单独处理
            if (DataInterfaceVarConst.ID.equals(allName)) {
                matcher.appendReplacement(result, "?");
                values.add(snowId);
            } else if (DataInterfaceVarConst.ID_LOT.equals(allName)) {
                matcher.appendReplacement(result, "?");
                values.add(RandomUtil.uuId());
            } else {
                Object value = null;
                if (paramMap != null) {
                    value = isSys ? paramMap.get(allName) : paramMap.get(varName);
                }
                if (value != null) {
                    // 系统变量数组强行转
                    if (isSys && value instanceof String && ((String) value).startsWith("[")
                            && ((String) value).endsWith("]")) {
                        try {
                            value = JsonUtil.getJsonToList(value.toString(), String.class);
                        } catch (Exception e) {
                            log.debug(e.getMessage());
                        }
                    }
                    if (value instanceof Collection) {
                        // 处理数组/集合类型，如 in ({userList})
                        Collection<?> collection = (Collection<?>) value;
                        if (collection.isEmpty()) {
                            // 空集合处理
                            matcher.appendReplacement(result, " ");
                        } else {
                            String placeholders = collection.stream().map(v -> "?").collect(Collectors.joining(", "));
                            matcher.appendReplacement(result, placeholders);
                            values.addAll(collection);
                        }
                    } else if (value instanceof Object[]) {
                        // 处理数组类型
                        Object[] array = (Object[]) value;
                        if (array.length == 0) {
                            // 空集合处理
                            matcher.appendReplacement(result, " ");
                        } else {
                            String placeholders = Arrays.stream(array).map(v -> "?").collect(Collectors.joining(", "));
                            matcher.appendReplacement(result, placeholders);
                            values.addAll(Arrays.asList(array));
                        }
                    } else {
                        matcher.appendReplacement(result, "?");
                        values.add(value);
                    }
                }
            }
        }
        matcher.appendTail(result);
        return result.toString();
    }
    
    public static List<DataFieldModel> getFields(SqlDateModel sqlData, Map<String, Object> map) {
        List<DataFieldModel> list = new ArrayList<>();
        Map<String, Object> mapData = new HashMap<>(map);
        // 配置
        String sql = sqlData.getSql();
        List<Object> values = new ArrayList<>();
        
        //获取系统变量
        Map<String, Object> systemFieldValue = new HashMap<>(InterfacePramUtil.getSysValueMap(sql));
        mapData.putAll(systemFieldValue);
        // 1. 处理系统变量（@开头）
        sql = replaceParam(true, sql, mapData, values);
        
        // 2. 处理自定义变量（{xxx}格式）
        sql = replaceParam(false, sql, mapData, values);
        
        try {
            // SQL调用
            DbLinkEntity linkEntity = InterfacePramUtil.getDbLinkEntity(sqlData.getDbLinkId());
            
            //执行语句
            List<List<JdbcColumnModel>> dataList = JdbcUtil.queryJdbcColumns(
                    new PrepSqlDTO(sql, values).withConn(linkEntity)).get();
            
            if (CollUtil.isNotEmpty(dataList) && CollUtil.isNotEmpty(dataList.get(0))) {
                list = getFieldMap(linkEntity, dataList.get(0));
            }
        } catch (Exception e) {
            log.error("获取字段失败:{}", e.getMessage(), e);
            throw new DataException(MsgCode.PRI007.get());
        }
        return list;
    }
    
    private static List<DataFieldModel> getFieldMap(DbLinkEntity dbLinkEntity, List<JdbcColumnModel> dbJdbcModelList) {
        List<DataFieldModel> list = new ArrayList<>();
        Map<String, List<DbFieldModel>> tableFiledsMap = new HashMap<>();
        // 部分数据库，无法从元数据中查出表、字段注释，比如Oracle
        try {
            for (JdbcColumnModel jdbcColumnModel : dbJdbcModelList) {
                if (StringUtils.isNotBlank(jdbcColumnModel.getTable()) && !tableFiledsMap.containsKey(
                        jdbcColumnModel.getTable())) {
                    tableFiledsMap.put(jdbcColumnModel.getTable(),
                            SqlFastUtil.getFieldList(dbLinkEntity, jdbcColumnModel.getTable()));
                }
            }
        } catch (Exception e) {
            throw new IllegalArgumentException(e);
        }
        
        for (JdbcColumnModel model : dbJdbcModelList) {
            // 获取表名
            String tableInfo = model.getTable();
            String fieldInfo = model.getField();
            String comment = "";
            List<DbFieldModel> dbFieldModels = tableFiledsMap.get(tableInfo);
            if (CollectionUtils.isNotEmpty(dbFieldModels)) {
                String columnComment = "";
                for (DbFieldModel column : dbFieldModels) {
                    if (column.getField().equalsIgnoreCase(fieldInfo)) {
                        columnComment = column.getFieldName();
                    }
                }
                comment = columnComment;
            }
            DataItfTypeEnum dataItfTypeEnum = DataItfTypeEnum.getByDbDataType(model.getDataType().toLowerCase());
            list.add(new DataFieldModel(model.getLabel(), dataItfTypeEnum.getCode(), comment));
        }
        return list;
    }
}
