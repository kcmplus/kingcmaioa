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
package com.kingcmaioa.onlinedev.util;

import cn.hutool.core.util.ObjectUtil;
import com.kingcmaioa.database.model.query.SuperQueryJsonModel;
import com.kingcmaioa.emnus.SearchMethodEnum;
import com.kingcmaioa.model.visualjson.FieLdsModel;
import com.kingcmaioa.model.visualjson.config.ConfigModel;
import com.kingcmaioa.permission.model.authorize.OnlineDynamicSqlModel;
import lombok.Data;
import org.mybatis.dynamic.sql.AndOrCriteriaGroup;
import org.mybatis.dynamic.sql.BindableColumn;
import org.mybatis.dynamic.sql.DerivedColumn;
import org.mybatis.dynamic.sql.SqlBuilder;
import org.mybatis.dynamic.sql.SqlTable;
import org.mybatis.dynamic.sql.VisitableCondition;

import java.util.ArrayList;
import java.util.List;

@Data
public class OnlineQuerySqlUtils {
    
    /**
     * 运算符
     */
    private SearchMethodEnum symbol;
    
    /**
     * 逻辑拼接符号
     */
    private boolean and;
    
    /**
     * 组件标识
     */
    private String kingcmaioaKey;
    
    /**
     * 字段key
     */
    private String vModel;
    
    /**
     * 自定义的值
     */
    private Object fieldValue;
    
    /**
     * 自定义的值2
     */
    private Object fieldValueTwo;
    
    private VisitableCondition<Object> sqlCondition = null;
    
    private BindableColumn<Object> sqlColumn = null;
    
    private List<AndOrCriteriaGroup> groupList = new ArrayList<>();
    
    private boolean isSqlServer = false;
    
    private boolean isOracle = false;
    
    private boolean isAddMatchLogic = false;
    
    private List<String> dataList = new ArrayList<>();
    
    public List<AndOrCriteriaGroup> getSuperSql(List<SuperQueryJsonModel> conditionList,
            List<OnlineDynamicSqlModel> sqlModelList, String databaseProductName, String matchLogic) {
        isSqlServer = "Microsoft SQL Server".equalsIgnoreCase(databaseProductName);
        isOracle = "oracle".equalsIgnoreCase(databaseProductName);
        isAddMatchLogic = SearchMethodEnum.AND.getSymbol().equalsIgnoreCase(matchLogic);
        List<AndOrCriteriaGroup> groupQueryList = new ArrayList<>();
        OnlineProductSqlUtils.superList(conditionList);
        for (SuperQueryJsonModel queryJsonModel : conditionList) {
            List<FieLdsModel> fieLdsModelList = queryJsonModel.getGroups();
            String logic = queryJsonModel.getLogic();
            and = SearchMethodEnum.AND.getSymbol().equalsIgnoreCase(logic);
            List<AndOrCriteriaGroup> groupListAll = new ArrayList<>();
            for (FieLdsModel fieLdsModel : fieLdsModelList) {
                ConfigModel config = fieLdsModel.getConfig();
                sqlCondition = null;
                sqlColumn = null;
                groupList = new ArrayList<>();
                kingcmaioaKey = config.getKingcmaioaKey();
                symbol = SearchMethodEnum.getSearchMethod(fieLdsModel.getSymbol());
                vModel = fieLdsModel.getVModel();
                fieldValue = fieLdsModel.getFieldValueOne();
                fieldValueTwo = fieLdsModel.getFieldValueTwo();
                dataList = fieLdsModel.getDataList();
                String tableName = ObjectUtil.isNotEmpty(config.getRelationTable()) ? config.getRelationTable()
                        : config.getTableName();
                OnlineDynamicSqlModel onlineDynamicSqlModel = sqlModelList.stream()
                        .filter(sql -> sql.getTableName().equals(tableName))
                        .findFirst()
                        .orElse(null);
                if (onlineDynamicSqlModel != null) {
                    getSymbolWrapper(onlineDynamicSqlModel);
                    groupListAll.addAll(groupList);
                }
            }
            if (!groupListAll.isEmpty()) {
                if (isAddMatchLogic) {
                    groupQueryList.add(SqlBuilder.and(DerivedColumn.of("1"), SqlBuilder.isEqualTo(and ? 1 : 2),
                            groupListAll.toArray(new AndOrCriteriaGroup[0])));
                } else {
                    groupQueryList.add(SqlBuilder.or(DerivedColumn.of("1"), SqlBuilder.isEqualTo(and ? 1 : 2),
                            groupListAll.toArray(new AndOrCriteriaGroup[0])));
                }
            }
        }
        return groupQueryList;
    }
    
