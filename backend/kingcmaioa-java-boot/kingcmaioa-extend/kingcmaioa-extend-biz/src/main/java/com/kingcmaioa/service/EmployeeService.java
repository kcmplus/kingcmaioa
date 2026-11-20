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
package com.kingcmaioa.service;

import com.kingcmaioa.base.service.SuperService;
import com.kingcmaioa.entity.EmployeeEntity;
import com.kingcmaioa.model.EmployeeModel;
import com.kingcmaioa.model.employee.EmployeeImportVO;
import com.kingcmaioa.model.employee.PaginationEmployee;

import java.util.List;
import java.util.Map;

/**
 * 职员信息
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 */
public interface EmployeeService extends SuperService<EmployeeEntity> {
    
    /**
     * 列表
     *
     */
    List<EmployeeEntity> getList();
    
    /**
     * 列表
     *
     */
    List<EmployeeEntity> getList(PaginationEmployee paginationEmployee);
    
    /**
     * 信息
     *
     * @param id 主键值
     */
    EmployeeEntity getInfo(String id);
    
    /**
     * 删除
     *
     * @param entity 实体对象
     */
    void delete(EmployeeEntity entity);
    
    /**
     * 创建
     *
     * @param entity 实体对象
     */
    void create(EmployeeEntity entity);
    
    /**
     * 更新
     *
     * @param id     主键值
     * @param entity 实体对象
     */
    void update(String id, EmployeeEntity entity);
    
    /**
     * 导入预览
     *
     * @param personList 实体对象
     */
    Map<String, Object> importPreview(List<EmployeeModel> personList);
    
    /**
     * 导入数据
     *
     * @param dt 数据源
     */
    EmployeeImportVO importData(List<EmployeeModel> dt);
    
    /**
     * 导出pdf
     *
     * @param list      集合数据
     * @param outputUrl 保存路径
     */
    void exportPdf(List<EmployeeEntity> list, String outputUrl);
}
