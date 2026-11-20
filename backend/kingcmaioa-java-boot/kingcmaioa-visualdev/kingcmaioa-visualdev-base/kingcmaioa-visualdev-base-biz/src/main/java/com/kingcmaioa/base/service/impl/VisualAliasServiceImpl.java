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
import com.google.common.base.CaseFormat;
import com.kingcmaioa.base.entity.VisualAliasEntity;
import com.kingcmaioa.base.entity.VisualdevEntity;
import com.kingcmaioa.base.entity.VisualdevReleaseEntity;
import com.kingcmaioa.base.mapper.VisualAliasMapper;
import com.kingcmaioa.base.mapper.VisualdevMapper;
import com.kingcmaioa.base.mapper.VisualdevReleaseMapper;
import com.kingcmaioa.base.model.VisualAliasForm;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.base.service.VisualAliasService;
import com.kingcmaioa.base.util.common.AliasModel;
import com.kingcmaioa.constant.GenerateConstant;
import com.kingcmaioa.model.visualjson.TableFields;
import com.kingcmaioa.model.visualjson.TableModel;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.StringUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * @author KINGCMAIOA开发平台组
 * @version v5.0.0
 * @copyright 高玥贸易有限公司
 * @date 2024/4/13 14:05:48
 */
@Service
@RequiredArgsConstructor
public class VisualAliasServiceImpl extends SuperServiceImpl<VisualAliasMapper, VisualAliasEntity>
        implements VisualAliasService {
    
    private final VisualdevReleaseMapper visualdevReleaseMapper;
    
    private final VisualdevMapper visualdevMapper;
    
    @Override
    public List<VisualAliasEntity> getList(String visualId) {
        return this.baseMapper.getList(visualId);
    }
    
    @Override
    public List<TableModel> getAliasInfo(String id) {
        VisualdevReleaseEntity visualdevEntity = visualdevReleaseMapper.selectById(id);
        List<TableModel> tableModels = JsonUtil.getJsonToList(visualdevEntity.getVisualTables(), TableModel.class);
        List<VisualAliasEntity> list = this.getList(id);
        for (TableModel tableModel : tableModels) {
            tableModel.setComment(tableModel.getTableName());
            VisualAliasEntity tableAlias = list.stream()
                    .filter(t -> tableModel.getTable().equals(t.getTableName()) && t.getFieldName() == null)
                    .findFirst()
                    .orElse(null);
            if (tableAlias != null) {
                tableModel.setAliasName(tableAlias.getAliasName());
            }
            List<TableFields> fields = tableModel.getFields();
            List<TableFields> newFields = fields.stream()
                    .filter(t -> !GenerateConstant.getSysKeyWord().contains(t.getField().toLowerCase()))
                    .collect(Collectors.toList());
            for (TableFields field : newFields) {
                VisualAliasEntity fieldAlias = list.stream()
                        .filter(t -> tableModel.getTable().equals(t.getTableName()) && t.getFieldName() != null
                                && field.getField().equals(t.getFieldName()))
                        .findFirst()
                        .orElse(null);
                if (fieldAlias != null) {
                    field.setAliasName(fieldAlias.getAliasName());
                }
            }
            tableModel.setFields(newFields);
        }
        return tableModels;
    }
    
    @DSTransactional
    @Override
    public void aliasSave(String id, VisualAliasForm form) {
        this.baseMapper.aliasSave(id, form);
    }
    
    @Override
    public Map<String, AliasModel> getAllFiledsAlias(String id) {
        Map<String, AliasModel> tableMap = new HashMap<>();
        VisualdevReleaseEntity visualdevEntity = visualdevReleaseMapper.selectById(id);
        List<TableModel> tableModels = JsonUtil.getJsonToList(visualdevEntity.getVisualTables(), TableModel.class);
        List<String> collect = tableModels.stream().map(TableModel::getTable).collect(Collectors.toList());
        //修改时有表不存在发布里补充
        VisualdevEntity ve = visualdevMapper.selectById(id);
        List<TableModel> tableModels2 =
                StringUtil.isNotEmpty(ve.getVisualTables()) ? JsonUtil.getJsonToList(ve.getVisualTables(),
                        TableModel.class) : Collections.emptyList();
        tableModels.addAll(
                tableModels2.stream().filter(t -> !collect.contains(t.getTable())).collect(Collectors.toList()));
        List<VisualAliasEntity> list = this.getList(id);
        for (TableModel tableModel : tableModels) {
            AliasModel aliasModel = new AliasModel();
            aliasModel.setTableName(tableModel.getTable());
            VisualAliasEntity tableAlias = list.stream()
                    .filter(t -> tableModel.getTable().equals(t.getTableName()) && t.getFieldName() == null)
                    .findFirst()
                    .orElse(null);
            if (tableAlias != null) {
                aliasModel.setAliasName(tableAlias.getAliasName());
            } else {
                aliasModel.setAliasName(tableModel.getTable());
            }
            List<TableFields> fields = tableModel.getFields();
            Map<String, String> fieldMap = new HashMap<>();
            for (TableFields field : fields) {
                VisualAliasEntity fieldAlias = list.stream()
                        .filter(t -> tableModel.getTable().equals(t.getTableName()) && t.getFieldName() != null
                                && field.getField().equals(t.getFieldName()))
                        .findFirst()
                        .orElse(null);
                if (fieldAlias != null) {
                    fieldMap.put(field.getField(), fieldAlias.getAliasName());
                } else if (GenerateConstant.getSysKeyWord().contains(field.getField().toLowerCase())) {
                    String name = field.getField().toLowerCase();
                    name = name.startsWith("f_") ? name.substring(2) : name;
                    String fieldAliasName = CaseFormat.LOWER_UNDERSCORE.to(CaseFormat.LOWER_CAMEL, name);
                    fieldMap.put(field.getField(), fieldAliasName);
                } else {
                    String name = field.getField();
                    String fieldAliasName = twoToLowerCase(name);
                    fieldMap.put(field.getField(), fieldAliasName);
                }
            }
            aliasModel.setFieldsMap(fieldMap);
            tableMap.put(tableModel.getTable(), aliasModel);
        }
        return tableMap;
    }
    
    @Override
    public void copy(String visualId, String uuid) {
        this.baseMapper.copy(visualId, uuid);
    }
    
    @Override
    public void copyEntity(VisualAliasEntity copy, String visualId) {
        this.baseMapper.copyEntity(copy, visualId);
    }
    
    @Override
    public void removeByVisualId(String visualId) {
        this.baseMapper.removeByVisualId(visualId);
    }
    
    /**
     * 两字母强制小写前
     *
     */
    public String twoToLowerCase(String name) {
        if (StringUtil.isEmpty(name)) {
            return name;
        }
        name = CaseFormat.LOWER_UNDERSCORE.to(CaseFormat.LOWER_CAMEL, name);
        if (name.length() <= 2) {
            return name.toLowerCase();
        }
        if (name.length() > 2) {
            return name.substring(0, 2).toLowerCase() + name.substring(2);
        }
        return name;
    }
}
