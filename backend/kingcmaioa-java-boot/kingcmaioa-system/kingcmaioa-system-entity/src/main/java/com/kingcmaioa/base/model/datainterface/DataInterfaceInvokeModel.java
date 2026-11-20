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
package com.kingcmaioa.base.model.datainterface;

import com.kingcmaioa.base.Pagination;
import lombok.Data;

import java.io.Serializable;
import java.util.Map;

@Data
public class DataInterfaceInvokeModel implements Serializable {
    
    private String id;
    
    private String tenantId;
    
    private Map<String, String> map;
    
    private String token;
    
    private Pagination pagination;
    
    private Map<String, Object> showMap;
    
    public DataInterfaceInvokeModel() {
    }
    
    public DataInterfaceInvokeModel(String id, String tenantId, Map<String, String> map, String token) {
        this.id = id;
        this.tenantId = tenantId;
        this.map = map;
        this.token = token;
    }
    
    public DataInterfaceInvokeModel(String id, String tenantId, Map<String, String> map, String token,
            Pagination pagination, Map<String, Object> showMap) {
        this.id = id;
        this.tenantId = tenantId;
        this.map = map;
        this.token = token;
        this.pagination = pagination;
        this.showMap = showMap;
    }
}
