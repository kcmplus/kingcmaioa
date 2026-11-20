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
package com.kingcmaioa.base.model.systemconfig;

import io.swagger.v3.oas.annotations.media.Schema;
import com.kingcmaioa.model.SocialsSysConfig;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 同步配置展示字段
 *
 * @author KINGCMAIOA开发平台组
 * @version v6.0.0
 * @copyright 高玥贸易有限公司
 * @date 2025/4/11 11:43:58
 */
@EqualsAndHashCode(callSuper = true)
@Data
@Schema(description = "同步配置展示字段")
public class SocialsSysVo extends SocialsSysConfig {
    
    @Schema(description = "微信组织选择禁用（同步过的就禁用）")
    private Boolean qyhDisabled = false;
    
    @Schema(description = "钉钉组织选择禁用（同步过的就禁用）")
    private Boolean dingDisabled = false;
    
    @Schema(description = "飞书组织选择禁用（同步过的就禁用）")
    private Boolean fsDisabled = false;
}
