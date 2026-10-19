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
package com.kingcmaioa.aop;

/**
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司（https://www.kcm123.com）
 * @date 2024-03-26
 */

import com.kingcmaioa.database.source.DbBase;
import com.kingcmaioa.database.source.impl.DbPostgre;
import com.kingcmaioa.database.util.DataSourceUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.data.DataSourceContextHolder;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

/**
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/3/15 17:12
 */
@Slf4j
@Aspect
@Component
@Order(1)
public class TenantBindAspect {

    @Autowired
    private DataSourceUtil dataSourceUtil;

    @Pointcut("(execution(* com.kingcmaioa.controller.*.*(..))  || execution(* com.kingcmaioa.*.controller.*.*(..)))")
    public void bindDataSource() {

    }

    /**
     * NoDataSourceBind 不需要绑定数据库的注解
     *
     * @param pjp
     * @return
     * @throws Throwable
     */
    @Around("bindDataSource()")
    public Object doAroundService(ProceedingJoinPoint pjp) throws Throwable {
        String dbName = dataSourceUtil.getDbName();
        //PostGre使用模式做租户隔离
        if(dataSourceUtil.getDbType().equals(DbBase.POSTGRE_SQL)){
            dbName = dataSourceUtil.getDbSchema();
            if(StringUtil.isEmpty(dbName)){
                dbName = DbPostgre.DEF_SCHEMA;
            }
        }
        DataSourceContextHolder.setDatasource(dataSourceUtil.getDbName(), dbName, false);
        Object obj = pjp.proceed();

        return obj;
    }
}

