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

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

@Data
@Schema(description = "分页模型")
public class DataInterfacePageModel implements Serializable {
    
    @Schema(description = "总计SQL")
    private String countSql;
    
    @Schema(description = "详情SQL")
    private String echoSql;
    
    @Schema(description = "详情路径")
    private String echoPath;
    
    @Schema(description = "详情方法")
    private String echoReqMethod;
    
    @Schema(description = "详情请求参数")
    private List<DataInterfaceModel> echoReqParameters;
    
    @Schema(description = "详情请求头")
    private List<PageParamModel> echoReqHeaders;
    
    @Schema(description = "分页参数")
    private List<PageParamModel> pageParameters;
    
    @Schema(description = "详情参数")
    private List<PageParamModel> echoParameters;
}
