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

/**
 * 工作流调用弹框时使用
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2024-12-24
 */
@Data
public class DataInterfaceGetListVO implements Serializable {
    
    @Schema(description = "主键Id")
    private String id;
    
    @Schema(description = "接口名称")
    private String fullName;
    
    @Schema(description = "接口类型")
    private String type;
    
    @Schema(description = "编码")
    private String enCode;
    
    @Schema(description = "请求参数")
    private String parameterJson;
    
    @Schema(description = "字段JSON")
    private String fieldJson;
    
    @Schema(description = "后置接口")
    private Integer isPostPosition;
    
    @Schema(description = "是否真分页：0-不分页，1-分页")
    private Integer hasPage;
}
