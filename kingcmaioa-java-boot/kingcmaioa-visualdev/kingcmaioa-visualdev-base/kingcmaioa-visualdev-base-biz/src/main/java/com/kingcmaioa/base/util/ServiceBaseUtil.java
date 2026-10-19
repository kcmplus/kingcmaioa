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
package com.kingcmaioa.base.util;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.kingcmaioa.base.service.BillRuleService;
import com.kingcmaioa.base.service.DataTypeService;
import com.kingcmaioa.base.service.DbLinkService;
import com.kingcmaioa.base.service.DbTableService;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.database.model.dbfield.DbFieldModel;
import com.kingcmaioa.database.model.dbtable.DbTableFieldModel;
import com.kingcmaioa.database.model.entity.DbLinkEntity;
import com.kingcmaioa.database.util.TenantDataSourceUtil;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.permission.entity.OrganizeEntity;
import com.kingcmaioa.permission.entity.UserEntity;
import com.kingcmaioa.permission.service.OrganizeService;
import com.kingcmaioa.permission.service.PositionService;
import com.kingcmaioa.permission.service.UserService;
import com.kingcmaioa.util.StringUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.lang.reflect.InvocationTargetException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import static com.kingcmaioa.util.Constants.ADMIN_KEY;

/**
 * @author ：KINGCMAIOA开发平台组
 * @version: V3.1.0
 * @copyright 高玥贸易有限公司
 * @date ：2022/4/9 13:28
 */
@Slf4j
@DS("")
@Component
@RequiredArgsConstructor
public class ServiceBaseUtil {
    
    private final DbLinkService dblinkService;
    
    private final DbTableService dbTableService;
    
    private final UserService userService;
    
    private final OrganizeService organizeService;
    
    private final PositionService positionService;
    
    private final BillRuleService billRuleService;
    
    private final DataTypeService dataTypeService;
    
    //--------------------------------数据连接------------------------------
    public DbLinkEntity getDbLink(String dbLink) {
        DbLinkEntity link = StringUtil.isNotEmpty(dbLink) && !"0".equals(dbLink) ? dblinkService.getInfo(dbLink)
                : TenantDataSourceUtil.getDataSourceConfig();
        if (dbLink == null) {
            throw new DataException(MsgCode.SYS054.get());
        }
        return link;
    }
    
    public boolean isExistTable(String dbLinkId, String table) throws SQLException {
        return dbTableService.isExistTable(dbLinkId, table);
    }
    
    public void createTable(List<DbTableFieldModel> dbTable)
            throws SQLException, InvocationTargetException, NoSuchMethodException, IllegalAccessException {
        for (DbTableFieldModel dbTableFieldModel : dbTable) {
            dbTableService.createTable(dbTableFieldModel);
        }
    }
    
    public void addField(DbTableFieldModel dbTable) throws SQLException {
        dbTableService.addField(dbTable);
    }
    
    /**
     * 获取所有字段
     *
     * @param linkId 链接名
     * @param table  表名
     */
    public List<DbFieldModel> getFieldList(String linkId, String table) throws SQLException {
        return dbTableService.getFieldList(linkId, table);
    }
    
    //--------------------------------用户------------------------------
    
    public UserEntity getUserInfo(String id) {
        UserEntity entity = null;
        if (StringUtil.isNotEmpty(id)) {
            entity = id.equalsIgnoreCase(ADMIN_KEY) ? userService.getUserByAccount(id) : userService.getInfo(id);
        }
        return entity;
    }
    
    //--------------------------------单据规则------------------------------
    public String getBillNumber(String enCode) {
        String billNo = "";
        try {
            billNo = billRuleService.getBillNumber(enCode, false);
        } catch (Exception e) {
            log.error(e.getMessage(), e);
        }
        return billNo;
    }
    
    //--------------------------------组织------------------------------
    
    public String getOrganizeName(String idStr) {
        return organizeService.getNameByIdStr(idStr);
    }
    
    public OrganizeEntity getOrganizeInfo(String id) {
        return StringUtil.isNotEmpty(id) ? organizeService.getInfo(id) : null;
    }
    
    public List<OrganizeEntity> getOrganizeId(String organizeId) {
        List<OrganizeEntity> organizeList = new ArrayList<>();
        organizeService.getOrganizeId(organizeId, organizeList);
        Collections.reverse(organizeList);
        return organizeList;
    }
    
    //--------------------------------岗位------------------------------
    public String getPositionName(String idStr) {
        return positionService.getNameByIdStr(idStr);
    }
    
    //--------------------------------控件映射------------------------------
    
    /**
     * 根据kingcmaioakey获取控件映射的基础字段
     */
    public Map<String, String> getMappingList() {
        return dataTypeService.getMappingList();
    }
}
