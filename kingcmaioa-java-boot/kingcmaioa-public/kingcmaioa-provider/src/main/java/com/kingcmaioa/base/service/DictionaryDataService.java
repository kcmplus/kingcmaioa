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
import com.kingcmaioa.base.entity.DictionaryDataEntity;
import com.kingcmaioa.base.model.dictionarytype.DictionaryExportModel;
import com.kingcmaioa.base.vo.DownloadVO;
import com.kingcmaioa.exception.DataException;

import java.util.List;

/**
 * 字典数据
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2023/09/27
 */
public interface DictionaryDataService extends SuperService<DictionaryDataEntity> {
    
    /**
     * 列表
     *
     * @param dictionaryTypeId 字段分类id
     * @param enable           是否只看有效
     * @return ignore
     */
    List<DictionaryDataEntity> getList(String dictionaryTypeId, Boolean enable);
    
    /**
     * 列表
     *
     * @param dictionaryTypeId 类别主键
     * @return ignore
     */
    List<DictionaryDataEntity> getList(String dictionaryTypeId);
    
    /**
     * 列表
     *
     * @param dictionaryTypeId 类别主键(在线开发数据转换)
     * @return ignore
     */
    List<DictionaryDataEntity> getDicList(String dictionaryTypeId);
    
    /**
     * 列表
     *
     * @param dictionaryTypeId 类别主键(在线开发数据转换)
     * @return ignore
     */
    List<DictionaryDataEntity> geDicList(String dictionaryTypeId);
    
    /**
     * 列表
     *
     * @param parentId 父级id
     * @return ignore
     */
    Boolean isExistSubset(String parentId);
    
    /**
     * 信息
     *
     * @param id 主键值
     * @return ignore
     */
    DictionaryDataEntity getInfo(String id);
    
    /**
     * 代码生成器数据字典转换
     *
     * @param value            encode 或者 id
     * @param dictionaryTypeId 类别
     */
    DictionaryDataEntity getSwapInfo(String value, String dictionaryTypeId);
    
    /**
     * 验证名称
     *
     * @param dictionaryTypeId 类别主键
     * @param fullName         名称
     * @param id               主键值
     * @return ignore
     */
    boolean isExistByFullName(String dictionaryTypeId, String fullName, String id);
    
    /**
     * 验证编码
     *
     * @param dictionaryTypeId 类别主键
     * @param enCode           编码
     * @param id               主键值
     * @return ignore
     */
    boolean isExistByEnCode(String dictionaryTypeId, String enCode, String id);
    
    /**
     * 删除
     *
     * @param entity 实体对象
     */
    void delete(DictionaryDataEntity entity);
    
    /**
     * 创建
     *
     * @param entity 实体对象
     */
    void create(DictionaryDataEntity entity);
    
    /**
     * 更新
     *
     * @param id     主键值
     * @param entity 实体对象
     * @return ignore
     */
    boolean update(String id, DictionaryDataEntity entity);
    
    /**
     * 上移
     *
     * @param id 主键值
     * @return ignore
     */
    boolean first(String id);
    
    /**
     * 下移
     *
     * @param id 主键值
     * @return ignore
     */
    boolean next(String id);
    
    /**
     * 获取名称
     *
     * @param id 主键id集合
     * @return ignore
     */
    List<DictionaryDataEntity> getDictionName(List<String> id);
    
    /**
     * 导出数据
     *
     * @param id 主键
     * @return DownloadVO
     */
    DownloadVO exportData(String id);
    
    /**
     * 导入数据
     *
     * @param exportModel ignore
     * @param type        类型
     * @return ignore
     * @throws DataException ignore
     */
    ActionResult<Object> importData(DictionaryExportModel exportModel, Integer type) throws DataException;
    
    /**
     * 根据字典分类获取 字典信息列表
     *
     */
    List<DictionaryDataEntity> getListByTypeDataCode(String typeCode);
    
    /**
     * 获取启用字典列表
     *
     */
    List<DictionaryDataEntity> getByTypeCodeEnable(String typeCode);
}
