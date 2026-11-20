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
package com.kingcmaioa.base.model.dblink;

import io.swagger.v3.oas.annotations.media.Schema;
import com.kingcmaioa.database.constant.DbConst;
import com.kingcmaioa.database.model.entity.DbLinkEntity;
import com.kingcmaioa.database.source.impl.DbOracle;
import com.kingcmaioa.exception.DataException;
import com.kingcmaioa.util.DesUtil;
import com.kingcmaioa.util.JsonUtil;
import com.kingcmaioa.util.StringUtil;
import com.kingcmaioa.util.XSSEscape;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Map;

/**
 * 页面显示对象
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/3/12 15:31
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class DbLinkInfoVO extends DbLinkBaseForm {
    
    @Schema(description = "主键")
    private String id;
    
    /**
     * 获取连接页面显示对象
     *
     * @param entity 连接实体对象
     * @return 返回显示对象
     * @throws DataException ignore
     */
    public DbLinkInfoVO getDbLinkInfoVO(DbLinkEntity entity) throws DataException {
        DbLinkInfoVO vo = JsonUtil.getJsonToBeanEx(entity, DbLinkInfoVO.class);
        vo.setPassword(DesUtil.aesOrDecode(vo.getPassword(), true, true));
        vo.setServiceName(XSSEscape.escape(entity.getDbName()));
        vo.setTableSpace(XSSEscape.escape(entity.getDbTableSpace()));
        vo.setOracleExtend(entity.getOracleExtend() != null && entity.getOracleExtend() == 1);
        if (StringUtil.isNotEmpty(entity.getOracleParam())) {
            Map<String, Object> oracleParam = JsonUtil.stringToMap(entity.getOracleParam());
            if (!oracleParam.isEmpty()) {
                vo.setOracleLinkType(
                        oracleParam.get(DbOracle.ORACLE_LINK_TYPE) != null ? oracleParam.get(DbOracle.ORACLE_LINK_TYPE)
                                                                             .toString() : null);
                vo.setOracleRole(
                        oracleParam.get(DbOracle.ORACLE_ROLE) != null ? oracleParam.get(DbOracle.ORACLE_ROLE).toString()
                                : null);
                vo.setOracleService(
                        oracleParam.get(DbOracle.ORACLE_SERVICE) != null ? oracleParam.get(DbOracle.ORACLE_SERVICE)
                                                                           .toString() : null);
                vo.setClientEncoding(oracleParam.get(DbConst.ENCODING_CONVERT_CLIENT) != null ? oracleParam.get(
                        DbConst.ENCODING_CONVERT_CLIENT).toString() : null);
                vo.setServerEncoding(oracleParam.get(DbConst.ENCODING_CONVERT_SERVER) != null ? oracleParam.get(
                        DbConst.ENCODING_CONVERT_SERVER).toString() : null);
                vo.setOracleExtend(true);
            }
        }
        return vo;
    }
    
}
