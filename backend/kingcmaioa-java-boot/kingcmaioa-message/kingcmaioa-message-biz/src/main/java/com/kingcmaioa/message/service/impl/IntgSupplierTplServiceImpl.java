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
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.kingcmaioa.base.entity.SuperBaseEntity;
import com.kingcmaioa.base.entity.SuperEntity;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.message.entity.IntgSupplierEntity;
import com.kingcmaioa.message.entity.IntgSupplierTplEntity;
import com.kingcmaioa.message.enums.MessageEnum;
import com.kingcmaioa.message.mapper.IntgSupplierMapper;
import com.kingcmaioa.message.mapper.IntgSupplierTplMapper;
import com.kingcmaioa.message.model.IntgSupplierTplVo;
import com.kingcmaioa.message.model.supplier.IntgSupplierListVo;
import com.kingcmaioa.message.model.tpl.PaginationTpl;
import com.kingcmaioa.message.service.IntgSupplierTplService;
import com.kingcmaioa.util.JsonUtil;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class IntgSupplierTplServiceImpl extends SuperServiceImpl<IntgSupplierTplMapper, IntgSupplierTplEntity>
        implements IntgSupplierTplService {
    
    public static final Pattern ALIFORMAT = Pattern.compile("\\$\\{([^}]+)\\}");
    
    public static final Pattern TECENTFORMAT = Pattern.compile("\\{([^{}]*)\\}");
    
    public static final Pattern WECHATFORMAT = Pattern.compile("\\{\\{\\s*(.+?)\\s*\\}\\}");
    
    private final IntgSupplierMapper intgSupplierMapper;
    
    @Override
    public List<IntgSupplierTplVo> getTemplateList(PaginationTpl paginationTpl) {
        LambdaQueryWrapper<IntgSupplierTplEntity> wrapper = new LambdaQueryWrapper<>();
        if (StringUtils.isNotEmpty(paginationTpl.getKeyword())) {
            wrapper.and(t -> t.like(IntgSupplierTplEntity::getFullName, paginationTpl.getKeyword())
                    .or()
                    .like(IntgSupplierTplEntity::getContent, paginationTpl.getKeyword())
                    .or()
                    .like(IntgSupplierTplEntity::getSmsSignature, paginationTpl.getKeyword()));
        }
        wrapper.orderByDesc(SuperEntity::getCreatorTime);
        List<IntgSupplierTplEntity> intgSupplierTplEntities = baseMapper.selectList(wrapper);
        if (CollUtil.isNotEmpty(intgSupplierTplEntities)) {
            List<IntgSupplierTplVo> jsonToList = JsonUtil.getJsonToList(intgSupplierTplEntities,
                    IntgSupplierTplVo.class);
            for (IntgSupplierTplVo intgSupplierTplVo : jsonToList) {
                List<String> list = parseVariable(intgSupplierTplVo.getContent());
                intgSupplierTplVo.setMsgVariableEntityList(list);
            }
            return jsonToList;
        }
        return CollUtil.newArrayList();
    }
    
    @Override
    public List<String> parseVariable(String id) {
        IntgSupplierTplEntity byId = baseMapper.selectById(id);
        if (StringUtils.isEmpty(byId.getContent())) {
            return CollUtil.newArrayList();
        }
        List<String> variables = new ArrayList<>();
        String supplierId = byId.getSupplierId();
        IntgSupplierEntity supplierEntity = intgSupplierMapper.selectById(supplierId);
        if (BeanUtil.isNotEmpty(supplierEntity) && supplierEntity.getCategory().equals(MessageEnum.ALI_YUN.getCode())) {
            Matcher matcher = ALIFORMAT.matcher(byId.getContent());
            
            while (matcher.find()) {
                variables.add("${" + matcher.group(1) + "}");
            }
        } else if (BeanUtil.isNotEmpty(supplierEntity) && supplierEntity.getCategory()
                .equals(MessageEnum.TENCENT.getCode())) {
            Matcher matcher = TECENTFORMAT.matcher(byId.getContent());
            
            while (matcher.find()) {
                variables.add("{" + matcher.group(1) + "}");
            }
        } else if (BeanUtil.isNotEmpty(supplierEntity) && supplierEntity.getCategory()
                .equals(MessageEnum.WECHAT_MESSAGE.getCode())) {
            Matcher matcher = WECHATFORMAT.matcher(byId.getContent());
            while (matcher.find()) {
                variables.add("{" + matcher.group(1) + "}");
            }
        }
        
        return variables;
    }
    
    @Override
    public List<IntgSupplierListVo> getList(PaginationTpl paginationTpl) {
        return this.getBaseMapper().getList(paginationTpl);
    }
    
    @Override
    public List<IntgSupplierTplEntity> getListBySupplierId(String id, String messageType) {
        LambdaQueryWrapper<IntgSupplierTplEntity> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(IntgSupplierTplEntity::getSupplierId, id);
        if (StringUtils.isNotEmpty(messageType)) {
            wrapper.like(IntgSupplierTplEntity::getMessageType, messageType);
        }
        return baseMapper.selectList(wrapper);
    }
    
    @Override
    public void deleteList(List<IntgSupplierTplEntity> tplEntities) {
        baseMapper.deleteByIds(tplEntities.stream().map(SuperBaseEntity::getId).collect(Collectors.toList()));
    }
}
