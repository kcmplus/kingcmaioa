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
package com.kingcmaioa.base.service.impl;

import com.baomidou.dynamic.datasource.annotation.DSTransactional;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import com.kingcmaioa.base.entity.SignatureEntity;
import com.kingcmaioa.base.entity.SignatureUserEntity;
import com.kingcmaioa.base.mapper.SignatureMapper;
import com.kingcmaioa.base.mapper.SignatureUserMapper;
import com.kingcmaioa.base.model.signature.InnerUserModel;
import com.kingcmaioa.base.model.signature.PaginationSignature;
import com.kingcmaioa.base.model.signature.SignatureInfoVO;
import com.kingcmaioa.base.model.signature.SignatureListByIdsModel;
import com.kingcmaioa.base.model.signature.SignatureListVO;
import com.kingcmaioa.base.model.signature.SignatureSelectorListVO;
import com.kingcmaioa.base.model.signature.SignatureUpForm;
import com.kingcmaioa.base.service.SignatureService;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.permission.entity.UserEntity;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.StringUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.StringJoiner;
import java.util.stream.Collectors;

/**
 * 电子签章
 *
 * @author KINGCMAIOA开发平台组
 * @copyright 高玥贸易有限公司
 * @date 2023/09/28
 */
@Service
@RequiredArgsConstructor
public class SignatureServiceImpl extends SuperServiceImpl<SignatureMapper, SignatureEntity>
        implements SignatureService {
    
    private final SignatureUserMapper signatureUserMapper;
    
    @Override
    public List<SignatureListVO> getList(PaginationSignature pagination) {
        List<String> list = null;
        // 有没有授权人
        if (StringUtil.isNotEmpty(pagination.getUserId())) {
            list = signatureUserMapper.getListByUserId(pagination.getUserId())
                    .stream()
                    .map(SignatureUserEntity::getSignatureId)
                    .collect(Collectors.toList());
        }
        QueryWrapper<SignatureEntity> queryWrapper = new QueryWrapper<>();
        // 不为空需要in
        if (list != null && !list.isEmpty()) {
            queryWrapper.lambda().in(SignatureEntity::getId, list);
        }
        queryWrapper.lambda()
                .and(StringUtil.isNotEmpty(pagination.getKeyword()),
                        t -> t.like(SignatureEntity::getFullName, pagination.getKeyword())
                                .or()
                                .like(SignatureEntity::getEnCode, pagination.getKeyword()));
        queryWrapper.lambda().orderByAsc(SignatureEntity::getSortCode).orderByDesc(SignatureEntity::getCreatorTime);
        Page<SignatureEntity> page = new Page<>(pagination.getCurrentPage(), pagination.getPageSize());
        IPage<SignatureEntity> iPage = this.page(page, queryWrapper);
        List<SignatureEntity> signatureEntities = pagination.setData(iPage.getRecords(), iPage.getTotal());
        List<SignatureListVO> voList = JsonUtil.getJsonToList(signatureEntities, SignatureListVO.class);
        if (!voList.isEmpty()) {
            MPJLambdaWrapper<SignatureUserEntity> wrapper = new MPJLambdaWrapper<>(SignatureUserEntity.class).select(
                            SignatureUserEntity::getSignatureId)
                    .leftJoin(UserEntity.class, UserEntity::getId, SignatureUserEntity::getUserId)
                    .select(UserEntity::getId, UserEntity::getAccount, UserEntity::getRealName);
            wrapper.in(SignatureUserEntity::getSignatureId,
                    voList.stream().map(SignatureListVO::getId).collect(Collectors.toList()));
            List<InnerUserModel> innerUserModels = signatureUserMapper.selectJoinList(InnerUserModel.class, wrapper);
            Map<String, List<InnerUserModel>> collect = innerUserModels.stream()
                    .collect(Collectors.groupingBy(InnerUserModel::getSignatureId));
            voList.forEach(t -> {
                List<InnerUserModel> userModels = collect.get(t.getId());
                if (userModels != null) {
                    StringJoiner userNames = new StringJoiner("；");
                    for (InnerUserModel userModel : userModels) {
                        StringJoiner userName = new StringJoiner("/");
                        userName.add(userModel.getRealName());
                        userName.add(userModel.getAccount());
                        userNames.add(userName.toString());
                    }
                    t.setUserIds(userNames.toString());
                }
            });
        }
        return voList;
    }
    
    @Override
    public List<SignatureEntity> getList() {
        return this.list();
    }
    
    @Override
    public List<SignatureSelectorListVO> getListByIds(SignatureListByIdsModel model) {
        return this.baseMapper.getListByIds(model);
    }
    
    @Override
    public SignatureEntity getInfoById(String id) {
        return this.baseMapper.getInfoById(id);
    }
    
    @Override
    public SignatureInfoVO getInfo(String id) {
        SignatureEntity entity = this.getInfoById(id);
        if (entity == null) {
            return null;
        }
        SignatureInfoVO vo = JsonUtil.getJsonToBean(entity, SignatureInfoVO.class);
        List<SignatureUserEntity> list = signatureUserMapper.getList(entity.getId());
        vo.setUserIds(list.stream().map(SignatureUserEntity::getUserId).collect(Collectors.toList()));
        return vo;
    }
    
    @Override
    public boolean isExistByFullName(String fullName, String id) {
        return this.baseMapper.isExistByFullName(fullName, id);
    }
    
    @Override
    public boolean isExistByEnCode(String enCode, String id) {
        return this.baseMapper.isExistByEnCode(enCode, id);
    }
    
    @Override
    @DSTransactional
    public void create(SignatureEntity entity, List<String> userIds) {
        entity.setId(RandomUtil.uuId());
        for (String userId : userIds) {
            SignatureUserEntity signatureUserEntity = new SignatureUserEntity();
            signatureUserEntity.setSignatureId(entity.getId());
            signatureUserEntity.setUserId(userId);
            signatureUserMapper.create(signatureUserEntity);
        }
        this.save(entity);
    }
    
    @Override
    @DSTransactional
    public boolean update(String id, SignatureUpForm signatureUpForm) {
        SignatureEntity signatureEntity = JsonUtil.getJsonToBean(signatureUpForm, SignatureEntity.class);
        signatureEntity.setId(id);
        signatureUserMapper.delete(id);
        for (String userId : signatureUpForm.getUserIds()) {
            SignatureUserEntity signatureUserEntity = new SignatureUserEntity();
            signatureUserEntity.setSignatureId(id);
            signatureUserEntity.setUserId(userId);
            signatureUserMapper.create(signatureUserEntity);
        }
        return this.updateById(signatureEntity);
    }
    
    @Override
    public boolean delete(String id) {
        return this.removeById(id);
    }
}
