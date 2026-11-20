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
package com.kingcmaioa.database.config;

import com.baomidou.mybatisplus.core.handlers.MetaObjectHandler;
import com.kingcmaioa.constant.GlobalConst;
import com.kingcmaioa.constant.KeyConst;
import com.kingcmaioa.database.util.LogicDeleteHelper;
import com.kingcmaioa.database.util.TenantDataSourceUtil;
import com.kingcmaioa.util.DateUtil;
import com.kingcmaioa.util.UserProvider;
import org.apache.ibatis.reflection.MetaObject;

import java.util.Date;

/**
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司（https://www.kcm123.com）
 * @date 2024年12月22日 下午20:14
 */
public class MybatisPlusMetaObjectHandler implements MetaObjectHandler {
    
    @Override
    public void insertFill(MetaObject metaObject) {
        String userId = UserProvider.getLoginUserId();
        Object enabledMark = this.getFieldValByName("enabledMark", metaObject);
        if (enabledMark == null) {
            this.strictInsertFill(metaObject, "enabledMark", () -> 1, Integer.class);
        }
        Object creatorUserId = this.getFieldValByName("creatorUserId", metaObject);
        if (creatorUserId == null) {
            this.strictInsertFill(metaObject, "creatorUserId", () -> userId, String.class);
        }
        Object creatorTime = this.getFieldValByName("creatorTime", metaObject);
        if (creatorTime == null) {
            this.strictInsertFill(metaObject, "creatorTime", DateUtil::getNowDate, Date.class);
        }
        Object creatorUser = this.getFieldValByName("creatorUser", metaObject);
        if (creatorUser == null) {
            this.strictInsertFill(metaObject, "creatorUser", () -> userId, String.class);
        }
        String tenantColumn = TenantDataSourceUtil.getTenantColumn();
        if (GlobalConst.DEFAULT_TENANT_VALUE.equals(tenantColumn)) {
            this.strictInsertFill(metaObject, KeyConst.TENANT_ID, () -> tenantColumn, String.class);
        } else {
            this.setFieldValByName(KeyConst.TENANT_ID, TenantDataSourceUtil.getTenantColumn(), metaObject);
        }
    }
    
    @Override
    public void updateFill(MetaObject metaObject) {
        String userId = UserProvider.getLoginUserId();
        this.setFieldValByName("lastModifyTime", DateUtil.getNowDate(), metaObject);
        this.setFieldValByName("lastModifyUserId", userId, metaObject);
        this.setFieldValByName("lastModifyUser", userId, metaObject);
        String tenantColumn = TenantDataSourceUtil.getTenantColumn();
        if (GlobalConst.DEFAULT_TENANT_VALUE.equals(tenantColumn)) {
            this.strictUpdateFill(metaObject, KeyConst.TENANT_ID, () -> tenantColumn, String.class);
        } else {
            this.setFieldValByName(KeyConst.TENANT_ID, TenantDataSourceUtil.getTenantColumn(), metaObject);
        }
        if (LogicDeleteHelper.isDeleteAction()) {
            this.setFieldValByName("deleteTime", DateUtil.getNowDate(), metaObject);
            this.setFieldValByName("deleteUserId", userId, metaObject);
        }
    }
    
}
