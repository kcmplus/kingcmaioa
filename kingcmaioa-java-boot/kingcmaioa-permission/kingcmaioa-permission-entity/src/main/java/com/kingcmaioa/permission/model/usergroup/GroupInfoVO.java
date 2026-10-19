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
package com.kingcmaioa.permission.model.usergroup;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;

/**
 * @author ：KINGCMAIOA开发平台组
 * @version: V3.1.0
 * @copyright 高玥贸易有限公司
 * @date ：2022/3/11 9:21
 */
@Data
public class GroupInfoVO implements Serializable {
    
    /**
     * 主键
     **/
    @Schema(description = "主键")
    private String id;
    
    /**
     * 名称
     **/
    @Schema(description = "名称")
    private String fullName;
    
    /**
     * 编码
     **/
    @Schema(description = "编码")
    private String enCode;
    
    /**
     * 说明
     **/
    @Schema(description = "说明")
    private String description;
    
    /**
     * 类型
     **/
    @Schema(description = "类型")
    private String type;
    
    /**
     * 排序
     **/
    @Schema(description = "排序")
    private String sortCode;
    
    @Schema(description = "状态")
    private Integer enabledMark;
}
