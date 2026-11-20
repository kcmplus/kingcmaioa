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
package com.kingcmaioa.database.model.dbtable;

import io.swagger.v3.oas.annotations.media.Schema;
import com.kingcmaioa.database.enums.DbAliasEnum;
import com.kingcmaioa.database.model.dbfield.DbFieldModel;
import com.kingcmaioa.database.model.dbtable.base.DbTableModelBase;
import com.kingcmaioa.database.model.dto.ModelDTO;
import com.kingcmaioa.database.model.interfaces.JdbcGetMod;
import com.kingcmaioa.database.source.DbBase;
import com.kingcmaioa.util.StringUtil;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;
import lombok.experimental.Accessors;

import java.sql.ResultSet;
import java.util.List;

/**
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 * @date 2024/06/18 By:YanYu
 */
@EqualsAndHashCode(callSuper = true)
@Data
@NoArgsConstructor
@ToString(callSuper = true)
@Accessors(chain = true)
public class DbTableFieldModel extends DbTableModelBase implements JdbcGetMod {
    
    /**
     * 标识
     */
    @Schema(description = "标识")
    private String id;
    
    /**
     * 数据源主键
     */
    @Schema(description = "数据源主键")
    private String dbLinkId;
    
    /**
     * 数据库编码
     */
    @Schema(description = "数据库编码")
    private String dbEncode;
    
    /**
     * 更新时新表名
     */
    @Schema(description = "更新时新表名")
    private String updateNewTable;
    
    /**
     * 更新前的旧表名
     */
    @Schema(description = "更新前的旧表名")
    private String updateOldTable;
    
    /**
     * 字段信息集合
     */
    @Schema(description = "字段信息集合")
    private List<DbFieldModel> dbFieldModelList;
    
    /**
     * 表是否存在信息
     */
    @Schema(description = "表是否存在信息")
    private Boolean hasTableData;
    
    /**
     * 类型 0-表 1-视图
     */
    @Schema(description = "类型 0-表 1-视图")
    private Integer type;
    
    public DbTableFieldModel(String table, String tableComment, List<DbFieldModel> dbFieldModelList) {
        this.setTable(table);
        this.setComment(tableComment);
        this.dbFieldModelList = dbFieldModelList;
    }
    
    /**
     * 前端注释
     */
    public String getTableName() {
        return getComment();
    }
    
    public void setTableName(String comment) {
        super.setComment(comment);
    }
    
    @Override
    public void setMod(ModelDTO modelDTO) {
        try {
            String encode = modelDTO.getDbEncode();
            ResultSet resultSet = modelDTO.getResultSet();
            // ============== 表名 ==============
            String table = resultSet.getString(DbAliasEnum.TABLE_NAME.getAlias(encode));
            this.setTable(table);
            
            // ============== 表注释 ==============
            String tableComment = resultSet.getString(DbAliasEnum.TABLE_COMMENT.getAlias(encode));
            this.setComment(tableComment);
            
            // ============== 表总数 ==============
            this.setSum("0");
            String sum = resultSet.getString(DbAliasEnum.TABLE_SUM.getAlias(encode));
            if (sum != null) {
                this.setSum(sum);
            }
            this.setType(0);
            try {
                String tableType = resultSet.getString(DbAliasEnum.TABLE_TYPE.getAlias(encode));
                if (StringUtil.isNotEmpty(tableType)) {
                    if (encode.equals(DbBase.SQL_SERVER) && "V ".equalsIgnoreCase(tableType)) {
                        this.setType(1);
                    } else if ((encode.equals(DbBase.ORACLE) || encode.equals(DbBase.MYSQL) || encode.equals(DbBase.DM)
                            || encode.equals(DbBase.POSTGRE_SQL) || encode.equals(DbBase.KINGBASE_ES))
                            && "VIEW".equalsIgnoreCase(tableType)) {
                        this.setType(1);
                    }
                }
            } catch (Exception e) {
                // 忽略异常 不同来源的查询结果没有这个字段
            }
            
            // ============== 表大小（由于部分数据库，版本取消了此功能）==============
            this.setDbEncode(encode);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
}
