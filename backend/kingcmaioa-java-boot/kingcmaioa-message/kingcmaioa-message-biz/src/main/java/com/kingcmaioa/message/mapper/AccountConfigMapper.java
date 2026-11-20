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
package com.kingcmaioa.message.mapper;

import cn.hutool.core.util.ObjectUtil;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import com.kingcmaioa.base.mapper.SuperMapper;
import com.kingcmaioa.message.entity.AccountEntity;
import com.kingcmaioa.message.entity.IntgSupplierEntity;
import com.kingcmaioa.message.model.accountconfig.AccountConfigPagination;
import com.kingcmaioa.util.StringUtil;
import org.apache.commons.lang3.StringUtils;
import org.apache.ibatis.annotations.Mapper;

import java.lang.reflect.Field;
import java.util.List;

/**
 * 账号配置功能 版本： V3.2.0 版权： 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>） 作者： KINGCMAIOA开发平台组 日期： 2022-08-18
 */
@Mapper
public interface AccountConfigMapper extends SuperMapper<AccountEntity> {
    
    default List<AccountEntity> getList(AccountConfigPagination accountConfigPagination) {
        return getTypeList(accountConfigPagination, accountConfigPagination.getDataType());
    }
    
    default List<AccountEntity> getTypeList(AccountConfigPagination accountConfigPagination, String dataType) {
        MPJLambdaWrapper<AccountEntity> accountConfigQueryWrapper = new MPJLambdaWrapper<>();
        accountConfigQueryWrapper.leftJoin(IntgSupplierEntity.class, IntgSupplierEntity::getId,
                AccountEntity::getSupplierId);
        accountConfigQueryWrapper.selectAll(AccountEntity.class);
        //关键字
        if (StringUtils.isNotBlank(accountConfigPagination.getKeyword()) && !"null".equals(
                accountConfigPagination.getKeyword())) {
            accountConfigQueryWrapper.and(t -> t.like(AccountEntity::getEnCode, accountConfigPagination.getKeyword())
                    .or()
                    .like(AccountEntity::getFullName, accountConfigPagination.getKeyword())
                    .or()
                    .like(AccountEntity::getAddressName, accountConfigPagination.getKeyword())
                    .or()
                    .like(AccountEntity::getSmtpUser, accountConfigPagination.getKeyword())
                    .or()
                    .like(AccountEntity::getSmsSignature, accountConfigPagination.getKeyword())
                    .or()
                    .like(IntgSupplierEntity::getFullName, accountConfigPagination.getKeyword()));
        }
        //webhook类型
        if (ObjectUtil.isNotEmpty(accountConfigPagination.getApproveType())) {
            accountConfigQueryWrapper.eq(AccountEntity::getApproveType, accountConfigPagination.getApproveType());
        }
        //状态
        if (ObjectUtil.isNotEmpty(accountConfigPagination.getEnabledMark())) {
            int enabledMark = Integer.parseInt(accountConfigPagination.getEnabledMark());
            accountConfigQueryWrapper.eq(AccountEntity::getEnabledMark, enabledMark);
        }
        //消息类型
        if (ObjectUtil.isNotEmpty(accountConfigPagination.getMessageType())) {
            accountConfigQueryWrapper.isNotNull(AccountEntity::getCategory)
                    .eq(AccountEntity::getMessageType, accountConfigPagination.getMessageType());
        }
        //供应商类型
        if (ObjectUtil.isNotEmpty(accountConfigPagination.getCategory())) {
            accountConfigQueryWrapper.eq(AccountEntity::getCategory, accountConfigPagination.getCategory());
        }
        
        //排序
        if (StringUtil.isEmpty(accountConfigPagination.getSidx())) {
            accountConfigQueryWrapper.orderByAsc(AccountEntity::getSortCode)
                    .orderByDesc(AccountEntity::getCreatorTime)
                    .orderByDesc(AccountEntity::getLastModifyTime);
        } else {
            try {
                String sidx = accountConfigPagination.getSidx();
                String sortOrder = accountConfigPagination.getSort().toLowerCase();
                Field declaredField = AccountEntity.class.getDeclaredField(sidx);
                TableField tableField = declaredField.getAnnotation(TableField.class);
                if (tableField != null && !tableField.value().isEmpty()) {
                    if ("asc".equals(sortOrder)) {
                        accountConfigQueryWrapper.orderByAsc(AccountEntity::getSortCode);
                    } else {
                        accountConfigQueryWrapper.orderByDesc(AccountEntity::getSortCode);
                    }
                }
            } catch (NoSuchFieldException e) {
                e.getStackTrace();
            }
        }
        if (!"1".equals(dataType)) {
            Page<AccountEntity> page = new Page<>(accountConfigPagination.getCurrentPage(),
                    accountConfigPagination.getPageSize());
            IPage<AccountEntity> userIPage = this.selectJoinPage(page, AccountEntity.class, accountConfigQueryWrapper);
            return accountConfigPagination.setData(userIPage.getRecords(), userIPage.getTotal());
        } else {
            return this.selectList(accountConfigQueryWrapper);
        }
    }
    
    default AccountEntity getInfo(String id) {
        QueryWrapper<AccountEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(AccountEntity::getId, id);
        return this.selectOne(queryWrapper);
    }
    
    default AccountEntity getInfoByType(String appKey, String type) {
        QueryWrapper<AccountEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(AccountEntity::getCategory, type);
        //        queryWrapper.lambda().eq(AccountEntity::getAppKey, appKey);
        return this.selectOne(queryWrapper);
    }
    
    /**
     * 按账号编码与消息类型查询（type 为 MessageTypeEnum.code，如公众号为 "7"）
     */
    default AccountEntity getInfoByEnCode(String enCode, String type) {
        QueryWrapper<AccountEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(AccountEntity::getMessageType, type);
        queryWrapper.lambda().eq(AccountEntity::getEnCode, enCode);
        return this.selectOne(queryWrapper);
    }
    
    default List<AccountEntity> getListByType(String type) {
        QueryWrapper<AccountEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(AccountEntity::getCategory, type);
        queryWrapper.lambda().eq(AccountEntity::getEnabledMark, 1);
        return this.selectList(queryWrapper);
    }
    
    default boolean isExistByFullName(String fullName, String id) {
        QueryWrapper<AccountEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(AccountEntity::getFullName, fullName);
        if (!StringUtil.isEmpty(id)) {
            queryWrapper.lambda().ne(AccountEntity::getId, id);
        }
        return this.selectCount(queryWrapper) > 0;
    }
    
    default boolean isExistByEnCode(String enCode, String id, String type) {
        QueryWrapper<AccountEntity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(AccountEntity::getEnCode, enCode);
        queryWrapper.lambda().eq(AccountEntity::getCategory, type);
        if (!StringUtil.isEmpty(id)) {
            queryWrapper.lambda().ne(AccountEntity::getId, id);
        }
        return this.selectCount(queryWrapper) > 0;
    }
    
    default List<AccountEntity> getInfoBySupplierId(String supplierId, String messageType) {
        LambdaQueryWrapper<AccountEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(AccountEntity::getSupplierId, supplierId);
        wrapper.eq(AccountEntity::getMessageType, messageType);
        return this.selectList(wrapper);
    }
    
    default AccountEntity getDefaultByMessageType(String code) {
        LambdaQueryWrapper<AccountEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(AccountEntity::getMessageType, code);
        wrapper.eq(AccountEntity::getIsDefault, 1);
        return this.selectOne(wrapper);
    }
    
}
