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
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.github.yulichang.wrapper.MPJLambdaWrapper;
import com.kingcmaioa.base.mapper.SuperMapper;
import com.kingcmaioa.message.entity.AccountEntity;
import com.kingcmaioa.message.entity.IntgSupplierEntity;
import com.kingcmaioa.message.entity.IntgSupplierTplEntity;
import com.kingcmaioa.message.model.supplier.IntgSupplierListVo;
import com.kingcmaioa.message.model.tpl.PaginationTpl;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.StringUtil;
import org.apache.commons.lang3.StringUtils;
import org.apache.ibatis.annotations.Mapper;

import java.lang.reflect.Field;
import java.util.List;

@Mapper
public interface IntgSupplierTplMapper extends SuperMapper<IntgSupplierTplEntity> {
    
    default List<IntgSupplierListVo> getList(PaginationTpl paginationTpl) {
        return getTypeList(paginationTpl, paginationTpl.getMessageType());
    }
    
    default List<IntgSupplierListVo> getTypeList(PaginationTpl paginationTpl, String messageType) {
        MPJLambdaWrapper<IntgSupplierTplEntity> wrapper = new MPJLambdaWrapper<>();
        wrapper.leftJoin(IntgSupplierEntity.class, IntgSupplierEntity::getId, IntgSupplierTplEntity::getSupplierId);
        wrapper.selectAll(IntgSupplierTplEntity.class);
        wrapper.selectAs(IntgSupplierEntity::getFullName, IntgSupplierListVo::getSupplierName);
        wrapper.selectAs(IntgSupplierEntity::getId, IntgSupplierListVo::getSupplierId);
        //关键字
        if (StringUtils.isNotBlank(paginationTpl.getKeyword()) && !"null".equals(paginationTpl.getKeyword())) {
            wrapper.and(t -> t.like(IntgSupplierTplEntity::getEnCode, paginationTpl.getKeyword())
                            .or()
                            .like(IntgSupplierTplEntity::getFullName, paginationTpl.getKeyword())
                            .or()
                            .like(IntgSupplierTplEntity::getSmsSignature, paginationTpl.getKeyword()))
                    .or()
                    .like(IntgSupplierEntity::getFullName, paginationTpl.getKeyword());
        }
        
        if (StringUtils.isNotBlank(paginationTpl.getCategory())) {
            wrapper.eq(IntgSupplierEntity::getCategory, paginationTpl.getCategory());
        }
        //状态
        if (ObjectUtil.isNotEmpty(paginationTpl.getEnabledMark())) {
            int enabledMark = Integer.parseInt(paginationTpl.getEnabledMark());
            wrapper.eq(IntgSupplierTplEntity::getEnabledMark, enabledMark);
        }
        //排序
        if (StringUtil.isEmpty(paginationTpl.getSidx())) {
            wrapper.orderByAsc(IntgSupplierTplEntity::getSortCode)
                    .orderByDesc(IntgSupplierTplEntity::getCreatorTime)
                    .orderByDesc(IntgSupplierTplEntity::getLastModifyTime);
        } else {
            try {
                String sidx = paginationTpl.getSidx();
                String sortOrder = paginationTpl.getSort().toLowerCase();
                Field declaredField = AccountEntity.class.getDeclaredField(sidx);
                TableField tableField = declaredField.getAnnotation(TableField.class);
                if (tableField != null && !tableField.value().isEmpty()) {
                    String columnName = tableField.value();
                    if ("asc".equals(sortOrder)) {
                        wrapper.orderByAsc(columnName);
                    } else {
                        wrapper.orderByDesc(columnName);
                    }
                }
            } catch (NoSuchFieldException e) {
                e.getStackTrace();
            }
        }
        if (!"1".equals(messageType)) {
            wrapper.eq(IntgSupplierTplEntity::getMessageType, messageType);
            Page<IntgSupplierListVo> page = new Page<>(paginationTpl.getCurrentPage(), paginationTpl.getPageSize());
            IPage<IntgSupplierListVo> userIPage = this.selectJoinPage(page, IntgSupplierListVo.class, wrapper);
            return paginationTpl.setData(userIPage.getRecords(), userIPage.getTotal());
        } else {
            List<IntgSupplierTplEntity> intgSupplierTplEntities = this.selectList(wrapper);
            return JsonUtil.getJsonToList(intgSupplierTplEntities, IntgSupplierListVo.class);
        }
    }
    
    default IntgSupplierTplEntity getTplByEnCodeAndAccount(String templateCode, String type, String supplierId) {
        LambdaQueryWrapper<IntgSupplierTplEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(IntgSupplierTplEntity::getEnCode, templateCode);
        wrapper.eq(IntgSupplierTplEntity::getMessageType, type);
        wrapper.eq(IntgSupplierTplEntity::getSupplierId, supplierId);
        return selectOne(wrapper);
    }
}
