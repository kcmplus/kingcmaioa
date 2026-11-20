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
package com.kingcmaioa.base.service;

import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.entity.DataSetEntity;
import com.kingcmaioa.base.model.datainterface.DataInterfacePage;
import com.kingcmaioa.base.model.dataset.DataSetAllParam;
import com.kingcmaioa.base.model.dataset.DataSetDesModel;
import com.kingcmaioa.base.model.dataset.DataSetFieldsForm;
import com.kingcmaioa.base.model.dataset.DataSetPagination;
import com.kingcmaioa.base.model.dataset.DataSetQuery;
import com.kingcmaioa.base.model.dataset.TableTreeModel;
import com.kingcmaioa.base.model.dataset.fieldmodel.FieldJsonModel;

import java.util.List;
import java.util.Map;

/**
 * 数据集合
 *
 * @author KINGCMAIOA开发平台组
 * @version v5.0.0
 * @copyright 高玥贸易有限公司
 * @date 2024/5/7 9:15:47
 */
public interface DataSetService extends SuperService<DataSetEntity> {
    
    /**
     * 获取关键数据集列表
     */
    List<DataSetEntity> getList(DataSetPagination pagination);
    
    List<DataSetEntity> getList(List<String> ids);
    
    List<DataSetEntity> getList(boolean enabled);
    
    boolean create(DataSetEntity entity);
    
    boolean update(String id, DataSetEntity entity);
    
    boolean delete(String id);
    
    DataSetEntity getInfo(String id);
    
    DataSetEntity getByEnCode(String enCode);
    
    /**
     * 判断名称或者编码是否已存在
     *
     * @param id
     * @param fullName
     * @param enCode
     * @return
     */
    boolean isExist(String id, String fullName, String enCode);
    
    /**
     * 获取数据集输出字段
     *
     * @param form 数据集参数
     * @return 打印树形模型
     */
    List<TableTreeModel> getFields(DataSetFieldsForm form);
    
    /**
     * 拼接sql
     */
    Map<String, Object> getDataList(DataSetQuery query);
    
    /**
     * 调用数据
     *
     * @param id  接口id
     * @param map 参数map
     * @return
     */
    ActionResult<Object> callData(String id, Map<String, Object> map);
    
    Object callData(DataSetEntity entity, Map<String, Object> map);
    
    /**
     * 分页数据
     *
     * @param id   接口id
     * @param page 参数page
     * @return
     */
    ActionResult<Object> actionsList(String id, DataInterfacePage page);
    
    /**
     * 分页数据回显
     *
     * @param id   接口id
     * @param page 参数page
     * @return
     */
    List<Map<String, Object>> infoByIds(String id, DataInterfacePage page);
    
    /**
     * 未保存直接获取返回结果
     *
     * @param form 设计表单信息
     */
    FieldJsonModel getRes(DataSetDesModel form);
    
    /**
     * 调用全部数据的接口（数据转换用）
     */
    ActionResult<Object> callDataAll(DataSetAllParam param);
}
