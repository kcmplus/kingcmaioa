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

import com.kingcmaioa.base.entity.CommonVariate;
import com.kingcmaioa.base.model.variate.CommonVariateCrModel;
import com.kingcmaioa.base.model.variate.CommonVariateUpModel;
import com.kingcmaioa.base.model.variate.CommonVariateVO;
import com.kingcmaioa.base.model.variate.FuncTreeVo;
import com.kingcmaioa.base.model.variate.FunctionCategory;
import com.kingcmaioa.base.model.variate.FunctionSelectModel;
import com.kingcmaioa.base.model.variate.FunctionTypeVo;
import com.kingcmaioa.base.model.variate.PaginationVariate;
import com.kingcmaioa.base.model.variate.SystemVariateListVo;

import java.util.List;
import java.util.Map;

public interface CommonVariateService extends SuperService<CommonVariate> {
    
    List<CommonVariate> getList(PaginationVariate paginationVariate);
    
    boolean create(CommonVariateCrModel model);
    
    boolean updateByModel(CommonVariateUpModel model);
    
    void deleteById(String id);
    
    CommonVariateVO getInfoById(String id);
    
    List<FunctionTypeVo> getFunctionList(FunctionSelectModel model);
    
    FunctionCategory[] getFunctionCategoryList();
    
    List<SystemVariateListVo> getSystemVariateList(String keyword);
    
    String compute(String content, Map<String, Object> data);
    
    List<FuncTreeVo> getTree(String keyword);
    
    List<CommonVariate> getAllList();
    
    List<CommonVariate> getByEnCode(List<String> enCodeList);
    
    List<CommonVariate> getByIds(List<String> ids);
    
    Map<String, String> getValueByEnCode(Map<String, String> map);
    
    Map<String, String> getExpressionByEnCode(Map<String, String> map);
    
    Map<String, String> getResultByEnCode(Map<String, String> map);
    
    List<String> getResult(List<String> list);
    
    List<CommonVariate> getRealTimeResult(List<CommonVariate> list, Map<String, Object> data);
    
    void saveValueByMap(Map<String, String> map);
    
}
