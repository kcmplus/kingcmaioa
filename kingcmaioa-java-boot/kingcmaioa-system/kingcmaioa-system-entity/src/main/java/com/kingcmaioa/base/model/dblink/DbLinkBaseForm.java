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

import cn.hutool.json.JSONUtil;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import com.kingcmaioa.database.constant.DbConst;
import com.kingcmaioa.database.model.entity.DbLinkEntity;
import com.kingcmaioa.database.source.impl.DbOracle;
import com.kingcmaioa.util.DesUtil;
import com.kingcmaioa.util.JsonUtil;
import lombok.Data;

import java.util.HashMap;
import java.util.Map;

/**
 * 数据库基础表单对象
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/3/12 15:31
 */
@Data
public class DbLinkBaseForm {
    
    /**
     * 排序码
     */
    @Schema(description = "排序码")
    private long sortCode;
    
    @Schema(description = "连接名")
    @NotBlank(message = "必填")
    private String fullName;
    
    @Schema(description = "数据库类型编码")
    @NotBlank(message = "必填")
    private String dbType;
    
    @Schema(description = "用户")
    @NotBlank(message = "必填")
    private String userName;
    
    @Schema(description = "数据库名")
    private String serviceName;
    
    @Schema(description = "密码")
    @NotBlank(message = "必填")
    private String password;
    
    @Schema(description = "端口")
    @NotBlank(message = "必填")
    private String port;
    
    @Schema(description = "ip地址")
    @NotBlank(message = "必填")
    private String host;
    
    @Schema(description = "模式")
    private String dbSchema;
    
    @Schema(description = "表空间")
    private String tableSpace;
    
    @Schema(description = "oracle扩展（true:开启，false:关闭）")
    private Boolean oracleExtend;
    
    @Schema(description = "oracle连接类型")
    private String oracleLinkType;
    
    @Schema(description = "oracle服务名")
    private String oracleService;
    
    @Schema(description = "oracle角色")
    private String oracleRole;
    
    @Schema(description = "转码客户端编码")
    private String clientEncoding;
    
    @Schema(description = "转码数据库编码")
    private String serverEncoding;
    
    /**
     * 根据表单对象返回连接实体类
     *
     * @param dbLinkBaseForm 连接表单对象
     * @return 连接实体对象
     */
    public DbLinkEntity getDbLinkEntity(DbLinkBaseForm dbLinkBaseForm) {
        DbLinkEntity entity = JsonUtil.getJsonToBean(dbLinkBaseForm, DbLinkEntity.class);
        entity.setPassword(DesUtil.aesOrDecode(entity.getPassword(), false, true));
        if (dbLinkBaseForm.getOracleExtend()) {
            entity.setOracleExtend(1);
        } else {
            entity.setOracleExtend(0);
        }
        entity.setDbTableSpace(dbLinkBaseForm.getTableSpace());
        entity.setDbName(dbLinkBaseForm.getServiceName());
        Map<String, String> oracleParam = new HashMap<>(16);
        oracleParam.put(DbOracle.ORACLE_LINK_TYPE, dbLinkBaseForm.getOracleLinkType());
        oracleParam.put(DbOracle.ORACLE_SERVICE, dbLinkBaseForm.getOracleService());
        oracleParam.put(DbOracle.ORACLE_ROLE, dbLinkBaseForm.getOracleRole());
        oracleParam.put(DbConst.ENCODING_CONVERT_CLIENT, dbLinkBaseForm.getClientEncoding());
        oracleParam.put(DbConst.ENCODING_CONVERT_SERVER, dbLinkBaseForm.getServerEncoding());
        entity.setOracleParam(JSONUtil.toJsonStr(oracleParam));
        return entity;
    }
    
}
