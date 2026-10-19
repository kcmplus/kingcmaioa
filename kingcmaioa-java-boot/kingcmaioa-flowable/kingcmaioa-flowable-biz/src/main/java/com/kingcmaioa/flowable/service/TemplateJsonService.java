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
import com.kingcmaioa.base.service.SuperService;
import com.kingcmaioa.exception.WorkFlowException;
import com.kingcmaioa.flowable.entity.TemplateJsonEntity;
import com.kingcmaioa.flowable.model.templatejson.TemplateJsonInfoVO;
import com.kingcmaioa.flowable.model.templatenode.TemplateNodeUpFrom;

import java.util.List;

public interface TemplateJsonService extends SuperService<TemplateJsonEntity> {
    
    /**
     * 列表
     *
     */
    List<TemplateJsonEntity> getListByTemplateIds(List<String> id);
    
    /**
     * 列表
     *
     */
    List<TemplateJsonEntity> getList(String templateId);
    
    /**
     * 获取启用的列表
     */
    List<TemplateJsonEntity> getListOfEnable();
    
    /**
     * 信息
     *
     * @param id 主键值
     * @return ignore
     */
    TemplateJsonEntity getInfo(String id) throws WorkFlowException;
    
    /**
     * 更新
     *
     * @param id     主键值
     * @param entity 实体对象
     * @return ignore
     */
    boolean update(String id, TemplateJsonEntity entity);
    
    /**
     * 流程保存或发布
     *
     * @param from 主键值
     */
    void save(TemplateNodeUpFrom from) throws WorkFlowException;
    
    /**
     * 新增
     *
     * @param from 对象
     */
    void create(TemplateNodeUpFrom from);
    
    /**
     * 删除
     *
     * @param id 实体对象
     */
    void delete(List<String> id);
    
    /**
     * 复制
     *
     * @param entity 实体对象
     */
    void copy(TemplateJsonEntity entity, String id);
    
    /**
     * 版本详情
     *
     * @param id 版本主键
     */
    TemplateJsonInfoVO getInfoVo(String id) throws WorkFlowException;
    
    /**
     * 获取表单
     *
     * @param id 版本主键
     */
    VisualdevEntity getFormInfo(String id) throws WorkFlowException;
    
}