    private void getSymbolWrapper(OnlineDynamicSqlModel onlineDynamicSqlModel) {
        SqlTable sqlTable = onlineDynamicSqlModel.getSqlTable();
        sqlColumn = sqlTable.column(vModel);
        List<AndOrCriteriaGroup> list = new ArrayList<>();
        switch (symbol) {
            case IS_NULL:
                sqlCondition = SqlBuilder.isNull();
                list.add(SqlBuilder.and(sqlTable.column(vModel), sqlCondition));
                break;
            case IS_NOT_NULL:
                sqlCondition = SqlBuilder.isNotNull();
                list.add(SqlBuilder.and(sqlTable.column(vModel), sqlCondition));
                break;
            case EQUAL:
                sqlCondition = SqlBuilder.isEqualTo(fieldValue);
                list.add(SqlBuilder.and(sqlTable.column(vModel), sqlCondition));
                break;
            case NOT_EQUAL:
                sqlCondition = SqlBuilder.isNotEqualTo(fieldValue);
                list.add(SqlBuilder.and(sqlTable.column(vModel), sqlCondition));
                break;
            case GREATER_THAN:
                sqlCondition = SqlBuilder.isGreaterThan(fieldValue);
                list.add(SqlBuilder.and(sqlTable.column(vModel), sqlCondition));
                break;
            case LESS_THAN:
                sqlCondition = SqlBuilder.isLessThan(fieldValue);
                list.add(SqlBuilder.and(sqlTable.column(vModel), sqlCondition));
                break;
            case GREATER_THAN_OR_EQUAL:
                sqlCondition = SqlBuilder.isGreaterThanOrEqualTo(fieldValue);
                list.add(SqlBuilder.and(sqlTable.column(vModel), sqlCondition));
                break;
            case LESS_THAN_OR_EQUAL:
                sqlCondition = SqlBuilder.isLessThanOrEqualTo(fieldValue);
                list.add(SqlBuilder.and(sqlTable.column(vModel), sqlCondition));
                break;
            case LIKE:
                if (isSqlServer) {
                    fieldValue = String.valueOf(fieldValue).replace("\\[", "[[]");
                }
                sqlCondition = SqlBuilder.isLike("%" + fieldValue + "%");
                list.add(SqlBuilder.and(sqlTable.column(vModel), sqlCondition));
                break;
            case NOT_LIKE:
                if (isSqlServer) {
                    fieldValue = String.valueOf(fieldValue).replace("\\[", "[[]");
                }
                sqlCondition = SqlBuilder.isNotLike("%" + fieldValue + "%");
                list.add(SqlBuilder.and(sqlTable.column(vModel), sqlCondition));
                break;
            case INCLUDED:
            case NOT_INCLUDED:
                getInWrapper(sqlTable, list);
                break;
            case BETWEEN:
                sqlCondition = SqlBuilder.isBetween(fieldValue).and(fieldValueTwo);
                list.add(SqlBuilder.and(sqlTable.column(vModel), SqlBuilder.isBetween(fieldValue).and(fieldValueTwo)));
                break;
            default:
                break;
        }
        if (!list.isEmpty()) {
            int n = 1;
            if (symbol.equals(SearchMethodEnum.INCLUDED)) {
                n = 2;
            }
            if (and) {
                groupList.add(SqlBuilder.and(DerivedColumn.of("1"), SqlBuilder.isEqualTo(n),
                        list.toArray(new AndOrCriteriaGroup[0])));
            } else {
                groupList.add(SqlBuilder.or(DerivedColumn.of("1"), SqlBuilder.isEqualTo(n),
                        list.toArray(new AndOrCriteriaGroup[0])));
            }
        }
    }
    
    private void getInWrapper(SqlTable sqlTable, List<AndOrCriteriaGroup> list) {
        for (String value : dataList) {
            if (isSqlServer) {
                value = String.valueOf(value).replace("\\[", "[[]");
            }
            if (SearchMethodEnum.INCLUDED.equals(symbol)) {
                sqlCondition = SqlBuilder.isLike("%" + value + "%");
                list.add(SqlBuilder.or(sqlTable.column(vModel), SqlBuilder.isLike("%" + value + "%")));
            } else {
                sqlCondition = SqlBuilder.isNotLike("%" + value + "%");
                list.add(SqlBuilder.and(sqlTable.column(vModel), SqlBuilder.isNotLike("%" + value + "%")));
            }
        }
    }
    
}
