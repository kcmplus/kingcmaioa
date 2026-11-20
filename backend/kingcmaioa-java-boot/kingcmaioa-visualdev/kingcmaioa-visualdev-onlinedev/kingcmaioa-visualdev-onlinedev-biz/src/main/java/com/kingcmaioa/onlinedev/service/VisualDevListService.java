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

import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.base.model.VisualDevJsonModel;
import com.kingcmaioa.exception.WorkFlowException;
import com.kingcmaioa.onlinedev.model.PaginationModel;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
 * 列表临时接口
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.2.0
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2024/7/28
 */
@Service
public interface VisualDevListService {
    
    /**
     * 无表数据
     *
     */
    List<Map<String, Object>> getWithoutTableData(String modelId);
    
    /**
     * 有表查询
     *
     */
    List<Map<String, Object>> getListWithTable(VisualDevJsonModel visualDevJsonModel, PaginationModel paginationModel,
            UserInfo userInfo, List<String> columnPropList);
    
    /**
     * 列表数据
     *
     */
    List<Map<String, Object>> getDataList(VisualDevJsonModel visualDevJsonModel, PaginationModel paginationModel)
            throws WorkFlowException;
    
    /**
     * 外链列表数据
     *
     */
    List<Map<String, Object>> getDataListLink(VisualDevJsonModel visualDevJsonModel, PaginationModel paginationModel)
            throws WorkFlowException;
    
    /**
     * 关联表单列表数据
     *
     */
    List<Map<String, Object>> getRelationFormList(VisualDevJsonModel visualDevJsonModel,
            PaginationModel paginationModel);
    
    /**
     * 列表数据
     */
    List<Map<String, Object>> getListWithTableList(VisualDevJsonModel visualDevJsonModel,
            PaginationModel paginationModel, UserInfo userInfo);
}
