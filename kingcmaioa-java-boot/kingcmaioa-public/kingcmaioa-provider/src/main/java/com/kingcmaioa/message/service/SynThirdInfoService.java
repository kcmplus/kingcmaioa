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
package com.kingcmaioa.message.service;

import com.kingcmaioa.base.model.synthird.PaginationSynThirdInfo;
import com.kingcmaioa.base.model.synthird.SynThirdTotal;
import com.kingcmaioa.base.service.SuperService;
import com.kingcmaioa.message.entity.SynThirdInfoEntity;
import com.kingcmaioa.message.model.SynThirdInfoVo;
import com.kingcmaioa.permission.entity.OrganizeEntity;

import java.util.List;

/**
 * 第三方工具的公司-部门-用户同步表模型
 *
 * @版本： V3.1.0
 * @版权： 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @作者： KINGCMAIOA开发平台组
 * @日期： 2021/4/23 17:29
 */
public interface SynThirdInfoService extends SuperService<SynThirdInfoEntity> {
    
    /**
     * 获取指定第三方的工具、指定数据类型的数据列表
     *
     */
    List<SynThirdInfoEntity> getList(String thirdType, String dataType);
    
    List<SynThirdInfoEntity> getList(String thirdType, String dataType, String enableMark);
    
    /**
     * 获取同步的详细信息
     *
     */
    SynThirdInfoEntity getInfo(String id);
    
    void create(SynThirdInfoEntity entity);
    
    boolean update(String id, SynThirdInfoEntity entity);
    
    void delete(SynThirdInfoEntity entity);
    
    /**
     * 获取指定第三方的工具、指定数据类型、对象ID的同步信息
     *
     */
    SynThirdInfoEntity getInfoBySysObjId(String thirdType, String dataType, String id);
    
    /**
     * 获取指定第三方的工具、指定数据类型的同步统计信息
     *
     */
    SynThirdTotal getSynTotal(String thirdType, String dataType);
    
    /**
     *
     */
    List<SynThirdInfoEntity> syncThirdInfoByType(String thirdToSysType, String dataTypeOrg, String sysToThirdType);
    
    boolean getBySysObjId(String id, String thirdType);
    
    String getSysByThird(String valueOf);
    
    String getSysByThird(String valueOf, Integer type);
    
    void initBaseDept(Long dingRootDeptId, String accessToken, String thirdType);
    
    /**
     * 获取指定第三方的工具、指定数据类型、第三方对象ID的同步信息 20220331
     *
     */
    SynThirdInfoEntity getInfoByThirdObjId(String thirdType, String dataType, String thirdObjId);
    
    /**
     * 解除绑定
     *
     */
    void clearAllSyn(Integer type);
    
    /**
     * 根据钉钉绑定组织有序获取下级组织
     */
    List<OrganizeEntity> getOrganizeEntitiesBind(String department);
    
    List<SynThirdInfoVo> getListJoin(PaginationSynThirdInfo paginationSynThirdInfo);
    
    List<SynThirdInfoEntity> getListByDepartment(String thirdTypeDing, String dataTypeOrg, String dingDepartment);
    
}
