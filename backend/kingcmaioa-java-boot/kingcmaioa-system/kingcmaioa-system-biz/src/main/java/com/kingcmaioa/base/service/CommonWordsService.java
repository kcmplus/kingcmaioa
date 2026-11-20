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

import com.kingcmaioa.base.entity.CommonWordsEntity;
import com.kingcmaioa.base.model.commonword.ComWordsPagination;

import java.util.List;

/**
 * 审批常用语 Service
 *
 * @author KINGCMAIOA开发平台组
 * @version v3.4.6 @copyright 高玥贸易有限公司
 * @date 2023-01-06
 */
public interface CommonWordsService extends SuperService<CommonWordsEntity> {
    
    /**
     * 系统常用语列表
     *
     * @param comWordsPagination 页面对象
     * @return 打印实体类
     */
    List<CommonWordsEntity> getSysList(ComWordsPagination comWordsPagination, Boolean currentSysFlag);
    
    /**
     * 个人常用语列表
     *
     * @param type 类型
     * @return 集合
     */
    List<CommonWordsEntity> getListModel(String type);
    
    /**
     * 系统是否被使用
     *
     * @param systemId 系统ID
     * @return 返回判断
     */
    Boolean existSystem(String systemId);
    
    /**
     * 常用语判重
     *
     * @param id              原id
     * @param commonWordsText 常用语
     * @return 返回判断
     */
    Boolean existCommonWord(String id, String commonWordsText, Integer commonWordsType);
    
    /**
     * 添加常用语次数
     *
     * @param commonWordsText 常用语
     */
    void addCommonWordsNum(String commonWordsText);
    
}
