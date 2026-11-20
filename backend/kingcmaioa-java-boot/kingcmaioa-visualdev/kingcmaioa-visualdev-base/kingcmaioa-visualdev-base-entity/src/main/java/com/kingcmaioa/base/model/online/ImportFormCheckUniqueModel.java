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
package com.kingcmaioa.base.model.online;

import com.kingcmaioa.database.model.entity.DbLinkEntity;
import com.kingcmaioa.model.visualjson.TableModel;
import lombok.Data;

import java.sql.Connection;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * 导入验证 表单验证
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.4.5
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2024/11/12
 */
@Data
public class ImportFormCheckUniqueModel {
    
    private boolean isUpdate;
    
    private boolean isMain;
    
    private String id;
    
    private String dbLinkId;
    
    private DbLinkEntity linkEntity;
    
    private String flowId;
    
    private List<String> flowIdList = new ArrayList<>();
    
    /**
     * 主键
     */
    private Connection connection;
    
    private Integer primaryKeyPolicy;
    
    private Boolean logicalDelete = false;
    
    private List<ImportDataModel> importDataModel = new ArrayList<>();
    
    private List<TableModel> tableModelList;
    
    private List<Map<String, Object>> childMap;
    
    private Integer childIndex;
}
