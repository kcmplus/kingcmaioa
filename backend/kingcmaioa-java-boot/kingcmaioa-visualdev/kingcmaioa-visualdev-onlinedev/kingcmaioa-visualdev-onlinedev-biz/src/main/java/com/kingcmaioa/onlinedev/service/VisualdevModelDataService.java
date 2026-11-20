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
package com.kingcmaioa.onlinedev.service;

import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.entity.VisualdevEntity;
import com.kingcmaioa.base.model.FormDataField;
import com.kingcmaioa.base.model.VisualDevJsonModel;
import com.kingcmaioa.base.model.flow.DataModel;
import com.kingcmaioa.base.model.flow.FlowFormDataModel;
import com.kingcmaioa.base.service.SuperService;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.exception.WorkFlowException;
import com.kingcmaioa.onlinedev.entity.VisualdevModelDataEntity;
import com.kingcmaioa.onlinedev.model.PaginationModel;
import com.kingcmaioa.onlinedev.model.PaginationModelExport;
import com.kingcmaioa.onlinedev.model.RelationQuery;
import com.kingcmaioa.onlinedev.model.VisualParamModel;

import java.io.IOException;
import java.sql.SQLException;
import java.text.ParseException;
import java.util.List;
import java.util.Map;

/**
 * 0代码功能数据表 版本： V3.0.0 版权： 高玥贸易有限公司 作者： 管理员/admin 日期： 2020-07-24 11:59
 */
public interface VisualdevModelDataService extends SuperService<VisualdevModelDataEntity> {
    
    /**
     * 获取表单主表属性下拉框
     *
     */
    List<FormDataField> fieldList(String id, Integer filterType);
    
    /**
     * 弹窗数据分页
     *
     */
    List<Map<String, Object>> getPageList(VisualdevEntity visualdevEntity, PaginationModel paginationModel);
    
    List<VisualdevModelDataEntity> getList(String modelId);
    
    VisualdevModelDataEntity getInfo(String id);
    
    void delete(VisualdevModelDataEntity entity);
    
    boolean tableDelete(String id, VisualDevJsonModel visualDevJsonModel) throws SQLException;
    
    ActionResult<Object> tableDeleteMore(List<String> id, VisualDevJsonModel visualDevJsonModel) throws SQLException;
    
    List<Map<String, Object>> exportData(String[] keys, PaginationModelExport paginationModelExport,
            VisualDevJsonModel visualDevJsonModel) throws IOException, ParseException, SQLException, DataException;
    
    DataModel visualCreate(VisualParamModel visualParamModel) throws WorkFlowException;
    
    DataModel visualUpdate(VisualParamModel visualParamModel) throws WorkFlowException;
    
    void visualDelete(VisualdevEntity visualdevEntity, List<Map<String, Object>> data) throws WorkFlowException;
    
    /**
     * 根据表名和规则删除功能表单数据
     */
    void deleteByTableName(FlowFormDataModel model) throws WorkFlowException, SQLException;
    
    /**
     * 关联查询数据
     *
     */
    List<Map<String, Object>> relationQuery(VisualdevEntity visualdevEntity, RelationQuery query);
}
