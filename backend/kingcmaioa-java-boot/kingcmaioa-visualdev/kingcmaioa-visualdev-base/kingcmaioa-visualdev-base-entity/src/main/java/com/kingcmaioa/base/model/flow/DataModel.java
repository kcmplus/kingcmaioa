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
package com.kingcmaioa.base.model.flow;

import io.swagger.v3.oas.annotations.media.Schema;
import com.kingcmaioa.base.UserInfo;
import com.kingcmaioa.base.model.VisualLogModel;
import com.kingcmaioa.database.model.entity.DbLinkEntity;
import com.kingcmaioa.model.visualjson.FieLdsModel;
import com.kingcmaioa.model.visualjson.TableModel;
import com.kingcmaioa.model.visualjson.analysis.FormAllModel;
import com.kingcmaioa.permission.entity.UserEntity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "数据模型")
public class DataModel {
    
    @Schema(description = "功能id")
    private String visualId;
    
    @Schema(description = "名称")
    private Map<String, Object> dataNewMap;
    
    @Schema(description = "字段列表")
    private List<FieLdsModel> fieLdsModelList;
    
    @Schema(description = "表列表")
    private List<TableModel> tableModelList;
    
    @Schema(description = "解析后字段")
    private List<FormAllModel> formAllModel;
    
    @Schema(description = "主表id")
    private String mainId;
    
    @Schema(description = "数据库链接")
    private DbLinkEntity link;
    
    @Schema(description = "转换")
    private Boolean convert;
    
    @Schema(description = "数据库类型")
    private String dbType;
    
    @Schema(description = "用户信息")
    private UserEntity userEntity;
    
    //是否开启安全锁
    @Schema(description = "安全锁策略")
    @Builder.Default
    private Boolean concurrencyLock = false;
    
    @Schema(description = "逻辑删除")
    @Builder.Default
    private Boolean logicalDelete = false;
    
    @Schema(description = "主键策略")
    private Integer primaryKeyPolicy = 1;
    
    @Schema(description = "用户信息")
    private UserInfo userInfo;
    
    @Schema(description = "是否外链")
    @Builder.Default
    private boolean linkOpen = false;
    
    @Schema(description = "流程表单权限")
    private List<Map<String, Object>> flowFormOperates;
    
    private List<VisualLogModel> listLog;
    
    @Schema(description = "子表仅修改")
    @Builder.Default
    private Boolean onlyUpdate = false;
    
    @Schema(description = "旧的主表数据")
    private Map<String, Object> oldMainData;
    
    @Schema(description = "需要判断权限")
    @Builder.Default
    private Boolean needPermission = false;
    
    @Schema(description = "表单权限")
    private List<String> formPerList;
    
}
