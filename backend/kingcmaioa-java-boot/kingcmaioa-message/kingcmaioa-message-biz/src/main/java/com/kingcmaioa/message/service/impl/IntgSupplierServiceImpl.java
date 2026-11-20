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
package com.kingcmaioa.message.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import com.aliyun.dysmsapi20170525.Client;
import com.aliyun.dysmsapi20170525.models.QuerySmsTemplateListRequest;
import com.aliyun.teaopenapi.models.Config;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.tencentcloudapi.common.Credential;
import com.tencentcloudapi.common.profile.ClientProfile;
import com.tencentcloudapi.common.profile.HttpProfile;
import com.tencentcloudapi.cvm.v20170312.CvmClient;
import com.tencentcloudapi.cvm.v20170312.models.DescribeRegionsRequest;
import com.kingcmaioa.base.ActionResult;
import com.kingcmaioa.base.entity.SuperExtendEntity;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.base.service.SysconfigService;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.message.entity.AccountEntity;
import com.kingcmaioa.message.entity.IntgSupplierEntity;
import com.kingcmaioa.message.entity.IntgSupplierTplEntity;
import com.kingcmaioa.message.entity.PaginationSupplier;
import com.kingcmaioa.message.enums.MessageEnum;
import com.kingcmaioa.message.enums.SupplierEnum;
import com.kingcmaioa.message.mapper.IntgSupplierMapper;
import com.kingcmaioa.message.model.supplier.IntgSupplierCrModel;
import com.kingcmaioa.message.model.supplier.IntgSupplierInfoVo;
import com.kingcmaioa.message.model.supplier.IntgSupplierSelectorVo;
import com.kingcmaioa.message.model.supplier.IntgSupplierUrModel;
import com.kingcmaioa.message.service.AccountService;
import com.kingcmaioa.message.service.IntgSupplierService;
import com.kingcmaioa.message.service.IntgSupplierTplService;
import com.kingcmaioa.model.SocialsSysConfig;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.RandomUtil;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class IntgSupplierServiceImpl extends SuperServiceImpl<IntgSupplierMapper, IntgSupplierEntity>
        implements IntgSupplierService {
    
    private final AccountService accountService;
    
    private final IntgSupplierTplService intgSupplierTplService;
    
    private final SysconfigService sysconfigService;
    
    @Override
    public List<IntgSupplierEntity> getList(PaginationSupplier page) {
        
        return this.baseMapper.getList(page);
    }
    
    @Override
    public ActionResult<Object> checkFullName(String id, String fullName) {
        QueryWrapper<IntgSupplierEntity> wrapper = new QueryWrapper<>();
        wrapper.lambda().eq(IntgSupplierEntity::getFullName, fullName);
        
        if (StringUtils.isNotEmpty(id)) {
            wrapper.lambda().ne(IntgSupplierEntity::getId, id);
        }
        if (baseMapper.selectCount(wrapper) > 0) {
            return ActionResult.fail("名称重复");
        }
        return ActionResult.success();
    }
    
    @Override
    public ActionResult<Object> checkEnCode(String id, String enCode) {
        QueryWrapper<IntgSupplierEntity> wrapper = new QueryWrapper<>();
        wrapper.lambda().eq(IntgSupplierEntity::getEnCode, enCode);
        
        if (StringUtils.isNotEmpty(id)) {
            wrapper.lambda().ne(IntgSupplierEntity::getId, id);
        }
        if (baseMapper.selectCount(wrapper) > 0) {
            return ActionResult.fail("编码重复");
        }
        return ActionResult.success();
    }
    
    @Override
    public void create(IntgSupplierCrModel model) {
        IntgSupplierEntity jsonToBean = JsonUtil.getJsonToBean(model, IntgSupplierEntity.class);
        baseMapper.insert(jsonToBean);
    }
    
    @Override
    public void update(IntgSupplierUrModel model) {
        IntgSupplierEntity jsonToBean = JsonUtil.getJsonToBean(model, IntgSupplierEntity.class);
        baseMapper.updateById(jsonToBean);
    }
    
    @Override
    public List<IntgSupplierSelectorVo> getSelectorList(String messageType) {
        QueryWrapper<IntgSupplierEntity> wrapper = new QueryWrapper<>();
        wrapper.lambda().eq(SuperExtendEntity.SuperExtendDEEntity::getEnabledMark, 1);
        if (StringUtils.isNotEmpty(messageType)) {
            wrapper.lambda()
                    .in(IntgSupplierEntity::getCategory,
                            Objects.requireNonNull(SupplierEnum.getByCode(messageType)).getCategoryList());
        }
        List<IntgSupplierEntity> intgSupplierEntities = baseMapper.selectList(wrapper);
        List<AccountEntity> accountEntities = accountService.getListByMessageType(messageType);
        if (CollUtil.isNotEmpty(accountEntities)) {
            List<String> collect = accountEntities.stream()
                    .map(AccountEntity::getSupplierId)
                    .filter(Objects::nonNull)
                    .collect(Collectors.toList());
            intgSupplierEntities = intgSupplierEntities.stream()
                    .filter(t -> !collect.contains(t.getId()))
                    .collect(Collectors.toList());
        }
        return JsonUtil.getJsonToList(intgSupplierEntities, IntgSupplierSelectorVo.class);
    }
    
    @Override
    public IntgSupplierInfoVo getInfo(String id) {
        LambdaQueryWrapper<IntgSupplierEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(IntgSupplierEntity::getId, id);
        IntgSupplierEntity intgSupplierEntity = baseMapper.selectOne(wrapper);
        if (BeanUtil.isEmpty(intgSupplierEntity)) {
            return null;
        }
        IntgSupplierInfoVo jsonToBean = JsonUtil.getJsonToBean(intgSupplierEntity, IntgSupplierInfoVo.class);
        
        List<IntgSupplierTplEntity> tplEntities = intgSupplierTplService.getListBySupplierId(id, null);
        String category = jsonToBean.getCategory();
        MessageEnum byCode = MessageEnum.getByCode(category);
        SocialsSysConfig socialsConfig = sysconfigService.getSocialsConfig();
        switch (Objects.requireNonNull(byCode)) {
            case QY:
                String qyhSupplierId = socialsConfig.getQyhSupplierId();
                jsonToBean.setIsEditor(!StringUtils.isNotEmpty(qyhSupplierId) || !qyhSupplierId.equals(id));
                break;
            case DING:
                String dingSupplierId = socialsConfig.getDingSupplierId();
                jsonToBean.setIsEditor(!StringUtils.isNotEmpty(dingSupplierId) || !dingSupplierId.equals(id));
                break;
            case LARK:
                String fsSupplierId = socialsConfig.getFsSupplierId();
                jsonToBean.setIsEditor(!StringUtils.isNotEmpty(fsSupplierId) || !fsSupplierId.equals(id));
                break;
            default:
                jsonToBean.setIsEditor(CollUtil.isEmpty(tplEntities));
                break;
        }
        
        return jsonToBean;
    }
    
    @Override
    public boolean copy(String id) {
        LambdaQueryWrapper<IntgSupplierEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(IntgSupplierEntity::getId, id);
        IntgSupplierEntity entity = baseMapper.selectOne(wrapper);
        if (BeanUtil.isEmpty(entity)) {
            return false;
        }
        IntgSupplierEntity supplierEntity = BeanUtil.copyProperties(entity, IntgSupplierEntity.class);
        String copyNum = UUID.randomUUID().toString().substring(0, 5);
        supplierEntity.setFullName(entity.getFullName() + ".副本" + copyNum);
        supplierEntity.setId(RandomUtil.uuId());
        String copyEncode = UUID.randomUUID().toString().substring(0, 5);
        supplierEntity.setEnCode(supplierEntity.getEnCode() + copyEncode);
        supplierEntity.setEnabledMark(0);
        supplierEntity.setCreatorTime(new Date());
        if (supplierEntity.getEnCode().length() > 50 || supplierEntity.getFullName().length() > 50) {
            throw new DataException(MsgCode.PRI006.get());
        }
        baseMapper.insert(supplierEntity);
        return true;
    }
    
    @Override
    public boolean delete(String id) {
        LambdaQueryWrapper<IntgSupplierEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(IntgSupplierEntity::getId, id);
        IntgSupplierEntity entity = baseMapper.selectOne(wrapper);
        if (BeanUtil.isEmpty(entity)) {
            return false;
        }
        List<AccountEntity> accountEntities = accountService.getListBySupplierId(id);
        if (CollUtil.isNotEmpty(accountEntities)) {
            throw new DataException("供应商被关联引用,不允许被禁用");
        }
        List<IntgSupplierTplEntity> tplEntities = intgSupplierTplService.getListBySupplierId(id, null);
        if (CollUtil.isNotEmpty(tplEntities)) {
            throw new DataException("供应商被关联引用,不允许被禁用");
        }
        baseMapper.deleteById(id);
        return true;
    }
    
    @Override
    public boolean aLiTokenCheck(String aliKey, String aliSecret) {
        try {
            Config config = new Config().setAccessKeyId(aliKey).setAccessKeySecret(aliSecret);
            Client client = new Client(config);
            QuerySmsTemplateListRequest request = new QuerySmsTemplateListRequest();
            client.querySmsTemplateList(request);
        } catch (Exception e) {
            return false;
        }
        
        return true;
    }
    
    @Override
    public boolean tecentTokenCheck(String tecentKey, String tecentSecret) {
        try {
            Credential cred = new Credential(tecentKey, tecentSecret);
            HttpProfile httpProfile = new HttpProfile();
            httpProfile.setEndpoint("cvm.tencentcloudapi.com");
            ClientProfile clientProfile = new ClientProfile();
            clientProfile.setHttpProfile(httpProfile);
            CvmClient client = new CvmClient(cred, "ap-guangzhou", clientProfile);
            DescribeRegionsRequest req = new DescribeRegionsRequest();
            client.DescribeRegions(req);
        } catch (Exception e) {
            return false;
        }
        
        return true;
    }
    
    @Override
    public boolean checkSecret(String id, String secretId, String secretKey) {
        LambdaQueryWrapper<IntgSupplierEntity> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.isNotEmpty(id)) {
            wrapper.ne(IntgSupplierEntity::getId, id);
        }
        wrapper.eq(IntgSupplierEntity::getSecretId, secretId);
        wrapper.eq(IntgSupplierEntity::getSecretKey, secretKey);
        
        return baseMapper.selectCount(wrapper) > 0;
    }
    
    @Override
    public boolean isActivated(String id, String secretId, String secretKey) {
        LambdaQueryWrapper<IntgSupplierEntity> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.isNotEmpty(id)) {
            wrapper.ne(IntgSupplierEntity::getId, id);
        }
        wrapper.eq(IntgSupplierEntity::getSecretId, secretId);
        wrapper.eq(IntgSupplierEntity::getSecretKey, secretKey);
        wrapper.eq(SuperExtendEntity.SuperExtendDEEntity::getEnabledMark, 1);
        return baseMapper.selectCount(wrapper) > 0;
    }
}
