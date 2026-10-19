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
package com.kingcmaioa.service.impl;

import com.kingcmaioa.base.Pagination;
import com.kingcmaioa.base.service.SuperServiceImpl;
import com.kingcmaioa.config.ConfigValueUtil;
import com.kingcmaioa.constant.MsgCode;
import com.kingcmaioa.database.source.DbBase;
import com.kingcmaioa.database.source.impl.DbDM;
import com.kingcmaioa.database.source.impl.DbOracle;
import com.kingcmaioa.database.source.impl.DbPostgre;
import com.kingcmaioa.database.util.DbTypeUtil;
import com.kingcmaioa.database.util.DynamicDataSourceUtil;
import com.kingcmaioa.database.util.TenantDataSourceUtil;
import com.kingcmaioa.entity.BigDataEntity;
import com.kingcmaioa.exception.WorkFlowException;
import com.kingcmaioa.mapper.BigDataMapper;
import com.kingcmaioa.service.BigDataService;
import com.kingcmaioa.util.DateUtil;
import com.kingcmaioa.util.RandomUtil;
import com.kingcmaioa.util.StringUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Timestamp;
import java.util.List;

/**
 * 大数据测试
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @code @copyright 高玥贸易有限公司
 * @code @date 2024-09-26 上午9:18
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class BigDataServiceImpl extends SuperServiceImpl<BigDataMapper, BigDataEntity> implements BigDataService {
    
    private final ConfigValueUtil configValueUtil;
    
    @Override
    public List<BigDataEntity> getList(Pagination pagination) {
        return this.baseMapper.getList(pagination);
    }
    
    @Override
    public void create(int insertCount) throws WorkFlowException {
        Integer code = this.baseMapper.maxCode();
        if (code == null) {
            code = 0;
        }
        int index = code == 0 ? 10000001 : code;
        if (index > 11500001) {
            throw new WorkFlowException(MsgCode.ETD113.get());
        }
        try (Connection conn = DynamicDataSourceUtil.getCurrentConnection()) {
            String sql;
            String tenantColumn = TenantDataSourceUtil.getTenantColumn();
            DbBase db = DbTypeUtil.getDb(conn);
            if (db instanceof DbOracle || db instanceof DbDM) {
                sql = "INSERT INTO ext_big_data(F_ID,F_EN_CODE,F_FULL_NAME,F_CREATOR_TIME{column})  VALUES (?,?,?,"
                        + "to_date(?,'yyyy-mm-dd hh24:mi:ss'){value})";
            } else {
                sql = "INSERT INTO ext_big_data(F_ID,F_EN_CODE,F_FULL_NAME,F_CREATOR_TIME{column})  VALUES (?,?,?,"
                        + "?{value})";
            }
            sql = sql.replace("{column}", "," + configValueUtil.getMultiTenantColumn());
            sql = sql.replace("{value}", ",?");
            try (PreparedStatement pstm = conn.prepareStatement(sql)) {
                conn.setAutoCommit(false);
                if (db instanceof DbPostgre) {
                    for (int i = 0; i < insertCount; i++) {
                        pstm.setString(1, RandomUtil.uuId());
                        pstm.setInt(2, index);
                        pstm.setString(3, "测试大数据" + index);
                        pstm.setTimestamp(4, new Timestamp(System.currentTimeMillis()));
                        if (StringUtil.isNotEmpty(tenantColumn)) {
                            pstm.setString(5, tenantColumn);
                        }
                        pstm.addBatch();
                        index++;
                    }
                } else {
                    for (int i = 0; i < insertCount; i++) {
                        pstm.setString(1, RandomUtil.uuId());
                        pstm.setInt(2, index);
                        pstm.setString(3, "测试大数据" + index);
                        pstm.setString(4, DateUtil.getNow());
                        if (StringUtil.isNotEmpty(tenantColumn)) {
                            pstm.setString(5, tenantColumn);
                        }
                        pstm.addBatch();
                        index++;
                    }
                }
                pstm.executeBatch();
                conn.commit();
            }
        } catch (Exception e) {
            log.error(e.getMessage());
        }
    }
}
