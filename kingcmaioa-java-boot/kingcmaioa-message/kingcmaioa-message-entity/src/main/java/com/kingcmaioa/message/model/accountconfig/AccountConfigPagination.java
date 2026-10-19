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
package com.kingcmaioa.message.model.accountconfig;

import io.swagger.v3.oas.annotations.media.Schema;
import com.kingcmaioa.base.Pagination;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author KINGCMAIOA开发平台组
 * @version V3.2.0
 * @copyright 高玥贸易有限公司（<a href="https://www.kcm123.com">...</a>）
 * @date 2024-08-18
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class AccountConfigPagination extends Pagination {
    
    /**
     * selectKey
     */
    @Schema(description = "selectKey")
    private String selectKey;
    
    @Schema(description = "json")
    private String json;
    
    /**
     * 类型
     */
    @Schema(description = "类型")
    private String dataType;
    
    /**
     * 特别查询Json
     */
    @Schema(description = "特别查询Json")
    private String superQueryJson;
    
    /**
     * WebHook类型
     */
    @Schema(description = "WebHook类型")
    private Integer approveType;
    
    /**
     * 渠道
     */
    @Schema(description = "渠道")
    private Integer channel;
    
    /**
     * 配置类型(2：邮箱，3：短信，4：钉钉，5：企业，6：飞书，7：webhook)
     */
    @Schema(description = "配置类型(2：邮箱，3：短信，4：钉钉，5：企业，6：飞书，7：webhook)")
    private String messageType;
    
    /**
     * 状态
     */
    @Schema(description = "状态")
    private String enabledMark;
    
    /**
     * 关键字
     **/
    @Schema(description = "关键字")
    private String keyword;
    
    /**
     * 菜单id
     */
    @Schema(description = "菜单id")
    private String menuId;
    
    private String category;
}
