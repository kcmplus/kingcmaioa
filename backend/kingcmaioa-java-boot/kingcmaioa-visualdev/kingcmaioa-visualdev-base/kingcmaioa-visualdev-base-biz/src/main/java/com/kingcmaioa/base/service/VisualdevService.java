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

import com.kingcmaioa.base.entity.VisualdevEntity;
import com.kingcmaioa.base.model.PaginationVisualdev;
import com.kingcmaioa.base.model.export.VisualExportVo;
import com.kingcmaioa.exception.WorkFlowException;
import com.kingcmaioa.model.visualjson.TableFields;

import java.sql.SQLException;
import java.util.List;

/**
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2024/3/16
 */
public interface VisualdevService extends SuperService<VisualdevEntity> {
    
    List<VisualdevEntity> getList(PaginationVisualdev paginationVisualdev);
    
    List<VisualdevEntity> getList();
    
    List<VisualdevEntity> getPageList(PaginationVisualdev paginationVisualdev);
    
    VisualdevEntity getInfo(String id);
    
    /**
     * 获取已发布的版本, 若未发布获取当前版本
     *
     */
    VisualdevEntity getReleaseInfo(String id);
    
    Boolean create(VisualdevEntity entity);
    
    boolean update(String id, VisualdevEntity entity) throws WorkFlowException, SQLException;
    
    /**
     * 根据encode判断是否有相同值
     *
     */
    boolean getObjByEncode(String encode, Integer type);
    
    /**
     * 设置自动生成编码
     *
     */
    void setAutoEnCode(VisualdevEntity entity);
    
    /**
     * 根据name判断是否有相同值
     *
     */
    boolean getCountByName(String name, Integer type, String systemId);
    
    /**
     * 无表生成有表
     *
     */
    void createTable(VisualdevEntity entity) throws WorkFlowException, SQLException;
    
    boolean getPrimaryDbField(String linkId, String table);
    
    List<VisualdevEntity> selectorList(String systemId);
    
    /**
     * 获取关联表单字段列表
     *
     */
    List<TableFields> storedFieldList(VisualdevEntity entity);
    
    /**
     * 初始化流程状态数值
     *
     */
    void initFlowState(VisualdevEntity entity);
    
    /**
     * 获取应用下的功能列表（跨应用关联表单用）
     *
     */
    List<VisualdevEntity> getListBySystem(PaginationVisualdev paginationVisualdev);
    
    List<VisualExportVo> getExportList(String systemId);
    
    void deleteBySystemId(String systemId);
}
