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
package com.kingcmaioa.workflow.service;

import com.kingcmaioa.base.model.export.TemplateExportVo;
import com.kingcmaioa.flowable.entity.TemplateEntity;
import com.kingcmaioa.flowable.model.template.FlowByFormModel;
import com.kingcmaioa.flowable.model.template.TemplatePageVo;
import com.kingcmaioa.flowable.model.template.TemplatePagination;
import com.kingcmaioa.flowable.model.template.TemplateTreeListVo;
import com.kingcmaioa.flowable.model.template.TemplateUseNumVo;
import com.kingcmaioa.model.FlowWorkListVO;
import com.kingcmaioa.permission.model.user.WorkHandoverModel;

import java.util.List;

/**
 * 类的描述
 *
 * @author KINGCMAIOAKINGCMAIOA开发组
 * @version 5.0.x
 * @since 2024/5/28 15:37
 */
public interface TemplateApi {
    
    /**
     * 根据表单主键获取流程
     *
     * @param formId 表单主键
     * @param start  是否仅查询开始节点关联的表单
     */
    FlowByFormModel getFlowByFormId(String formId, Boolean start);
    
    /**
     * 流程模板获取发起节点表单id
     *
     */
    String getFormByFlowId(String templateId);
    
    /**
     * 根据流程版本获取流程基本信息
     *
     */
    List<TemplateEntity> getListByFlowIds(List<String> flowId);
    
    /**
     * 获取流程权限
     *
     */
    List<TemplateTreeListVo> treeListWithPower();
    
    /**
     * 离职交接
     *
     */
    FlowWorkListVO flowWork(String fromId);
    
    /**
     * 离职交接
     *
     */
    boolean flowWork(WorkHandoverModel workHandoverModel);
    
    /**
     * 收藏的流程列表
     *
     */
    List<TemplatePageVo> getCommonList(TemplatePagination pagination);
    
    /**
     * 获取常用流程列表
     *
     */
    List<TemplateUseNumVo> getMenuUseNum(int i, List<String> authFlowList);
    
    /**
     * 获取用户创建的所有模板
     *
     */
    List<TemplateEntity> getListByCreUser(String creUser);
    
    List<TemplateExportVo> getExportList(String systemId);
    
    boolean importCopy(List<TemplateExportVo> list, String systemId);
    
    void deleteBySystemId(String systemId);
}
