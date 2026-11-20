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
package com.kingcmaioa.visual.service;

import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.base.entity.VisualdevEntity;
import com.kingcmaioa.base.model.VisualDevJsonModel;
import com.kingcmaioa.base.model.export.VisualExportVo;
import com.kingcmaioa.base.model.flow.DataModel;
import com.kingcmaioa.base.model.flow.FlowFormDataModel;
import com.kingcmaioa.base.model.flow.FlowStateModel;
import com.kingcmaioa.base.model.online.VisualdevModelDataInfoVO;
import com.kingcmaioa.exception.WorkFlowException;
import com.kingcmaioa.onlinedev.model.PaginationModel;
import com.kingcmaioa.onlinedev.model.VisualParamModel;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

public interface VisualdevApi {
    
    /**
     * 流程表单数据保存
     *
     */
    ActionResult<Object> saveOrUpdate(FlowFormDataModel flowFormDataModel);
    
    /**
     * 流程表单数据删除
     *
     */
    boolean delete(String formId, String id);
    
    /**
     * 流程表单数据详情
     *
     */
    ActionResult<Object> info(String formId, String id);
    
    /**
     * 流程表单配置
     *
     */
    VisualdevEntity getFormConfig(String formId);
    
    /**
     * 表单列表
     *
     * @param formIds 表单主键集合
     */
    List<VisualdevEntity> getFormConfigList(List<String> formIds);
    
    /**
     * 流程关联表单（一流程多表单）
     *
     */
    void saveFlowIdByFormIds(String flowId, List<String> formIds);
    
    VisualdevEntity getReleaseInfo(String formId);
    
    List<Map<String, Object>> getListWithTableList(VisualDevJsonModel visualDevJsonModel, PaginationModel pagination,
            UserInfo userInfo);
    
    VisualdevModelDataInfoVO getEditDataInfo(String id, VisualdevEntity visualdevEntity);
    
    DataModel visualCreate(VisualParamModel model) throws WorkFlowException;
    
    DataModel visualUpdate(VisualParamModel model) throws WorkFlowException;
    
    void visualDelete(VisualParamModel model) throws WorkFlowException;
    
    /**
     * 根据表名和规则删除功能表单数据
     */
    void deleteByTableName(FlowFormDataModel model) throws WorkFlowException, SQLException;
    
    /**
     * 流程状态修改
     *
     */
    void saveState(FlowStateModel model);
    
    /**
     * 获取导出列表
     *
     */
    List<VisualExportVo> getExportList(String systemId);
    
    /**
     * 应用-复制数据
     *
     */
    boolean importCopy(List<VisualExportVo> list, String systemId);
    
    void deleteBySystemId(String systemId);
}
