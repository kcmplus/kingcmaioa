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

import com.kingcmaioa.base.entity.SignatureEntity;
import com.kingcmaioa.base.model.signature.PaginationSignature;
import com.kingcmaioa.base.model.signature.SignatureInfoVO;
import com.kingcmaioa.base.model.signature.SignatureListByIdsModel;
import com.kingcmaioa.base.model.signature.SignatureListVO;
import com.kingcmaioa.base.model.signature.SignatureSelectorListVO;
import com.kingcmaioa.base.model.signature.SignatureUpForm;

import java.util.List;

/**
 * 电子签章
 *
 * @author KINGCMAIOA开发平台组
 * @copyright 高玥贸易有限公司
 * @date 2023/09/28
 */
public interface SignatureService extends SuperService<SignatureEntity> {
    
    /**
     * 列表
     *
     * @return 电子签章集合
     */
    List<SignatureListVO> getList(PaginationSignature pagination);
    
    /**
     * 下拉框
     *
     */
    List<SignatureEntity> getList();
    
    /**
     * 通过主键id集合获取有权限的电子签章列表
     *
     */
    List<SignatureSelectorListVO> getListByIds(SignatureListByIdsModel model);
    
    SignatureEntity getInfoById(String id);
    
    SignatureInfoVO getInfo(String id);
    
    /**
     * 验证名称
     *
     * @param fullName 名称
     * @param id       主键值
     * @return ignore
     */
    boolean isExistByFullName(String fullName, String id);
    
    /**
     * 验证编码
     *
     * @param enCode 编码
     * @param id     主键值
     * @return ignore
     */
    boolean isExistByEnCode(String enCode, String id);
    
    /**
     * 创建
     *
     * @param entity 实体对象
     */
    void create(SignatureEntity entity, List<String> userIds);
    
    /**
     * 修改
     *
     * @param signatureUpForm 实体对象
     */
    boolean update(String id, SignatureUpForm signatureUpForm);
    
    /**
     * 删除
     *
     */
    boolean delete(String id);
}
