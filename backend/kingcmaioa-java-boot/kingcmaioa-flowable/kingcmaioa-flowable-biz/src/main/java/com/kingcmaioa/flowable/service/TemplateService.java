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
package com.kingcmaioa.flowable.service;

import com.kingcmaioa.base.entity.VisualdevEntity;
import com.kingcmaioa.base.model.export.TemplateExportVo;
import com.kingcmaioa.base.service.SuperService;
import com.kingcmaioa.exception.WorkFlowException;
import com.kingcmaioa.flowable.entity.TemplateEntity;
import com.kingcmaioa.flowable.model.template.FlowByFormModel;
import com.kingcmaioa.flowable.model.template.FlowConfigModel;
import com.kingcmaioa.flowable.model.template.TemplateExportModel;
import com.kingcmaioa.flowable.model.template.TemplatePageVo;
import com.kingcmaioa.flowable.model.template.TemplatePagination;
import com.kingcmaioa.flowable.model.template.TemplateTreeListVo;
import com.kingcmaioa.flowable.model.templatejson.FlowFormModel;
import com.kingcmaioa.permission.entity.UserEntity;

import java.util.List;
import java.util.Map;

public interface TemplateService extends SuperService<TemplateEntity> {
    
    /**
     * 列表
     *
     */
    List<TemplateEntity> getList(TemplatePagination pagination);
    
    /**
     * 查询
     */
    List<TemplateEntity> getList(List<String> ids);
    
    /**
     * 列表
     *
     */
    List<TemplatePageVo> getSelector(TemplatePagination pagination);
    
    /**
     * 树形常用
     */
    List<TemplateTreeListVo> getTreeCommon();
    
    /**
     * 树形集合
     */
    List<TemplateTreeListVo> treeList(Integer formType);
    
    /**
     * 权限树形集合
     */
    List<TemplateTreeListVo> treeListWithPower();
    
    /**
     * 列表
     *
     * @param pagination 分页参数
     * @param isPage     是否分页
     */
    List<TemplateEntity> getListAll(TemplatePagination pagination, boolean isPage);
    
    /**
     * 根据版本主键集合获取流程模板集合
     *
     * @param flowIds 版本主键集合
     */
    List<TemplateEntity> getListByFlowIds(List<String> flowIds);
    
    /**
     * 信息
     *
     * @param id 主键值
     * @return ignore
     */
    TemplateEntity getInfo(String id) throws WorkFlowException;
    
    /**
     * 验证名称
     *
     * @param fullName 名称
     * @param id       主键值
     */
    boolean isExistByFullName(String fullName, String id, String systemId);
    
    /**
     * 验证编码
     *
     * @param enCode 编码
     * @param id     主键值
     */
    boolean isExistByEnCode(String enCode, String id, String systemId);
    
    /**
     * 创建
     *
     * @param entity 实体对象
     */
    void create(TemplateEntity entity, String flowXml, Map<String, Map<String, Object>> flowNodes)
            throws WorkFlowException;
    
    /**
     * 更新
     *
     * @param id     主键值
     * @param entity 实体对象
     * @return ignore
     */
    boolean update(String id, TemplateEntity entity) throws WorkFlowException;
    
    /**
     * 删除
     *
     * @param entity 实体对象
     */
    void delete(TemplateEntity entity) throws WorkFlowException;
    
    /**
     * 复制
     *
     * @param entity 实体对象
     */
    void copy(TemplateEntity entity) throws WorkFlowException;
    
    /**
     * 导出
     *
     * @param id 定义主键
     */
    TemplateExportModel export(String id) throws WorkFlowException;
    
    /**
     * 导入
     *
     * @param model 导出model
     * @param type  类型
     */
    void importData(TemplateExportModel model, String type) throws WorkFlowException;
    
    /**
     * 根据id列表查询
     */
    List<TemplateEntity> getListByIds(List<String> ids);
    
    /**
     * 查询（status为 1、2 的）
     */
    List<TemplateEntity> getListOfHidden(List<String> ids);
    
    /**
     * 根据表单主键获取流程（权限过滤）
     *
     * @param formId 表单主键
     */
    FlowByFormModel getFlowByFormId(String formId, Boolean start);
    
    /**
     * 子流程可发起人员
     *
     * @param flowId     流程主键
     * @param pagination 分页参数
     */
    List<UserEntity> getSubFlowUserList(String flowId, TemplatePagination pagination) throws WorkFlowException;
    
    /**
     * 根据模板主键获取表单
     *
     * @param templateId 流程模板主键
     */
    VisualdevEntity getFormByTemplateId(String templateId) throws WorkFlowException;
    
    /**
     * 根据模板主键获取表单主键和流程版本主键
     *
     * @param templateId 流程模板主键
     */
    FlowFormModel getFormIdAndFlowId(List<String> userId, String templateId) throws WorkFlowException;
    
    /**
     * 获取启用的流程版本的表单集合
     */
    List<String> getFormList();
    
    /**
     * 获取流程templateId和表单formId组成的map
     */
    Map<String, String> getFlowFormMap();
    
    /**
     * 收藏的流程列表
     *
     */
    List<TemplatePageVo> getCommonList(TemplatePagination pagination);
    
    String getEnCode(TemplateEntity entity);
    
    /**
     * 获取用户创建的所有模板
     *
     */
    List<TemplateEntity> getListByCreUser(String creUser);
    
    List<TemplateExportVo> getExportList(String systemId);
    
    void deleteBySystemId(String systemId);
    
    /**
     * 决策流入参
     *
     * @param id 版本主键
     */
    FlowConfigModel getDecisionInfo(String id);
}
