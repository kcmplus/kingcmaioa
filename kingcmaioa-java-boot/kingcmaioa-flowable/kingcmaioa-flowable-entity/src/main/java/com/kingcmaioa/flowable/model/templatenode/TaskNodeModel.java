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
package com.kingcmaioa.flowable.model.templatenode;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;

/**
 * 类的描述
 *
 * @author KINGCMAIOAKINGCMAIOA开发组
 * @version 5.0.x
 * @since 2024/4/26 10:05
 */
@Data
public class TaskNodeModel implements Serializable {
    
    /**
     * 节点类型
     */
    @Schema(description = "节点类型")
    private String nodeType;
    
    /**
     * 节点编码
     */
    @Schema(description = "节点编码")
    private String nodeCode;
    
    /**
     * 节点名称
     */
    @Schema(description = "节点名称")
    private String nodeName;
    
    /**
     * 审核用户
     */
    @Schema(description = "审核用户")
    private String userName;
    
    /**
     * 节点类型(-1没有经过,0.经过 1.当前 2.未经过  3.异常)
     */
    @Schema(description = "节点类型(-1没有经过,0.经过 1.当前 2.未经过 3.异常)")
    private String type;
}
