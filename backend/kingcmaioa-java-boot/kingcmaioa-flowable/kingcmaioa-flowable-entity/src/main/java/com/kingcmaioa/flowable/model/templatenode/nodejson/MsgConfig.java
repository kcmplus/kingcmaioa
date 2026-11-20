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
package com.kingcmaioa.flowable.model.templatenode.nodejson;

import io.swagger.v3.oas.annotations.media.Schema;
import com.kingcmaioa.flowable.enums.ConfigEnum;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

/**
 * 解析引擎
 *
 * @author KINGCMAIOA开发平台组
 * @version V3.1.0
 * @copyright 高玥贸易有限公司
 */
@Data
public class MsgConfig {
    
    /**
     * 0.关闭  1.自定义  2.同步发起配置  3.默认
     */
    @Schema(description = "类型")
    private Integer on = ConfigEnum.NONE.getType();
    
    @Schema(description = "消息主键")
    private String msgId;
    
    @Schema(description = "接口主键")
    private String interfaceId;
    
    @Schema(description = "数据")
    private List<SendConfigJson> templateJson = new ArrayList<>();
}
